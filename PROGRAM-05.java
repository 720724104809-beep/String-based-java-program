import java.util.Scanner;

public class LongestPalindrome {

    static String longestPalindrome(String str) {
        if (str.isEmpty()) return "";

        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < str.length(); i++) {

            int left = i;
            int right = i;

            while (left >= 0 && right < str.length()
                    && str.charAt(left) == str.charAt(right)) {
                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }
                left--;
                right++;
            }

            left = i;
            right = i + 1;

            while (left >= 0 && right < str.length()
                    && str.charAt(left) == str.charAt(right)) {
                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }
                left--;
                right++;
            }
        }

        return str.substring(start, start + maxLength);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Longest Palindrome: " +
                           longestPalindrome(str));

        sc.close();
    }
}

