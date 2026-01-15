package VAM_Tests;

import java.util.regex.Pattern;

public class PostalNumberRegexTest {

   private static final Pattern POSTAL_PATTERN =
           Pattern.compile("^$|^(?=.*\\S)[a-zA-Z0-9\\-][a-zA-Z0-9 \\-]*$");  //Solution : VAM 127289

//    private static final Pattern POSTAL_PATTERN =
//            Pattern.compile("^[a-zA-Z0-9\\-]*$"); //Not allowed any space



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
                "@123"
        };

        for (String test : testCases) {
            boolean matches = POSTAL_PATTERN.matcher(test).matches();
            System.out.printf("Input: '%s' -> %s%n",
                    test.replace(" ", "␣"),
                    matches ? "VALID" : "INVALID");
        }
    }
}