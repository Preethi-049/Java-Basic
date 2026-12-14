import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the number:");
        int num=scan.nextInt();
        int sum=0;
        while(num!=0){
            int digit=num%10;
            sum=sum+digit;
            num=num/10;
        }
        System.err.println("the sum of the digits in a number is:"+sum);
    }
}
