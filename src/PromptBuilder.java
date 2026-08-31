/**
 * Builds the prompt sent to Claude to generate JUnit tests for a given Java source file.
 * Kept as pure string logic - no network calls - so it's fully unit-testable offline.
 */
public class PromptBuilder {

    public static String buildTestGenerationPrompt(String className, String sourceCode) {
        return "Generate JUnit 5 tests for the following Java class.\n\n"
                + "Class name: " + className + "\n\n"
                + "Source code:\n"
                + "```java\n"
                + sourceCode
                + "\n```\n\n"
                + "Requirements:\n"
                + "- Cover the normal/happy path\n"
                + "- Cover edge cases you can identify from the code (boundary values, invalid input, exceptions thrown)\n"
                + "- Use JUnit 5 (org.junit.jupiter.api) and standard assertions\n"
                + "- Respond with ONLY the complete test class Java code, no explanation, no markdown fences\n"
                + "- Name the test class " + className + "Test";
    }
}
