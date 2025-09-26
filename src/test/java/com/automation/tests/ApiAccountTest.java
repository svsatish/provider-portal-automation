package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.automation.api.ApiClient;
import com.automation.api.pojo.AccountRequest;
import com.automation.api.pojo.AccountResponse;
import com.automation.config.ConfigManager;

import io.qameta.allure.Link;
import io.restassured.response.Response;

/**
 * Example API test for account creation using POJOs and generic ApiClient.
 */
public class ApiAccountTest {
    private ApiClient apiClient;
    private String createAccountEndpoint;

    @BeforeClass
    public void setup() {
        // Use config-driven base URL key
        apiClient = new ApiClient("apiBaseUrl.account");
        createAccountEndpoint = ConfigManager.get("endpoint.account.create");
    }

    @Test(description = "Create account via API and validate response")
    @Link(name = "Azure Test Case", url = "https://dev.azure.com/yourorg/project/_testManagement/testcase/12345")
    public void testCreateAccountApi() {
        AccountRequest request = AccountRequest.builder()
                .firstName("John")
                .middleInitial("Q")
                .lastName("Public")
                .email("johnqpublic" + System.currentTimeMillis() + "@mailinator.com")
                .password("Password123!")
                .build();

        // No path/query params or headers for this example
        Response response = apiClient.post(createAccountEndpoint, request, null, null, null);
        apiClient.verifyStatusCode(response, 200);

        // Deserialize response if needed
        AccountResponse accountResponse = response.as(AccountResponse.class);
        Assert.assertEquals(accountResponse.getStatus(), "success");
        Assert.assertNotNull(accountResponse.getUserId());
    }
}
