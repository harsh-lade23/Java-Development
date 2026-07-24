package stream;


import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/*

Challenge 1: The Data Cleaner (Easy)
Scenario: Users often type their names with weird capitalization and extra spaces when signing up for an app.
Data: List<String> rawNames = Arrays.asList("  harsh ", "RAHUL", " aMit  ", "priya");
Task: 1. Create a Stream from this list.
2. Remove the leading/trailing spaces from each name (hint: .trim()).
3. Convert every name to lowercase.
4. Collect them into a new List and print it.
Expected Output: [harsh, rahul, amit, priya]

 */
public class Challenge1 {
    public static void main(String[] args) {
        List<String> rawNames = Arrays.asList("  harsh ", "RAHUL", " aMit  ", "priya");

        List<String> processedNames = rawNames.stream()
                .map((item)-> item.trim().toLowerCase())
                .toList();

        System.out.println(processedNames);
    }
}
