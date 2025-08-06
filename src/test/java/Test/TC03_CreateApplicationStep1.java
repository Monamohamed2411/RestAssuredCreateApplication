package Test;

import base.BaseClass;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.JsonFactory;
import utils.NationalIDValidation;
import static base.Constants.*;

import java.util.*;

public class TC03_CreateApplicationStep1 extends BaseClass {
   public static String academicYearEndpoint = null;
    public static String educationalSystemEndpoint = null;

    @Test(dataProvider = "childCountProvider")
  public void StudentApplication(int childCount) {
      Response postResponse = null;
      SoftAssert softAssert = new SoftAssert();

try {
    JSONObject RequestBody = JsonFactory.getJsonObject(childCount, TC02_SwitchRole.FirstName, TC02_SwitchRole.LastName);
    Map data =(Map) RequestBody.get("data");
    Map attributes = (Map) data.get("attributes");
    String nationalID =(String)  attributes.get("national_id");

    String validationMessage = NationalIDValidation.isValidNationalId(nationalID);


    if (!validationMessage.equals("Valid")){
        softAssert.fail("Validation failed: " + validationMessage);
        Reporter.log("Validation failed:  " +validationMessage + " for ID: " + nationalID, true);
        return;

    }

    postResponse =  RestAssured
            .given()
            .header(HEADER_AUTHORIZATION, "Bearer " + BaseClass.token)
            .header(HEADER_SESSION_KEY,  BaseClass.SessionKey)
            .config(RestAssured.config()
            .encoderConfig(EncoderConfig.encoderConfig()
                    .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
            .contentType(CONTENT_TYPE)
            .accept(ACCEPT)
            .body(RequestBody.toString())
            .when()
            .baseUri(BASE_Admission_URL)
            .post("/parent/applications")
            .then()
            .log().all()
            .extract().response();

    int statusCode = postResponse.getStatusCode();
    if (statusCode != 200) {
        softAssert.fail("the creating is fail, returned Status code: " + statusCode);
        Reporter.log("the creation failed. Status Code: " + statusCode);
        Reporter.log("Request Body: " + RequestBody.toJSONString(), true);

    } else {
        Reporter.log("the creation successfully. Status Code: " + statusCode);

        List <Map<String,Object>> incluList= postResponse.jsonPath().getList("included");
        Map<String, String> endpoints = new HashMap<>();

        for (Map<String,Object> item : incluList) {
            Map <String,Object> attribute = (Map <String,Object>) item.get("attributes");
            String key  = (String) attribute.get("key");

            String url = attribute.get("endpoint_url").toString();

            endpoints.put(key, url);

            academicYearEndpoint= endpoints.get("academic_year_look_up");
            Reporter.log("endpoint_url: " + academicYearEndpoint, true);
            educationalSystemEndpoint = endpoints.get("educational_system_look_up");
            Reporter.log("endpoint_url: " + educationalSystemEndpoint, true);

        }




    }



}catch (Exception e) {
    softAssert.fail("the exception: " + e.getMessage());
    Reporter.log("the exception " + e.getMessage(), true);

}
  }

    @DataProvider(name = "childCountProvider")
    public Object[][] getChildCount() {
        return new Object[][] {
                {1}, {2},
        };
    }

}
