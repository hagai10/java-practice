package LeetCode;

import java.util.Arrays;

public class Problems26And27 {

    public static int ArraysProblem26(int[] arr){
        int k=1;
        boolean hasZero = false, hasZeroFirst = false;
        if(arr[0]==0) hasZeroFirst = true;
        for(int i=0;i<arr.length-1; i++) {
            if(arr[i]==0) hasZero =true;
            if (arr[i] != arr[i + 1]) k++;
            else arr[i] =0;
        }
        for(int i = hasZeroFirst ? 1:0; i<arr.length-1; i++) {
            if(arr[i]==0) {
                for (int j = i+1; j<arr.length; j++) {
                    if(hasZero && i>0 && arr[i-1]< 0 && arr[j]>0) continue;
                    if (arr[j] != 0) {
                        arr[i] = arr[j];
                        arr[j] = 0;
                        break;
                  }
              }
            }
        }
        // System.out.println(Arrays.toString(arr));
        return k;
    }

    public static int ArraysProblem27(int[] nums, int val){
        int k =0, numOfRemoved =0;
        for(int i=0;i<nums.length; i++){
            if(nums[i] ==val){
                numOfRemoved++;
                System.out.println(numOfRemoved);
                if(i!= nums.length-1){
                for(int j = i; j<nums.length-numOfRemoved; j++){
                    nums[j]=nums[j+1];
                    nums[nums.length-numOfRemoved]=0;
                }
                }
            }
        }
        System.out.println(Arrays.toString(nums));

        return nums.length - numOfRemoved;
    }
    public static void main(String[] args) {
       // int[]arr =  {0,1,1,2,2,2,3,3,3,3};
        int[]arr =  {0,1,2,1,6,2,0,1,1,5};
        //System.out.println(ArraysProblem26(arr));
        System.out.println(ArraysProblem27(arr,1));
    }
}