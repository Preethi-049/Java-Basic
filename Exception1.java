import java.io.*;
import java.util.*;

class Exception1 {
    public static void main(String args[]) {
        int a, b, c;

        try {
            System.out.println("Enter a and b:");
            Scanner s = new Scanner(System.in); // Scanner class to read user input
            a = s.nextInt();
            b = s.nextInt();
            c = a / b;  // may cause ArithmeticException if b = 0
            System.out.println(c);
        }
        catch (Exception e) {
            System.out.println("Arithmetic Exception");
        }
        finally {
            System.out.println("Thank you");
        }
    }
}
