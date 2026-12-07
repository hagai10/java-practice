package Recursion;

import org.w3c.dom.ls.LSOutput;
import java.lang.reflect.Array;
import java.security.spec.RSAOtherPrimeInfo;
import java.util.Arrays;

public class RecursionBasics {
    public static int fibonacci (int n){
        if(n<=0) return -1;
        if(n==1) return 1;
        if(n==2) return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public static int sumOfDigitsInNum (int number){
        if(number < 0) return -1;
        if(number == 0) return 0;
        return number%10 + sumOfDigitsInNum(number/10);
    }

    public static int numOfDigitsInNum (int number){
        if(number < 0) return -1;
        if(number == 0 ) return 0;
        return 1+numOfDigitsInNum(number/10);
    }

    public static int powerOfNum (int number){
        if(number <= 0) return 0;
        if(number == 1) return 1;
        return number*powerOfNum(number-1);
    }

    public static boolean palindrome (String str){
        if(str.isEmpty() || str.length() ==1) return true;
        else{
        if( str.charAt(0) != str.charAt(str.length()-1)) return false;
        else {
            return palindrome(str.substring(1,str.length()-1));
        }
        }
    }

    public static int bigDivide (int number,int potentialDivider){
        if(number<=0) return -1;
        if(potentialDivider <= 1) return -2;
        if(number%potentialDivider==0) return potentialDivider;
        else return bigDivide(number,potentialDivider-1);
    }

    public static int binarySearch (int [] arr , int k){
        if(arr.length==0) return -1;
        int middle = arr.length/2;
        if(arr[middle] ==k) return middle;
        else{
            if(arr[middle]< k) {
                int result = binarySearch(Arrays.copyOfRange(arr,middle+1,arr.length),k);
                return  result == -1 ? -1: result+middle+1;
            }
            else  return binarySearch(Arrays.copyOfRange(arr,0,middle),k);
        }
    }


    public static void main(String[] args) {
        //System.out.println(fibonacci(10));
        //int [] array = {1,3,5,9,80,85,92,99,101,104};
        //System.out.println(binarySearch(array,99));
        //System.out.println(sumOfDigitsInNum(7791));
        //System.out.println(numOfDigitsInNum(7705689));
        //System.out.println(palindrome("abbbba"));
        // System.out.println(powerOfNum(8));
        //System.out.println(bigDivide(49,48));

    }
}
