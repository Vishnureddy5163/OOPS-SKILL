package task22;

public class Prgrm2 {
    public static void main(String[] args) {
        String original = "  Java Programming  ";

        // 1. Length of the string
        System.out.println("Length: " + original.length());

        // 2. Convert to upper and lower case
        System.out.println("Uppercase: " + original.toUpperCase());
        System.out.println("Lowercase: " + original.toLowerCase());

        // 3. Trim whitespace
        String trimmed = original.trim();
        System.out.println("Trimmed: '" + trimmed + "'");

        // 4. Substring
        System.out.println("Substring (5 to 16): " + trimmed.substring(5, 16));

        // 5. Replace text
        String replaced = trimmed.replace("Java", "Python");
        System.out.println("Replaced: " + replaced);

        // 6. Concatenate strings
        String result = trimmed.concat(" is fun!");
        System.out.println("Concatenated: " + result);

        // 7. Character at specific index
        System.out.println("Character at index 2: " + trimmed.charAt(2));

        // 8. Check if string contains a word
        System.out.println("Contains 'Program': " + trimmed.contains("Program"));

        // 9. Split the string into words
        String[] words = trimmed.split(" ");
        System.out.println("Words:");
        for (String word : words) {
            System.out.println("- " + word);
        }

        // 10. Compare strings ignoring case
        String another = "java programming";
        System.out.println("Equals ignore case: " + trimmed.equalsIgnoreCase(another));
    }
}
