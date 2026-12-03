package com.cucumber.utils.context;

/**
 * Changes every line that {@link ScenarioUtils} writes to the scenario log, e.g. to mask passwords.
 * <p>
 * Name your implementation in the Cucumber property {@value ScenarioUtils#LOG_TRANSFORMER_PROPERTY}
 * ({@code cucumber.properties}, {@code -D} or an environment variable). Guice creates it, so it can
 * {@code @Inject} other objects, such as {@code ScenarioVars}, and can be {@code @ScenarioScoped}.
 * Lines that the transformer itself logs while it runs are dropped.
 */
@FunctionalInterface
public interface LogTransformer {

    String transform(String text);
}
