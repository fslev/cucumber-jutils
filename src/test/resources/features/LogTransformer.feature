Feature: Log transformer

  Scenario: Every logged line goes through the transformer named in cucumber.properties
    * var testSecret="secret-value"
    * the log transformer wrote "var testSecret = ***"
