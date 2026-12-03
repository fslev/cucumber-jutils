package com.cucumber.utils.context;

import com.google.inject.Inject;
import com.google.inject.Injector;
import io.cucumber.core.options.CucumberProperties;
import io.cucumber.guice.ScenarioScoped;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.message.ParameterizedMessage;

@ScenarioScoped
public class ScenarioUtils {
    public static final String LOG_TRANSFORMER_PROPERTY = "cucumber.jutils.scenario.log.transformer";
    private static final Class<? extends LogTransformer> TRANSFORMER_CLASS =
            loadClass(CucumberProperties.create().get(LOG_TRANSFORMER_PROPERTY));

    @Inject
    private Injector injector;
    private Scenario scenario;
    private LogTransformer transformer;
    private boolean transforming;

    @Before(order = Integer.MIN_VALUE)
    public void init(Scenario scenario) {
        this.scenario = scenario;
    }

    public void log(String msg, Object... args) {
        write(ParameterizedMessage.format(msg, args));
    }

    public void log(Object o) {
        write(ParameterizedMessage.deepToString(o));
    }

    public Scenario getScenario() {
        return scenario;
    }

    private void write(String text) {
        if (!transforming) { // lines logged by the transformer itself are dropped
            scenario.log(transform(text));
        }
    }

    private String transform(String text) {
        if (TRANSFORMER_CLASS == null || injector == null) {
            return text;
        }
        transforming = true;
        try {
            if (transformer == null) {
                transformer = injector.getInstance(TRANSFORMER_CLASS);
            }
            return transformer.transform(text);
        } finally {
            transforming = false;
        }
    }

    static Class<? extends LogTransformer> loadClass(String className) {
        if (className == null || className.isBlank()) {
            return null;
        }
        try {
            return Class.forName(className.trim(), true, Thread.currentThread().getContextClassLoader())
                    .asSubclass(LogTransformer.class);
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IllegalArgumentException(LOG_TRANSFORMER_PROPERTY + "=" + className
                    + " must name a class that implements " + LogTransformer.class.getName(), e);
        }
    }
}
