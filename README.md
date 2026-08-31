# AI JUnit Test Generator

Reads a Java class, sends it to Claude with a structured prompt, and writes back a real JUnit 5 test file covering the happy path and edge cases the model identifies from the code.

Deliberately simple, on purpose: one input, one clear output, no multi-turn agent loop to follow. Uses only `java.net.http.HttpClient`, built into the JDK since Java 11 — no Maven, no dependency download required to compile or run the core logic.

## See it work right now, no setup, no API key, ever

```bash
javac *.java
java TestGeneratorApp --demo
```

This writes `DiscountCalculatorTest.java` with a working set of JUnit 5 tests, and prints them to the console. **Important honesty note**: this demo output is a hand-written illustration of what the tool produces, not a captured live API response — I don't have API access in the environment I built this in, so I can't claim otherwise. I did verify the math by hand (Gold tier: 100 × 0.85 = 85 ✓, etc.) against the real `DiscountCalculator` logic, so it's a correct and realistic example, just not a live capture.

## Then run it for real, with your own API key

```bash
export ANTHROPIC_API_KEY=your_key_here
java TestGeneratorApp DiscountCalculator.java
```

New Anthropic Console accounts typically get a small one-time trial credit (commonly reported as ~$5, no credit card required) — enough for many runs of a tool this size. Sign up at console.anthropic.com to check current terms.

This runs the real call: Claude actually reads the class and generates tests from scratch, rather than the demo's hand-written example.

## What's actually verified here (not just claimed)

- **Compiles cleanly**: `javac *.java` — exit code 0, all four classes produce `.class` files.
- **Logic tests actually run and pass**: 7/7, covering prompt construction and response parsing (including the markdown-fence-stripping edge case, which matters because models sometimes ignore "no markdown" instructions).
- **`--demo` mode runs end-to-end**: writes a real file, prints real output, exit code 0 — verified fresh, no API key needed.
- **Both error paths tested and confirmed graceful**: missing API key and missing input file both print a clear message and exit(1), rather than crashing with a raw stack trace.
- **Not verified**: the actual live call to the Anthropic API, since that needs a real `ANTHROPIC_API_KEY`, which isn't something I have access to on your behalf. The HTTP request/response handling follows the documented Messages API shape, but you should run it yourself with a real key before relying on it in an interview.

## Usage

```bash
javac *.java

export ANTHROPIC_API_KEY=your_key_here
java TestGeneratorApp DiscountCalculator.java
```

This generates `DiscountCalculatorTest.java` in the same directory, containing real JUnit 5 test methods.

## Running the offline tests

```bash
javac LogicTest.java
java -ea LogicTest
```

`-ea` enables Java's built-in `assert` statements (off by default at runtime). No JUnit or Maven needed — this is intentionally dependency-free so it runs anywhere a JDK is installed.

## Why I built it this way

Most "AI code tool" demos either need a heavy framework to even compile, or can't be verified without live API access. This one separates cleanly into: pure, offline-testable logic (`PromptBuilder`, `ResponseParser`) and a thin, single-purpose network layer (`TestGeneratorApp`). That split is a real engineering habit, not just a demo convenience — it's the same reason you'd unit test business logic independently from the I/O layer in a production service.

## Files

- `TestGeneratorApp.java` — entry point, handles file I/O and the Claude API call
- `PromptBuilder.java` — builds the prompt (pure function, tested)
- `ResponseParser.java` — strips markdown fences defensively (pure function, tested)
- `LogicTest.java` — assertion-based tests for the two pure classes above
- `DiscountCalculator.java` — sample input class with a couple of real edge cases (unknown tier, negative amount) for the generator to find

## Author

Naveena Mohanavel — Senior Software Engineer
[LinkedIn](https://www.linkedin.com/in/naveenaanurag)
