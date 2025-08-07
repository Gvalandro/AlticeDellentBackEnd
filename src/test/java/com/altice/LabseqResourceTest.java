package com.altice;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class LabseqResourceTest {

    @Test
    public void testLabseqBaseCases() {
        // n=0
        given().when().get("/labseq/0")
                .then().statusCode(200)
                .body(is("{\"n\":0,\"value\":\"0\"}"));

        // n=3
        given().when().get("/labseq/3")
                .then().statusCode(200)
                .body(is("{\"n\":3,\"value\":\"1\"}"));
    }

    @Test
    public void testLabseqInvalidN() {
        // n negativo
        given().when().get("/labseq/-1")
                .then().statusCode(400)
                .body(is("{\"error\":\"n deve ser maior que 0\"}"));
    }

    @Test
    public void testLabseqLargeN() {
        // n=10 ->Value = 3
        given().when().get("/labseq/10")
                .then().statusCode(200)
                .body(is("{\"n\":10,\"value\":\"3\"}"));

        // Verifica Overflo para n Grande(10000)
        given().when().get("/labseq/10000")
                .then().statusCode(200);
    }
}
