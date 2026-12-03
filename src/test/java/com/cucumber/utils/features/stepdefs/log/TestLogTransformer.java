package com.cucumber.utils.features.stepdefs.log;

import com.cucumber.utils.context.LogTransformer;
import com.cucumber.utils.context.vars.ScenarioVars;
import com.google.inject.Inject;
import io.cucumber.guice.ScenarioScoped;

import java.util.ArrayList;
import java.util.List;

// Named in the test cucumber.properties: masks the value of the scenario variable "testSecret"
@ScenarioScoped
public class TestLogTransformer implements LogTransformer {

    @Inject
    private ScenarioVars scenarioVars;
    private final List<String> lines = new ArrayList<>();

    @Override
    public String transform(String text) {
        Object secret = scenarioVars.get("testSecret");
        String line = secret != null ? text.replace(secret.toString(), "***") : text;
        lines.add(line);
        return line;
    }

    List<String> getLines() {
        return lines;
    }
}
