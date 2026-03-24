package validation_with_regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main2 {
    public static void main(String[] args) {

        String phone  = "+998931343808";

        Pattern pattern = Pattern.compile("^(\\+998)(90|91|93)(\\d{7})$");

        Matcher matcher = pattern.matcher(phone);
        System.out.println(matcher.matches());
    }
}
