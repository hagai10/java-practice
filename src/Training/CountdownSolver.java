package Training;

import java.util.Objects;

public class CountdownSolver {

    public static void Countdown (int [] numbers, int result){
        String allCombinations = "";
        try {
            if (numbers.length <= 1) allCombinations = "no numbers";
            else {
                for (int i = 0; i < numbers.length - 1; i++) {
                    for (int j = 0; j < numbers.length; j++) {
                        if (i != j) {
                            int tampSum = numbers[i] + numbers[j];
                            int tampSub = numbers[i] - numbers[j];
                            int tampPower = numbers[i] * numbers[j];
                            String tampStringAdd = numbers[i] + " + " + numbers[j];
                            String tampStringSub = numbers[i] + " - " + numbers[j];
                            String tampStringMulti = numbers[i] + " * " + numbers[j];
                            if (numbers[i] % numbers[j] == 0 && numbers[j]!=0) {
                                int tampDivide = numbers[i] / numbers[j];
                                if (tampDivide == result)
                                    allCombinations = allCombinations + " " + numbers[i] + " / " + numbers[j] + " = " + result;
                                String tampStringDivide = numbers[i] + " / " + numbers[j];
                                allCombinations = add(allCombinations, tampStringAdd, numbers, tampSum, i, j, result);
                                allCombinations = sub(allCombinations, tampStringSub, numbers, tampSub, i, j, result);
                                allCombinations = multi(allCombinations, tampStringMulti, numbers, tampPower, i, j, result);
                                allCombinations = divide(allCombinations, tampStringDivide, numbers, tampDivide, i, j, result);
                            }
                            if (tampSum == result)
                                allCombinations = allCombinations + " " + numbers[i] + " + " + numbers[j] + " = " + result;
                            if (tampSub == result)
                                allCombinations = allCombinations + " " + numbers[i] + " - " + numbers[j] + " = " + result;
                            if (tampPower == result)
                                allCombinations = allCombinations + " " + numbers[i] + " * " + numbers[j] + " = " + result;

                            allCombinations = add(allCombinations, tampStringAdd, numbers, tampSum, i, j, result);
                            allCombinations = add(allCombinations, tampStringSub, numbers, tampSub, i, j, result);
                            allCombinations = add(allCombinations, tampStringMulti, numbers, tampPower, i, j, result);
                            allCombinations = sub(allCombinations, tampStringAdd, numbers, tampSum, i, j, result);
                            allCombinations = sub(allCombinations, tampStringSub, numbers, tampSub, i, j, result);
                            allCombinations = sub(allCombinations, tampStringMulti, numbers, tampPower, i, j, result);
                            allCombinations = multiAfterAddOrSub(allCombinations, tampStringAdd, numbers,"add" ,i, j, result);
                            allCombinations = multiAfterAddOrSub(allCombinations, tampStringSub, numbers, "sub", i, j, result);
                            allCombinations = multi(allCombinations, tampStringMulti, numbers, tampPower, i, j, result);
                            allCombinations = divideAfterAddOrSub(allCombinations, tampStringAdd, numbers, "add", i, j, result);
                            allCombinations = divideAfterAddOrSub(allCombinations, tampStringSub, numbers, "sub", i, j, result);
                            allCombinations = divide(allCombinations, tampStringMulti, numbers, tampPower, i, j, result);

                        }
                    }
                }
            }
            if (allCombinations.isEmpty()) allCombinations = "No solution for " + result;
        }catch (Exception NullPointerException){
            allCombinations = "no numbers";
        }
        System.out.println(allCombinations);
    }

    public static String add (String currentString, String tampString,int [] arr, int currentValue, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(currentValue+arr[k] == result) currentString = currentString+ " "+tampString+ " + " +arr[k]+ " = " +result;
            }
        }
      return currentString;
    }

    public static String sub (String currentString, String tampString, int [] arr, int currentValue, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(currentValue-arr[k] == result) currentString = currentString+" "+tampString+ " - " +arr[k]+ " = " +result;
            }
        }
        return currentString;
    }

    public static String multi (String currentString, String tampString,int [] arr, int currentValue, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(currentValue*arr[k] == result) currentString = currentString+ " "+tampString+ " * " +arr[k]+ " = " +result;
            }
        }
        return currentString;
    }

    public static String divide (String currentString,String tampString, int [] arr, int currentValue, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(currentValue%arr[k]==0 && arr[k]!=0) {
                   if (currentValue / arr[k] == result) currentString = currentString + " "+tampString+" / " + arr[k] + " = " + result;
                }
            }
        }
        return currentString;
    }
    public static String multiAfterAddOrSub (String currentString, String tampString,int [] arr,String status, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(Objects.equals(status, "add")) {
                    if (arr[i] + (arr[j] * arr[k]) == result)
                        currentString = currentString + " " + tampString + " * " + arr[k] + " = " + result;
                }else{
                    if (arr[i] - (arr[j] * arr[k]) == result)
                        currentString = currentString + " " + tampString + " * " + arr[k] + " = " + result;
                }
            }
        }
        return currentString;
    }

    public static String divideAfterAddOrSub (String currentString, String tampString,int [] arr,String status, int i, int j, int result){
        for(int k=0; k<arr.length; k++){
            if(k!=i && k!=j){
                if(arr[j]%arr[k]==0 && arr[k]!=0){
                if(Objects.equals(status, "add")) {
                    if (arr[i] + (arr[j] / arr[k]) == result)
                        currentString = currentString + " " + tampString + " / " + arr[k] + " = " + result;
                }else{
                    if (arr[i] - (arr[j] / arr[k]) == result)
                        currentString = currentString + " " + tampString + " / " + arr[k] + " = " + result;
                }
            }
        }
        }

        return currentString;
    }

    public static void main(String[] args) {
        int[] numbers = {9,4,1,50,25,6,29,43,134,812};
        Countdown(numbers,191);
        Countdown(numbers,4915);
        Countdown(numbers,5130);
        Countdown(null,5002);
        Countdown(numbers,16250);
    }
}
