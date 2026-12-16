import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word or sentence: ");
        String text = sc.nextLine();

        String lower = text.toLowerCase();
        int vowels = 0;
        int consonants = 0;
        int words = 0;
        boolean inWord = false;

        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            } else if (c >= 'a' && c <= 'z') {
                consonants++;
            }

            if (c != ' ' && !inWord) {
                words++;
                inWord = true;
            } else if (c == ' ') {
                inWord = false;
            }
        }

        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        System.out.println("\nVowels     : " + vowels);
        System.out.println("Consonants : " + consonants);
        System.out.println("Words      : " + words);
        System.out.println("Reversed   : " + reversed);

        if (text.equalsIgnoreCase(reversed)) {
            System.out.println("Palindrome : Yes");
        } else {
            System.out.println("Palindrome : No");
        }

        sc.close();
    }
}