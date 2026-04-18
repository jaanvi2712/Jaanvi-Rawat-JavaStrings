public class StringPractice {
    public static void main(String[] args) {

        // Step 1: Create strings
        String str1 = "Hello";
        String str2 = "World";

        // 1. length()
        System.out.println("Length of str1: " + str1.length());

        // 2. concat()
        String combined = str1.concat(" " + str2);
        System.out.println("Concatenated string: " + combined);

        // 3. toUpperCase()
        System.out.println("Uppercase: " + combined.toUpperCase());

        // 4. substring()
        System.out.println("Substring (0-5): " + combined.substring(0, 5));

        // 5. equals()
        System.out.println("str1 equals 'hello'? " + str1.equals("hello"));

        // 6. replace()
        System.out.println("Replace 'World' with 'Java': " + combined.replace("World", "Java"));

        // 7. charAt()
        System.out.println("Character at index 1: " + str1.charAt(1));
    }
}
