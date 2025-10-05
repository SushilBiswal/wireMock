package com.example.wiremock.config;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlMatching;

import java.nio.file.Paths;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.http.ResponseDefinition;

import jakarta.annotation.PostConstruct;


@Configuration
public class TestMock {
    @Autowired
    private WireMockServer wireMockServer;

    @PostConstruct
    public void configure() throws Exception {

     wireMockServer.stubFor(get(urlMatching("/employee/.*"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(404)
                        .withBody("{\"error\": \"Employee not found\"}")));

        wireMockServer.stubFor(get(urlEqualTo("/employee/1"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{ \"id\": 1, \"name\": \"Sushil Biswal\", \"role\": \"Developer\" }")));

        wireMockServer.stubFor(get(urlEqualTo("/employee/2"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{ \"id\": 2, \"name\": \"Suraj Subudhi\", \"role\": \"Developer\" }")));

        wireMockServer.stubFor(get(urlEqualTo("/employee/3"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{ \"id\": 3, \"name\": \"Chitrasen Biswal\", \"role\": \"Tester\" }")));

        //  // Stub for any other employeeId (404 Not Found)
        // wireMockServer.stubFor(WireMock.get(WireMock.urlPathMatching("/employee/[^123]"))
        //         .willReturn(WireMock.aResponse()
        //                 .withHeader("Content-Type", "application/json")
        //                 .withStatus(404)
        //                 .withBody(employeeNotFoundResponse)));


        // Dynamic stub for /api/products/{productId}
        wireMockServer.stubFor(WireMock.get(WireMock.urlPathMatching("/api/products/[^/]+"))
                .willReturn(WireMock.aResponse()
                        .withTransformer("product-transformer", "dummyKey", "dummyValue")));

        // Log requests for debugging
        wireMockServer.addMockServiceRequestListener((request, response) -> {
            System.out.println("Request: " + request.getUrl() + ", Response: " + response.getStatus());
        });

    }

}
