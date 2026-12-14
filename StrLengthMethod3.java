import java.util.Scanner;

public class StrLengthMethod3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter length: ");
        int len = scan.nextInt();
        scan.nextLine(); // clear buffer

        String s = "";

        System.out.print("Enter the string: ");
        String input = scan.nextLine();

        for (int i = 0; i < len; i++) {
            s += input.charAt(i);
        }

        System.out.println(s);
    }
}

