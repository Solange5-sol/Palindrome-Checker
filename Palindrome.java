import java.util.Scanner;

public class Palindrome {

    public Palindrome() {
        Scanner scanner = new Scanner(System.in);
        String text = input(scanner);
        checkPalindrome(text);
        scanner.close();
    }

    public String input(Scanner scanner) {
        String text = "";
        while (text.isEmpty()) {
            System.out.print("Enter a word: ");
            text = scanner.nextLine();
        }
        return text;
    }

    public void checkPalindrome(String text) {
        if (isPalindrome(text)) {
            System.out.println(text + " is a palindrome!");
        } else {
            System.out.println(text + " is not a palindrome.");
        }
    }

    private boolean isPalindrome(String text) {
        text = text.toLowerCase();
        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}

