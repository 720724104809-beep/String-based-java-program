import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().toLowerCase();

        String[] words = sentence.split("\\s+");

        Map<String, Integer> frequency = new LinkedHashMap<>();

        for (String word : words) {
            word = word.replaceAll("[^a-z0-9]", "");

            if (!word.isEmpty()) {
                frequency.put(word,
                    frequency.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("Word Frequencies:");

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {
            System.out.println(entry.getKey() + " = " +
                               entry.getValue());
        }

        sc.close();
    }
}
