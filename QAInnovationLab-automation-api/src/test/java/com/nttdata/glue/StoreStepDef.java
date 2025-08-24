package com.nttdata.glue;

import com.nttdata.steps.ConsultarStore;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class StoreStepDef {

    @Steps
    ConsultarStore store; // declara e instancia.


    @Given("pongo la URL {string}")
    public void definiendoUrl(String dato) {
        store.setURL_BASE(dato);
        System.out.println("URL es:" + store.getURL_BASE());
    }

    @When("consulto la orden idOrden {int}")
    public void consultoLaOrdenIdOrden(int dato) {
        store.consultarPorId(dato);
    }

    @Then("validar respuesta sea {int}")
    public void validarRespuestaSea(int dato) {
        store.validarRespuesta(dato);
    }

    @When("creo orden id {int}, petId {int}, quantity {int}, shipDate {string}, status {string}, complete {string}")
    public void creoOrden(int id, int petId, int quantity, String shipDate, String status , String complete) {
        System.out.println("creo orden");
        store.crearOrder(id , petId, quantity, shipDate, status, complete);
    }

    @Then("validar respuestaorder sea {int}")
    public void validarRespuestaorderSea(int dato) {
        store.validarRespuesta(dato);
    }
}