public class arrays {

    public static void main(String[] args) {

        // Declare and initialize array
        int[] marks = {78, 85, 92, 66, 74};

        // Print array length
        System.out.println("Array length: " + marks.length);

        // Using for loop
        System.out.println("Marks list:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Index " + i + " = " + marks[i]);
        }

        // Update value
        marks[2] = 95;
        System.out.println("\nAfter updating index 2:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Index " + i + " = " + marks[i]);
        }

        // Foreach loop example
        String[] fruits = {"Apple", "Banana", "Mango", "Orange"};

        System.out.println("\nUsing foreach loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}