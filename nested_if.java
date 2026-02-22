import java.util.*;

public class nested_if {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            if (age == 18) {
                System.out.println("Apply for voting card");
            } else {
                System.out.println("You are eligible for vote");
            }
        } else {
            System.out.println("You are not eligible for vote");
        }
    }
}