package Training;

import java.util.Stack;

public class StringsTraining {

    private static boolean balance (String s){
        Stack<Character> stack = new Stack<>();
      for(int i =0; i<s.length(); i++)  {
          if(s.charAt(i)=='(' || s.charAt(i) == '{' || s.charAt(i)=='[')
              stack.push(s.charAt(i));
          if(s.charAt(i)==')' || s.charAt(i) == '}' || s.charAt(i)==']'){
              if(stack.isEmpty())return false;
              else{
              char check = stack.pop();
              if(check == '(' && s.charAt(i) != ')' || check == '[' && s.charAt(i) != ']' || check == '{' && s.charAt(i) != '}')
                  return false;
              }
          }
      }
        return  true;
    }

    private static boolean palindrome (String s){
        boolean isPalindrome = true;
        for(int i = 0; i<s.length()/2; i++){
            if(s.charAt(i) != s.charAt(s.length()-1-i)){
                isPalindrome = false;
                break;
            }
        }
        return isPalindrome;
    }

    public static void main(String[] args) {
        String word = "ab{a[b]}aaa(n)";
        String word1 = "ab{a[b]}aaa(n]";
        String word2 = "121213";
       // System.out.println(balance(word));
       // System.out.println(balance(word1));
        System.out.println(palindrome(word2));
    }
}
