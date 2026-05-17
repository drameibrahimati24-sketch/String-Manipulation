import java.util.Scanner;

public class SentenceAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        // 1. Total number of characters (excluding spaces)
        int totalChars = sentence.length();

        // 2. Total number of words
        String[] words = sentence.trim().split("\\s+");
        int totalWords = words.length;

        // 3. Uppercase
        String uppercase = sentence.toUpperCase();

        // 4. Lowercase
        String lowercase = sentence.toLowerCase();

        // 5. Reverse the sentence (character by character)
        String reversed = new StringBuilder(sentence).reverse().toString();

        // 6. Count vowels (ignore spaces and case)
        int vowelCount = 0;
        for (char c : sentence.toLowerCase().toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowelCount++;
            }
        }

        // 7. Count consonants (letters only, excluding vowels)
        int consonantCount = 0;
        for (char c : sentence.toLowerCase().toCharArray()) {
            if (Character.isLetter(c) && c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
                consonantCount++;
            }
        }

        // 8. Check palindrome (ignore spaces and case)
        String cleaned = sentence.toLowerCase().replace(" ", "");
        String cleanedReversed = new StringBuilder(cleaned).reverse().toString();
        String palindrome = cleaned.equals(cleanedReversed) ? "Yes" : "No";

        // Display results
        System.out.println("\nTotal Characters: " + totalChars);
        System.out.println("Total Words: " + totalWords);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("Lowercase: " + lowercase);
        System.out.println("Reverse: " + reversed);
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + consonantCount);
        System.out.println("Palindrome: " + palindrome);

        scanner.close();
    }
}
