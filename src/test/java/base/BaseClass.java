package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeTest;
import static base.Constants.*;

public class BaseClass {

    public static String token;
    public static String RoleId;
    public static String SessionKey;
    @BeforeTest
    public void setup() {

        RestAssured.baseURI = BASE_URL;
    }


}
