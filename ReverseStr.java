public class ReverseStr{
    public static void main(String[] args) {
        String s1 = "PREETHI";
        String s2 = " ";
        for(int i=s1.length()-1;i>=0;i--){
           s2=s2+s1.charAt(i);
        }
        System.out.println("the reverse of a string is"+s2);
    }   
}
