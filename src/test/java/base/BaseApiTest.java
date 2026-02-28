package base;

import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import com.aventstack.extentreports.ExtentTest;
import org.testng.annotations.BeforeClass;

public class BaseApiTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setup() {

        Dotenv dotenv = Dotenv.configure()
                .directory("./")
                .ignoreIfMissing()
                .load();

        String baseUrl = dotenv.get("BASE_URL");
        String apiKey  = dotenv.get("API_KEY");

        if (baseUrl == null || apiKey == null) {
            throw new RuntimeException("BASE_URL or API_KEY not found in .env");
        }

        RestAssured.baseURI = baseUrl;

        requestSpec = new RequestSpecBuilder()
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .addHeader("x-api-key", apiKey)
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    // ===== Extent Helper =====

    protected ExtentTest log() {
        return TestListener.getTest();
    }

    protected void logResponse(Response response) {

        if (log() == null) return; // safety

        log().info("Status Code: " + response.getStatusCode());
        log().info("<pre>" + response.prettyPrint() + "</pre>");
    }
}