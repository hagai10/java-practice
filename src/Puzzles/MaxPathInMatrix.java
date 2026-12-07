package Puzzles;

public class MaxPathInMatrix {
    public static int maxPath(int [][]matrix){
        int max = Integer.MIN_VALUE;
        int [][] tampMatrix = new int[matrix.length][matrix[0].length];
        for(int i=0; i<matrix.length;i++){
            for(int j=0; j<matrix[0].length;j++){
                max= Math.max(max,maxPathOfOneSpace(matrix,i,j,tampMatrix,new boolean[matrix.length][matrix[0].length]));        }
        }
        return max;
    }
    public static int maxPathOfOneSpace (int [][]matrix, int i, int j, int[][] tampMatrix, boolean[][] visit){
        if(i<0 || j<0 || i>= matrix.length || j>= matrix[0].length) return 0;
        if(visit[i][j]) return 0;
        else{
            visit[i][j]= true;
            int up =  maxPathOfOneSpace(matrix ,i-1,j,tampMatrix,visit);
            int down = maxPathOfOneSpace(matrix ,i+1,j,tampMatrix,visit);
            int left = maxPathOfOneSpace(matrix , i,j-1,tampMatrix,visit);
            int right = maxPathOfOneSpace(matrix , i,j+1,tampMatrix,visit);
            //visit[i][j]=false;
            tampMatrix[i][j]= matrix[i][j]+ Math.max(Math.max(up,down),Math.max(left,right));

        }
        return tampMatrix[i][j];
    }

    public static void main(String[] args) {
        int [][] matrix = {{1,2,3},{4,5,6},{1,1,2}};
        System.out.println(maxPath(matrix));
    }
}
