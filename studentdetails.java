import java.util.Scanner;
public class studentdetails{
    Scanner scan=new Scanner(System.in);
    String name;
    int rno;
    float marks;

        void name(){
            System.out.println("Enter your name:");
            name=scan.nextLine();
        }
        void rollno(){
            System.out.println("Enter your rollno:");
            rno=scan.nextInt();
        }
        void marks(){
            System.out.println("Enter your marks:");
             marks=scan.nextFloat();
        }
        void display(){
                System.out.println(name);
                System.out.println(rno);
                System.out.println(marks);
        }
    }
class dis{
    public static void main(String[] args) {
        prbm1 pb = new prbm1();
        pb.name();
        pb.rollno();
        pb.marks();
        pb.display();
    }
}
 
