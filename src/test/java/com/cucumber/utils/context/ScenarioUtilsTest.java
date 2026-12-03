package com.cucumber.utils.context;

import com.cucumber.utils.features.stepdefs.log.TestLogTransformer;
import com.google.inject.Injector;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ScenarioUtilsTest {

    @Mock
    private Scenario scenario;
    @Captor
    private ArgumentCaptor<String> stringArgCaptor;

    @Mock
    private Injector injector;

    private final ScenarioUtils scenarioUtils = new ScenarioUtils();
    @InjectMocks
    private ScenarioUtils transformingScenarioUtils;

    @BeforeEach
    void mockScenario() {
        scenarioUtils.init(scenario);
        transformingScenarioUtils.init(scenario);
    }

    @Test
    void testLogging() {
        assertNotNull(scenarioUtils.getScenario());

        scenarioUtils.log(null);
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertNull(stringArgCaptor.getValue());

        scenarioUtils.log("test");
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertEquals("test", stringArgCaptor.getValue());

        scenarioUtils.log("Nice {} text", "lorem \n/ipsum");
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertEquals("Nice lorem \n/ipsum text", stringArgCaptor.getValue());

        scenarioUtils.log("Nice {} array", Arrays.asList("lorem", "ipsum"));
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertEquals("Nice [lorem, ipsum] array", stringArgCaptor.getValue());

        scenarioUtils.log(Arrays.asList("lorem", "ipsum"));
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertEquals("[lorem, ipsum]", stringArgCaptor.getValue());

        scenarioUtils.log(new RuntimeException("Something went wrong"));
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertTrue(stringArgCaptor.getValue().contains("Something went wrong"));

        scenarioUtils.log("Throw: {}", new RuntimeException("Something went wrong"));
        verify(scenario, atLeastOnce()).log(stringArgCaptor.capture());
        assertTrue(stringArgCaptor.getValue().startsWith("Throw: "));
    }

    // The test cucumber.properties names a transformer, so ScenarioUtils asks the injector for it
    @Test
    void testLogTransformer() {
        doReturn((LogTransformer) text -> text.replace("secret-value", "***")).when(injector).getInstance(any(Class.class));

        transformingScenarioUtils.log("password is {}", "secret-value");
        transformingScenarioUtils.log((Object) "token secret-value");
        verify(scenario, times(2)).log(stringArgCaptor.capture());
        assertEquals("password is ***", stringArgCaptor.getAllValues().get(0));
        assertEquals("token ***", stringArgCaptor.getAllValues().get(1));
        verify(injector, times(1)).getInstance(any(Class.class));
    }

    @Test
    void testLogsFromInsideTheTransformerAreDropped() {
        doReturn((LogTransformer) text -> {
            transformingScenarioUtils.log("nested {}", text);
            return text.toUpperCase();
        }).when(injector).getInstance(any(Class.class));

        transformingScenarioUtils.log("outer");
        verify(scenario, times(1)).log(stringArgCaptor.capture());
        assertEquals("OUTER", stringArgCaptor.getValue());
    }

    @Test
    void testLoadClass() {
        assertNull(ScenarioUtils.loadClass(null));
        assertNull(ScenarioUtils.loadClass(" "));
        assertSame(TestLogTransformer.class, ScenarioUtils.loadClass(TestLogTransformer.class.getName()));
        assertThrows(IllegalArgumentException.class, () -> ScenarioUtils.loadClass("com.example.Missing"));
        assertThrows(IllegalArgumentException.class, () -> ScenarioUtils.loadClass(String.class.getName()));
    }
}
