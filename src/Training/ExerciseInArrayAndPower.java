package Training;

import java.util.Arrays;

public class ExerciseInArrayAndPower {

    public static int power (int x, int y){
        if (y==0)  return 1;
        if(y>1){
            int tamp = x;
            for(int i=1; i<y; i++)
                x*=tamp;
        }
        return x;
    }

    public static int searchInsert (int[] nums, int target) {
        int ans=0;
        for(int i=0; i< nums.length; i++) {
            if (nums[i] == target){
                ans = i;
                break;
            }
            else {
                if (nums[i] > target) {
                    ans = i;
                    break;
                }
                else {
                    if(nums[i]<target) ans= i+1;
                    else ans= i;
                }
            }
        }
        return ans;
    }

    public static  void rotateArr (int [] arr , int k) {
        int[] tampArr = new int[k];
        for (int i = arr.length - k, j = 0;i < arr.length  && j < tampArr.length;i++, j++){
            tampArr[j] = arr[i];
        }
        System.out.println(Arrays.toString(tampArr));
        for (int i = 0; i < arr.length - k; i++) {
            arr[i + k] = arr[i];
        }
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < tampArr.length; i++) {
            arr[i] = tampArr[i];
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        System.out.println(power(2,5));
        int [] arr = {1,3,5,6,9,89};
        System.out.println(searchInsert(arr,7));
        rotateArr(arr,4);
    }
}



