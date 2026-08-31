/**
 * Lightweight assertion-based tests for the pure/deterministic logic
 * (PromptBuilder, ResponseParser). No JUnit dependency needed - run with:
 *
 *   javac *.java
 *   java -ea LogicTest
 *
 * The -ea flag enables Java's built-in assert statements, which are
 * disabled by default at runtime.
 */
public class LogicTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testPromptBuilderIncludesClassName();
        testPromptBuilderIncludesSourceCode();
        testPromptBuilderRequestsJUnit5();
        testResponseParserStripsMarkdownFences();
        testResponseParserHandlesNoFences();
        testResponseParserStripsLeadingTrailingWhitespace();

        System.out.println("\n" + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    private static void testPromptBuilderIncludesClassName() {
        String prompt = PromptBuilder.buildTestGenerationPrompt("Calculator", "public class Calculator {}");
        check("prompt includes class name", prompt.contains("Calculator"));
    }

    private static void testPromptBuilderIncludesSourceCode() {
        String source = "public int add(int a, int b) { return a + b; }";
        String prompt = PromptBuilder.buildTestGenerationPrompt("Calc", source);
        check("prompt includes source code", prompt.contains(source));
    }

    private static void testPromptBuilderRequestsJUnit5() {
        String prompt = PromptBuilder.buildTestGenerationPrompt("Calc", "code");
        check("prompt requests JUnit 5", prompt.contains("JUnit 5"));
    }

    private static void testResponseParserStripsMarkdownFences() {
        String raw = "```java\npublic class FooTest {\n  // test\n}\n```";
        String result = ResponseParser.extractJavaCode(raw);
        check("strips opening and closing fences", !result.contains("```"));
        check("preserves actual code content", result.contains("public class FooTest"));
    }

    private static void testResponseParserHandlesNoFences() {
        String raw = "public class FooTest {\n  // test\n}";
        String result = ResponseParser.extractJavaCode(raw);
        check("handles response with no fences unchanged", result.equals(raw));
    }

    private static void testResponseParserStripsLeadingTrailingWhitespace() {
        String raw = "   \n\npublic class FooTest {}\n\n   ";
        String result = ResponseParser.extractJavaCode(raw);
        check("trims whitespace", result.equals("public class FooTest {}"));
    }
}
