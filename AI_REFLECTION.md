# AI Usage Reflection

## 1. AI Tools Used

- **Gemini** (used as an architectural sparring partner and code reviewer during the design and refactoring stages).

## 2. Helpful AI Interaction

**Prompt:**
> "I am refactoring a sensor alert evaluator in Java 17 where multiple rules can match a single reading and their labels must concatenate in rule order. How should I design the rule abstraction and engine so adding future rules does not require modifying the engine, without over-engineering?"

**Summary of Response:**
The AI suggested defining a `@FunctionalInterface` named `AlertRule` with a single method `Optional<String> evaluate(int measurement)`, paired with an `AlertEngine` that accepts an ordered `List<AlertRule>` via constructor injection and aggregates matching labels using Java Streams (`flatMap(Optional::stream)` and `Collectors.joining()`).

**What I Took From It & Why It Was Useful:**
Using `Optional<String>` as the return type of `AlertRule.evaluate` instead of returning `null` or empty strings made the contract explicit and prevented null-handling boilerplate in the engine. Making `AlertRule` a functional interface also kept the design lightweight—allowing rules to be implemented either as reusable classes (like `DivisibleByRule`) or concise lambda expressions for one-off conditions.

## 3. AI Suggestion Modified or Rejected

**What the AI Suggested:**
In an earlier iteration, the AI suggested creating a dedicated `RuleFactory` along with a Java `enum` (`AlertType { LOW, ADVISORY, WARN }`) that hardcoded the divisors and labels inside the enum constants, and dynamically loaded rules via reflection or a central registry switch statement.

**Why I Didn't Use It As-Is:**
Hardcoding rule parameters inside an `enum` and centralizing instantiation in a `switch`-based factory would have violated the Open/Closed Principle required in Stage 3. Adding a new rule (such as `WARN` for divisibility by 7 in Stage 4) would still require modifying the enum and factory classes rather than simply registering a new self-contained rule instance.

**What I Did Instead:**
I rejected the enum and factory pattern in favor of a plain `DivisibleByRule(int divisor, String label)` class implementing `AlertRule`, combined with constructor injection of `List<AlertRule>` into `AlertEngine`. This kept each rule self-contained, preserved predictable evaluation order via `List.copyOf()`, and allowed Stage 4 to be implemented purely through configuration in `Main`.