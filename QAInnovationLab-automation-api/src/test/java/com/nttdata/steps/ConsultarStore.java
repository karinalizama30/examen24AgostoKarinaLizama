package com.nttdata.steps;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;

import static io.restassured.RestAssured.given;

public class ConsultarStore {
    private String URL_BASE;
    Response respuesta;

    public String getURL_BASE() {
        return URL_BASE;
    }

    public void setURL_BASE(String URL_BASE) {
        this.URL_BASE = URL_BASE;
    }

    public void consultarPorId(int dato) {
        respuesta = RestAssured
                .given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .baseUri(getURL_BASE())
                .log().all()
                .when()
                .get("store/order/"+dato)
                .then()
                .log().status()
                .extract().response()
        ;
    }

    public void validarRespuesta(int dato) {
        System.out.println("Del Feature: status code=" + dato);
        System.out.println("Del servicio estatus code=" + respuesta.getStatusCode());
        Assert.assertEquals("Comparando", dato, respuesta.getStatusCode());
    }

    public void crearOrder(int id, int petId, int quantity, String shipDate, String status , String complete) {

        String entrada=
                "{"+
                        " \"id\":" + id + "," +
                        " \"petId\":" + petId + "," +
                        " \"quantity\":" + quantity + "," +
                        " \"shipDate\":\"" + shipDate + "\"," +
                        " \"status\":\"" + status + "\"," +
                        " \"complete\":" + Boolean.valueOf(complete) +
                "}";

        System.out.println("entrada: "+entrada);

        respuesta = given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .baseUri(getURL_BASE())
                //.log().all()
                .body(entrada)
                .post("store/order" )
                .then()
                .log().all()
                .extract().response()
        ;
        System.out.println("respuesta: "+respuesta);
    }

//    public void validarRespuesta(int dato) {
//        System.out.println("Del Feature: status code=" + dato);
//        System.out.println("Del servicio estatus code=" + respuesta.getStatusCode());
//        Assert.assertEquals("Comparando", dato, respuesta.getStatusCode());
//    }


}
