package com.example.wiremock.config;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static com.github.tomakehurst.wiremock.client.WireMock.*;


@Configuration
public class WireMockConfig {

    @Bean(initMethod = "start", destroyMethod = "stop")
    public WireMockServer mockEmployeeService() {
        WireMockServer wireMockServer = new WireMockServer(
                com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig()
                        .port(8089)
        );

        // Define catch-all stub first
        wireMockServer.stubFor(get(urlMatching("/employee/.*"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(404)
                        .withBody("{\"error\": \"Employee not found\"}")));

        // Define specific stubs after catch-all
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

        return wireMockServer;
    }


}