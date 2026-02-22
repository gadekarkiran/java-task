import java.util.Scanner;

public class function{
public void greet(){
System.out.println("Hello World");
}

public int subtract(int a,int b){


int result = a - b;

return result;
}
public static void main(String args[]){

function obj = new function();

obj.greet();

Scanner sc = new Scanner(System.in);

System.out.print("Enter two digits ");

int a = sc.nextInt();

int b = sc.nextInt();

int ans = obj.subtract(a , b);

System.out.println("The diffrence is "+ans);
}
}