	// Interface Definition
interface StringOperations {
    String string_reverse(); // Method to reverse the string
    int string_len();        // Method to calculate the length of the string
}

// Implementation of the Interface
class StringManipulator implements StringOperations {
    private String str;

    // Constructor to initialize the string
    public StringManipulator(String str) {
        this.str = str;
    }

    // Implementing the string_reverse method
    @Override
    public String string_reverse() {
        return new StringBuilder(str).reverse().toString();
    }

    // Implementing the string_len method
    @Override
    public int string_len() {
        return str.length();
    }
}

// Main Class to Test the Interface and Implementation
public class Main {
    public static void main(String[] args) {
        StringManipulator manipulator = new StringManipulator("Hello, World!");

        System.out.println("Original String: " + manipulator.string_reverse()); // Reversed String
        System.out.println("Length of String: " + manipulator.string_len());    // Length of String
    }
}
