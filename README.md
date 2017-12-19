# Strategy in Java

**Pattern type:** Behavioral (GoF).

Checkout delegates shipping prices in cents to a replaceable rule.

## Design tradeoff

Adding a rate requires one new strategy. A single fixed rate needs less machinery.

## Big O complexity

Both sample rules use O(1) time and space.

## Run the example and tests

```sh
javac StrategyExample.java PatternTest.java
java StrategyExample
java -ea PatternTest
```

Example output

```text
2300
```
