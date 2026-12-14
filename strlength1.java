import java.util.Scanner;
public class strlength1{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int len=Integer.parseInt(scan.nextLine());
        String s="";
        for(int i=0;i<len;i++){
            char ch=scan.nextLine().charAt(0);
            s+=ch;
        }
    System.out.println(s);
  }
}
