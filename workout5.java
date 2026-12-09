import java.util.Scanner;
public class workout5 {
     public static void main(String[] args) {
         Scanner scan=new Scanner(System.in);
         System.out.println("enter the number:");
         int num=scan.nextInt();
         int fact=1;
         while(num>0){
           fact=fact*num;
           num--;
         }
     System.out.println("the factorial of a number is :"+fact);
     }    
}
