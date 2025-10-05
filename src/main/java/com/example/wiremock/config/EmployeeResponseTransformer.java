//package com.example.wiremock.config;
//
//import com.github.tomakehurst.wiremock.core.FileSource;
//import com.github.tomakehurst.wiremock.extension.Parameters;
//import com.github.tomakehurst.wiremock.extension.ResponseDefinitionTransformer;
//import com.github.tomakehurst.wiremock.http.Request;
//import com.github.tomakehurst.wiremock.http.ResponseDefinition;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.ResourceLoader;
//import org.springframework.stereotype.Component;
//import org.wiremock.common.FileSource;
//import org.wiremock.extension.Parameters;
//import org.wiremock.extension.ResponseTransformerV2;
//import org.wiremock.http.Request;
//import org.wiremock.http.Response;
//
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
//public class EmployeeResponseTransformer  implements ResponseTransformerV2 {
//
//    private final ResourceLoader resourceLoader;
//
//    public EmployeeResponseTransformer(ResourceLoader resourceLoader) {
//        this.resourceLoader = resourceLoader;
//    }
//
//    @Override
//    public Response transform(Request request, Response response, FileSource files, Parameters parameters) {
//        String[] pathSegments = request.getUrl().split("/");
//        String id = pathSegments[pathSegments.length - 1]; // Extract ID from /products/{id}
//        String filePath = "bodies/product-" + id + ".json";
//
//        try {
//            Resource resource = resourceLoader.getResource("classpath:" + filePath);
//            if (resource.exists()) {
//                String body = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
//                return Response.Builder.like(response)
//                        .status(200)
//                        .headers(response.getHeaders())
//                        .body(body)
//                        .build();
//            } else {
//                return Response.Builder.like(response)
//                        .status(404)
//                        .headers(response.getHeaders())
//                        .body("{\"message\": \"Product not found\"}")
//                        .build();
//            }
//        } catch (IOException e) {
//            return Response.Builder.like(response)
//                    .status(500)
//                    .headers(response.getHeaders())
//                    .body("{\"message\": \"Error reading product file\"}")
//                    .build();
//        }
//    }
//
//    @Override
//    public String getName() {
//        return "product-response-transformer";
//    }
//
//    @Override
//    public boolean applyGlobally() {
//        return false;
//    }
//}
