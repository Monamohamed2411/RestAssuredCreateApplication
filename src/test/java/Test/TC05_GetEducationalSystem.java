package Test;

import base.BaseClass;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.response.Response;
import junit.framework.TestCase;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static base.Constants.*;

public class TC05_GetEducationalSystem extends TestCase {

    @Test
    public void StudentGetEducationalSystem() {
        Response getResponse = null;
        SoftAssert softAssert = new SoftAssert();

        try {
            getResponse=RestAssured
                    .given()
                    .log().headers()
                    .header(HEADER_AUTHORIZATION, "Bearer " + BaseClass.token)
                    .config(RestAssured.config()
                            .encoderConfig(EncoderConfig.encoderConfig()
                                    .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                    .contentType(CONTENT_TYPE)
                    .accept(ACCEPT)
                    .when()
                    .get(TC03_CreateApplicationStep1.educationalSystemEndpoint)
                    .then()
                    .log().all()
                    .extract().response();

            int statusCode = getResponse.getStatusCode();
            if (statusCode != 200) {
                softAssert.fail("the creating is fail, returned Status code: " + statusCode);
                Reporter.log("the creation failed. Status Code: " + statusCode);
            } else {
                Reporter.log("the creation successfully. Status Code: " + statusCode);
            }

        }catch (Exception e) {
            softAssert.fail("the exception: " + e.getMessage());
            Reporter.log("the exception " + e.getMessage(), true);

        }

    }
}
