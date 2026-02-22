import java.util.*;

public class ifelse_Statement {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks = sc.nextInt();
            if(marks>=35){
                System.out.println("you are passed.");
            }
            else{
                System.out.println("you are fail.");
            }
    }
}
