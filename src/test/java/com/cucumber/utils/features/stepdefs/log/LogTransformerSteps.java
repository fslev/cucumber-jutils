package com.cucumber.utils.features.stepdefs.log;

import com.google.inject.Inject;
import io.cucumber.guice.ScenarioScoped;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ScenarioScoped
public class LogTransformerSteps {

    @Inject
    private TestLogTransformer transformer;

    @Then("the log transformer wrote {string}")
    public void transformerWrote(String line) {
        assertTrue(transformer.getLines().contains(line), "Logged lines: " + transformer.getLines());
    }
}
