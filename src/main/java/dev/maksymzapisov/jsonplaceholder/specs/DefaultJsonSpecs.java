package dev.maksymzapisov.jsonplaceholder.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import java.net.HttpURLConnection;

public final class DefaultJsonSpecs {

    private DefaultJsonSpecs() {}

    public static RequestSpecification defaultJsonRequestSpec() {

        return new RequestSpecBuilder()
                .addRequestSpecification(ApiClientContext.apply())
                .setContentType(ContentType.JSON)
                .build();
    }

    public static ResponseSpecification defaultJsonResponseSpec() {
        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(HttpURLConnection.HTTP_OK)
                .build();
    }

    public static ResponseSpecification notFoundJsonResponseSpec() {
        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(HttpURLConnection.HTTP_NOT_FOUND)
                .build();
    }

}
