public class Palindrome {
    public static void main(String[] args) {

        String str = "madam";
        String rev = "";
        System.out.println("Original String:"+str);
        for(int i = str.length()-1; i >= 0; i--){
            rev += str.charAt(i);
        }
         System.out.println("Reverse String:"+rev);
        if(str.equals(rev))
           
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}