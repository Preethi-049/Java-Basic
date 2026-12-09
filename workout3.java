import java.util.Scanner;
public class workout3 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = scan.nextInt();
        int arr[ ] = new int[size];
        int sum=0;
        for(int i=0;i<size;i++){
          System.out.println("the elements in the array are:");
          arr[i]=scan.nextInt();
          sum=sum+arr[i];
        }
    System.out.println("the sum of the digits:"+sum);
    }
}
