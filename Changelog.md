# Changelog

## 10.11 (2026-12-03)
- #### Added
  - `LogTransformer`: name your implementation in the Cucumber property `cucumber.jutils.scenario.log.transformer` and every line written through `ScenarioUtils.log` passes through it, e.g. to mask passwords. The class is created by Guice, so it can inject `ScenarioVars` and other objects. See Readme §3.13.

## 10.10 (2026-11-26)
- #### Changed
  - Update dependencies (jtest-utils 7.9, json-compare 8.9): assertion messages end with JUnit's ` ==> expected: <...> but was: <...>` suffix again, instead of the `EXPECTED` / `BUT WAS` labels of 10.7 to 10.9. IntelliJ runs Cucumber 7+ scenarios through Cucumber's TeamCity formatter, which gives the "Click to see difference" link only from the message text, and this is the layout it is built for. It is the one part of the message that is not Markdown safe.
  - The date step failure reads `Days differ ==> expected: <2> but was: <3>` again.

## 10.9 (2026-11-26)
- #### Changed
  - Update dependencies (jtest-utils 7.8, json-compare 8.8): assertion messages put ` BUT WAS: <value>` on the line right after `EXPECTED: <value>`. IntelliJ runs Cucumber 7+ scenarios through Cucumber's TeamCity formatter, which offers the "Click to see difference" link only for that layout, so with 10.8 scenarios still showed no link.
  - The date step failure uses the same layout.

## 10.8 (2026-11-26)
- #### Changed
  - Update dependencies (jtest-utils 7.7, json-compare 8.7): assertion messages end with `EXPECTED: <value>` and `BUT WAS: <value>`, each value starting on its label's line, instead of `EXPECTED` / `ACTUAL` (`EXPECTED JSON` / `ACTUAL JSON`) sections. IntelliJ's Cucumber runner builds its "Click to see difference" link only from the message text, by matching `expected: ... but was: ...`, so it showed no link with 10.7.
  - The date step failure reads `Days differ` followed by `EXPECTED: 2` and `BUT WAS: 3`, so IntelliJ offers the diff link for it too.

## 10.7 (2026-11-12)
- #### Changed
  - Update dependencies (jtest-utils 7.6, json-compare 8.6): assertion messages are Markdown safe, so they read correctly when pasted into PR comments, issues or chat. JSON diffs are headed `==== DIFF 1 OF 4 ====` and use `: ` instead of ` -> `; expected and actual values follow under `EXPECTED` / `ACTUAL` labels instead of JUnit's `==> expected: <...> but was: <...>`; XML differences are plain text with their XPaths.
  - The date step failure reads `DAYS differ: expected 2 but was 3` instead of `==> expected: <2> but was: <3>`.

## 10.6 (2026-10-28)
- #### Changed
  - Update dependencies (jtest-utils 7.5): a `~[name]` placeholder can capture a whole JSON object, JSON array or XML child elements when it is the only thing in the value, e.g. `{"user": "~[user]"}` or `<a>~[sub]</a>`. The captured value is JSON / XML text, ready to reuse as `#[user]` (in JSON without quotes).

## 10.5 (2026-10-14)
- #### Changed
  - Update dependencies (jtest-utils 7.4): JSON diff paths in assertion messages are labelled `EXPECTED` / `ACTUAL`, and nested differences show full expected paths.
  - Cucumber dependency range capped below 8 (`[6.10.0,8)`); Cucumber 8 is not supported yet.

## 10.4 (2026-09-24)
- #### Changed
  - Update dependencies (jtest-utils 7.3)  

## 10.3 (2026-09-23)
- #### Changed
  - Inside a scenario, each evaluated SpEL expression is logged to the scenario log (Cucumber report) instead of Log4j INFO; long results are cropped.

## 10.2 (2026-09-23)
- #### Changed
  - Each evaluated SpEL expression is logged at INFO (`SpEL #{expr} -> result`); an invalid one is logged at WARN with the reason and the value left unparsed.
  - A scenario variable holding SpEL is evaluated once per `#[var]` reference instead of twice.

## 10.1 (2026-06-15)
- #### Changed
  - Updated jtest-utils dependency

