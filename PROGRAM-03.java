import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class DuplicateCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        Map<Character, Integer> count = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            if (!Character.isWhitespace(ch)) {
                count.put(ch, count.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("Duplicate Characters:");

        boolean found = false;

        for (Map.Entry<Character, Integer> entry :
                count.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " = " +
                                   entry.getValue());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No duplicate characters");
        }

        sc.close();
    }
}
