/**
 * Cleans up Claude's response before writing it to a .java file.
 * Even with explicit "no markdown fences" instructions in the prompt, models
 * sometimes wrap code in ```java ... ``` anyway - this strips that defensively
 * rather than trusting the prompt alone, since a fence left in would produce
 * a file that doesn't compile.
 */
public class ResponseParser {

    public static String extractJavaCode(String rawResponse) {
        String trimmed = rawResponse.trim();

        if (trimmed.startsWith("```")) {
            int firstNewline = trimmed.indexOf('\n');
            if (firstNewline != -1) {
                trimmed = trimmed.substring(firstNewline + 1);
            }
        }

        if (trimmed.endsWith("```")) {
            trimmed = trimmed.substring(0, trimmed.lastIndexOf("```"));
        }

        return trimmed.trim();
    }
}
