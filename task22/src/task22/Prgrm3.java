package task22;

import java.util.Scanner;

public class Prgrm3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from user (like scanf)
        System.out.print("Enter a string: ");
        String original = sc.nextLine();  // like scanf("%s", ...) in C

        // Showing immutability
        String modified = original.toUpperCase();

        System.out.println("\nOriginal String: " + original);  // remains unchanged
        System.out.println("Modified String (toUpperCase): " + modified);

        // Replacing a part of the string (creates a new object)
        String replaced = original.replace("a", "@");
        System.out.println("String after replace: " + replaced);
        System.out.println("Original remains unchanged: " + original);

        sc.close();
    }
}
