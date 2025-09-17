package Test;

import base.BaseClass;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static base.Constants.ACCEPT;
import static base.Constants.CONTENT_TYPE;


@Test
public class TC01_Login extends BaseClass {

    public void PostRequestTest() {

        List<Map<String, Object>> selectedRoles;


        SoftAssert softAssert = new SoftAssert();

        Response postResponse = null;
        try {

            JSONObject requestBody = getJsonObject();
            postResponse = RestAssured
                    .given()
                    .log().headers()

                    .config(RestAssured.config()
                            .encoderConfig(EncoderConfig.encoderConfig()
                                    .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                    .contentType(CONTENT_TYPE)
                    .accept(ACCEPT)
                    .body(requestBody.toString())
                    .when()
                    .post("/login")
                    .then()
                    .log().all()
                    .extract().response();


            int statusCode = postResponse.getStatusCode();
            if (statusCode != 200) {
                softAssert.fail("the creating is fail, returned Status code: " + statusCode);
                Reporter.log("the creation failed. Status Code: " + statusCode);
                Reporter.log("Request Body: " + requestBody.toJSONString(), true);
            } else {
                Reporter.log("the creation successfully. Status Code: " + statusCode);

            }
            softAssert.assertAll();

        } catch (Exception e) {
            softAssert.fail("the exception: " + e.getMessage());
            Reporter.log("the exception " + e.getMessage(), true);

        }
        BaseClass.token = postResponse.jsonPath().getString("meta.token");
        Reporter.log("User token: " + BaseClass.token, true);
         selectedRoles   = postResponse.jsonPath().getList("data");

         Map<String, Object> Role=null;
        for (Map<String, Object> selectedRole : selectedRoles) {
            Map<String, Object> attributes =  (Map<String, Object> )selectedRole.get("attributes");
            String roleName = (String)attributes.get("role_name");

            if (roleName.equals("parent")) {
                BaseClass.RoleId = selectedRole.get("id").toString();
                Role = selectedRole;
                break;

            }


        }
        if (Role != null) {
            Reporter.log("User Role Name: " + ((Map<String, Object>) Role.get("attributes")).get("role_name"), true);
            Reporter.log("User Role ID: " + Role.get("id"), true);
            softAssert.assertAll();
        }

    }

    private static JSONObject getJsonObject() {
        Map<String, Object> attributes = new HashMap<>();
        attributes.put("national_id_type", "national_id");
        attributes.put("national_id", "1030486055");
        attributes.put("password", "12345678");
        attributes.put("device_type", "web");

        Map<String, Object> data = new HashMap<>();
        data.put("type", "user");
        data.put("id", "null");
        data.put("attributes", attributes);

        Map<String, Object> request = new HashMap<>();
        request.put("data", data);


        return new JSONObject(request);
    }
}
