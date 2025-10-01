package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Eg{

	public static void main(String[] args) {
		String text = "The dog is barking.";
        String find = "dog";

        Pattern compiledPattern = Pattern.compile(find);
        Matcher matcher = compiledPattern.matcher(text);

        if (matcher.find()) {
            System.out.println("Match found: " + matcher.group());
        } else {
            System.out.println("No match found.");
        }
        
        System.out.println("check");

	}

}
