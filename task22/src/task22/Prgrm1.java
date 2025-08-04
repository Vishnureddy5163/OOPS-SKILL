package task22;

public class Prgrm1 {
    public static void main(String[] args) {
        // Creating Strings
        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");
        String str4 = "java";

        // Comparing using '=='
        System.out.println("Using == operator:");
        System.out.println("str1 == str2 : " + (str1 == str2));   // true
        System.out.println("str1 == str3 : " + (str1 == str3));   // false

        // Comparing using .equals()
        System.out.println("\nUsing .equals():");
        System.out.println("str1.equals(str2) : " + str1.equals(str2)); // true
        System.out.println("str1.equals(str3) : " + str1.equals(str3)); // true
        System.out.println("str1.equals(str4) : " + str1.equals(str4)); // false

        // Comparing using .equalsIgnoreCase()
        System.out.println("\nUsing .equalsIgnoreCase():");
        System.out.println("str1.equalsIgnoreCase(str4) : " + str1.equalsIgnoreCase(str4)); // true

        // Comparing using .compareTo()
        System.out.println("\nUsing .compareTo():");
        System.out.println("str1.compareTo(str2) : " + str1.compareTo(str2)); // 0
        System.out.println("str1.compareTo(\"Python\") : " + str1.compareTo("Python")); // negative
    }
}
