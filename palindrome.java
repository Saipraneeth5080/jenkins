public class palindrome {
    public static void main(String[] args) {
        if (args.length == 0){
            System.out.println("Please provide a string to check!");
            return;
        }
        string word = args[0];//take word from argument
        if(isPalindrome(word)){
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
    public static boolean isPalindrome(string str){
        string reversed = new stringBuilder(str).reverse().tostring();
        return str.equalsgnoreCase(reversed);
    }
}