public class CountCharacters {
    public static void main(String[] args) {
        String s1 = "12345";
        int temp = 0;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i) !=' '){
                temp=temp+1;
            }
        }
        System.out.println("the count of numbers is:" +temp);
    } 
}
