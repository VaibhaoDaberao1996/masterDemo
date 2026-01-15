package VAM_Tests;

import java.util.regex.Pattern;

public class PostalValidator {

    private static final String POSTAL_REGEX = "^$|^[A-Za-z0-9-][A-Za-z0-9\\- ]*$";
    private static final Pattern POSTAL_PATTERN = Pattern.compile(POSTAL_REGEX);

    public static void main(String[] args) {

        String[] testCases = {
                "3475ik",
                "AB-12",
                "34 75 ik",
                " 56  88  99",
                "     ",
                " ",
                "",
                "35  46   ",
                "12345678901234567",
                "@123",
                "-123",
                "-AB 12",

        };

        for (String test : testCases) {
            boolean isValid = POSTAL_PATTERN.matcher(test).matches();

            System.out.printf(
                    "Input: '%s' -> %s%n",
                    test.replace(" ", "␣"),
                    isValid ? "VALID ✅" : "INVALID ❌"
            );
        }
    }
}
