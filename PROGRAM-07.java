import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicateWords {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split("\\s+");

        Set<String> uniqueWords = new LinkedHashSet<>();

        for (String word : words) {
            uniqueWords.add(word);
        }

        StringBuilder result = new StringBuilder();

        for (String word : uniqueWords) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(word);
        }

        System.out.println("After Removing Duplicates:");
        System.out.println(result);

        sc.close();
    }
}
