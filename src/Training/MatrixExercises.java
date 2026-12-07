package Training;

import java.util.Arrays;
import java.util.Stack;

public class MatrixExercises {
    public static void updateMatrix (int [][] matrix, int k){
        if(k>= matrix.length) {
            for(int i=0; i< matrix.length; i++){
                for(int j=0; j< matrix.length; j++)
                    matrix[i][j]=-1;
            }
        }
        else {
            for(int i=0; i< matrix.length; i++){
               if(i==k){
                   for(int j=0; j< matrix.length; j++)
                       matrix[i][j]=k;
               }else matrix[i][k] =k;
            }
        }
    }

    public static boolean balancedMatrix (char [][] matrix){
        if(matrix==null) return false;
        else{
            Stack<Character> s = new Stack<>();
            if(matrix[0][0]==')' || matrix[0][0]==']' || matrix[0][0]=='}') return false;
            else{
                for(int i=0; i< matrix.length; i++){
                    for(int j=0; j<matrix[i].length; j++){
                        if(matrix[i][j]=='(' || matrix[i][j]=='[' || matrix[i][j]=='{') s.push(matrix[i][j]);
                        else{
                            if(matrix[i][j]==')' || matrix[i][j]==']' || matrix[i][j]=='}'){
                                if(s.isEmpty()) return false;
                                else{
                                    char currentChar = s.pop();
                                    if(matrix[i][j]==')' && currentChar != '(' || matrix[i][j]==']' && currentChar != '[' || matrix[i][j]=='}' && currentChar != '{') return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return  true;
    }

    public static void main(String[] args) {
        int [][] matrix = new int [4][4];
        updateMatrix(matrix,3);
        for (int i = 0; i < matrix.length ; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
        char [][] matrix1 = {{'{','[','(','['},{']',')',']','}'}};
        System.out.println(balancedMatrix(matrix1));

    }
}
