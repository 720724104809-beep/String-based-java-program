import java.util.Scanner;

public class PasswordStrength {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special = false;

        for (char ch : password.toCharArray()) {

            if (Character.isUpperCase(ch)) upper = true;
            else if (Character.isLowerCase(ch)) lower = true;
            else if (Character.isDigit(ch)) digit = true;
            else special = true;
        }

        int score = 0;

        if (password.length() >= 8) score++;
        if (upper) score++;
        if (lower) score++;
        if (digit) score++;
        if (special) score++;

        System.out.println("\nPassword Analysis:");

        System.out.println("Length: " +
                           (password.length() >= 8 ? "Valid" : "Invalid"));
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Digit: " + digit);
        System.out.println("Special Character: " + special);

        if (score == 5) {
            System.out.println("Password Strength: Very Strong");
        } else if (score >= 3) {
            System.out.println("Password Strength: Medium");
        } else {
            System.out.println("Password Strength: Weak");
        }

        sc.close();
    }
}