## 10.0 (2026-05-05)
- #### Changed
  - **Breaking:** Java baseline bumped from 11 to 17.
  - Internal refactors and modernization (switch expressions, text blocks, `EnumSet`, pattern-matching `instanceof`, `ThreadLocalRandom`, `UncheckedIOException`).
  - Tests standardized on JUnit Jupiter 6.0.3; `surefire-junit47` provider override removed.
  - JUnit Jupiter API removed from production-code compile classpath — `MatchSteps.matchWithNull` and `DateTimeSteps` period assertions now throw `AssertionError` directly.
  - PowerMock replaced with Mockito 5.23 + `mockito-junit-jupiter` (PowerMock 2.0.9 was incompatible with Java 17).
  - README rewritten as a single-page reference; examples lifted from passing tests/feature files.

## 9.28 (2025-11-10)
- #### Changed
  - Updated dependencies

## 9.28 (2025-08-01)
- #### Changed
  - Updated dependencies  

## 9.27 (2025-03-28)
- #### Changed
  - Updated `jtest-utils` dependency to the next major version.
    - Changed the way JSON diffs are displayed.  

## 9.26 (2025-03-26)
- #### Changed
  - Updated jtest-utils dependency

## 9.25 (2025-03-25)
- #### Changed
  - Updated jtest-utils dependency

## 9.24 (2024-09-26)
- #### Changed
  - Updated jtest-utils dependency

## 9.23 (2024-09-26)
- #### Changed
  - Updated jtest-utils dependency

## 9.22 (2024-09-20)
- #### Changed
  - Updated dependencies
  
## 9.21 (2024-05-22)
- #### Changed
  - Updated dependencies

## 9.20 (2024-04-08)
- #### Changed
  - Updated dependencies (jtest-utils)

## 9.19 (2024-03-22)
- #### Changed
  - Updated dependencies

## 9.18 (2023-12-05)
- #### Changed
  - Update dependencies (jtest-utils 5.14 --> deprecated Polling support)

## 9.17 (2023-11-26)
- #### Changed
  - Update dependencies (jtest-utils 5.13 --> Jackson update)

## 9.16 (2023-11-16)
- #### Removed
  - Update dependencies (jtest-utils 5.12 --> removed progress bar from polling)

## 9.15 (2023-11-15)
- #### Changed
  - Update dependencies (jtest-utils 5.11 --> polling with progress bar)

## 9.14 (2023-09-15)
- #### Changed
  - Update dependencies (jtest-utils 5.10, spring-expression)

## 9.13 (2023-06-06)
- #### Changed
  - Update dependencies (jtest-utils 5.9)

## 9.12 (2023-04-27)
- #### Changed
  - Use Integer.MAX_VALUE for ObjectMapper max depth, number and String limits  

## 9.11 (2023-04-26)
- #### Changed
  - Update dependencies (jtest-utils 5.7, spring-expressions:5.3.27)

## 9.10 (2023-01-10)
- #### Changed
  - Code refactoring
  - Update dependencies (jtest-utils 5.6)

## 9.9 (2022-12-31)
- #### Changed
  - Update dependencies (jtest-utils 5.5)
  - Code refactoring

## 9.8 (2022-12-22)
- #### Changed
  - Refactoring - optimized imports
  - Update dependencies (JTest-Utils 5.4) 
  
## 9.7 (2022-11-27)
- #### Changed
  - Update dependencies (JTest-Utils 5.2)

## 9.6 (2022-11-24)
- #### Changed
  - Update dependencies (JTest-Utils 5.1)

## 9.5 (2022-11-19)
- #### Changed
  - Update [jtest-utils](https://github.com/fslev/jtest-utils) to next major version (SpEL parser was removed)  
    - Moved [SpEL](https://docs.spring.io/spring-framework/docs/5.3.x/reference/html/core.html#expressions) logic here  

## 9.4 (2022-11-18)
- #### Changed
  - Simplify ScenarioVarsParser. SpEL expressions are now parsed using Spring SpelExpressionParser  
  - Update dependencies  

## 9.3 (2022-11-14)
- #### Changed
  - Update jtest-utils to next major version release:
    - Object matching is case-sensitive  
  - Scenario variables parser is case-sensitive  

## 9.2 (2022-11-11)
- #### Changed
  - Updated dependencies
    - _(json-compare & jtest-utils enhancements)_
    - Jackson dependencies update  

## 9.1 (2022-10-31)
- #### Changed
  - Updated dependencies _(json-compare enhancements)_

## 9.0 (2022-10-16)
- #### Removed
  - Unnecessary logs were removed
  - HTTP, SQL, JSCH and Shell client support was removed. Test frameworks should decide which clients should use  
- #### Changed
  - Dependencies update  
