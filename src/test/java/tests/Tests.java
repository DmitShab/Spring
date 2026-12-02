package tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.spring_practice.AppConfig;
import org.spring_practice.pojo.PostRequestRequest;
import org.spring_practice.pojo.PostRequestResponse;
import org.spring_practice.testdata.TestData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.spring_practice.steps.PostSteps;


@SpringBootTest(classes = AppConfig.class)
@ActiveProfiles("dev")
public class Tests {
    @Autowired
    PostSteps steps;
    @Autowired
    TestData data;

    @Test
    public void doPostRequest() {
        PostRequestRequest body = data.defaultPost().build();
        Response response = steps.sendValidPostRequest(body);
        steps.validResponseCode201(response);
        steps.validateResponse(body, response.as(PostRequestResponse.class));
    }
}
