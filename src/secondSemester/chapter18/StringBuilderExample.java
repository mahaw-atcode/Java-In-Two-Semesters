package secondSemester.chapter18;

public class StringBuilderExample {
    public static void main(String[] args) {
        // 1. Create a StringBuilder
        StringBuilder sb = new StringBuilder("Java");

        // 2. Append text
        sb.append(" Programming");
        System.out.println("After append: " + sb); // Output: Java Programming

        // 3. Insert text at a specific index (index 4 is right after "Java")
        //sb.insert(4, ScaleUpOrDown()); // Let's insert " Language" instead
        // Or simply:
        sb.insert(4, " Language");
        System.out.println("After insert: " + sb); // Output: Java Language Programming

        // 4. Delete a portion of the text (removes " Language")
        //sb.eliminate or delete:
        sb.delete(4, 13);
        // Correct usage:
        sb.delete(4, 13);
        System.out.println("After delete: " + sb); // Output: Java Programming

        // 5. Reverse the text
        sb.reverse();
        System.out.println("After reverse: " + sb); // Output: gnimmargorP avaJ

        // Reverse it back to normal
        sb.reverse();

        // 6. Convert back to a standard String
        String finalResult = sb.toString();
        System.out.println("Final String: " + finalResult);
    }
}