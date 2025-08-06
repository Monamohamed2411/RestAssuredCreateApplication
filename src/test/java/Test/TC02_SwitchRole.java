package Test;

import base.BaseClass;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.response.Response;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static base.Constants.*;

public class TC02_SwitchRole extends BaseClass {
    public static String FirstName;
    public static String LastName;

@Test
public void SwitchRole(){

    Response PutResponse = null;
     String deviceType = "web";
    SoftAssert softAssert = new SoftAssert();

    try {

        PutResponse =  RestAssured
                .given()
                .log().headers()
                .header(HEADER_AUTHORIZATION, "Bearer " + BaseClass.token)
                .config(RestAssured.config()
                        .encoderConfig(EncoderConfig.encoderConfig()
                                .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .contentType(CONTENT_TYPE)
                .accept(ACCEPT)
                .when()
                .put("/roles/switch/"+ deviceType + "/" + BaseClass.RoleId)
                .then()
                .log().all()
                .extract().response();

        int statusCode = PutResponse.getStatusCode();
        if (statusCode != 200) {
            softAssert.fail("the creating is fail, returned Status code: " + statusCode);
            Reporter.log("the creation failed. Status Code: " + statusCode);
        } else {
            Reporter.log("the creation successfully. Status Code: " + statusCode);

            BaseClass.SessionKey = PutResponse.jsonPath().getString("data.attributes.session_key");
            Reporter.log("User Session Key: " + BaseClass.SessionKey, true);

            FirstName= PutResponse.jsonPath().getString("data.attributes.first_name");
            Reporter.log("First Name: " + FirstName, true);
            LastName= PutResponse.jsonPath().getString("data.attributes.last_name");
            Reporter.log("Last Name: " + LastName, true);


        }


    } catch (Exception e) {
        softAssert.fail("the exception: " + e.getMessage());
        Reporter.log("the exception " + e.getMessage(), true);

    }


}
}
