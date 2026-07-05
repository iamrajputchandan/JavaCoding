package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class Matrix {
	
	 public static int maxSum(int[][] matrix){
	        int maxSum=0;

	        //Find max sum of longest diagonal path and upper triangle
	        System.out.println("the length: "+matrix.length);
	        
	        /* Case 1: i = 0 → Start at (0,0)
			x=0, y=0 → matrix[0][0] = 1 → diagonalSum=1 → maxSum=1
			x=1, y=1 → matrix[1][1] = 5 → diagonalSum=6 → maxSum=6
			x=2, y=2 → matrix[2][2] = 9 → diagonalSum=15 → maxSum=15
			
			
			📊 Diagonal Path:
			
			[1]   .    .
			 .   [5]   .
			 .    .   [9]
			
			Case 2: i = 1 → Start at (0,1)
			x=0, y=1 → matrix[0][1] = 2 → diagonalSum=2 → maxSum=15
			x=1, y=2 → matrix[1][2] = 6 → diagonalSum=8 → maxSum=15
			
			
			📊 Diagonal Path:
			
			 .  [2]   .
			 .    .  [6]
			 .    .    .
			
			Case 3: i = 2 → Start at (0,2)
			x=0, y=2 → matrix[0][2] = 3 → diagonalSum=3 → maxSum=15
			
			
			📊 Diagonal Path:
			
			 .    .  [3]
			 .    .    .
			 .    .    .
			
			✅ Final Outcome from This Block
			
			Checked all diagonals starting from the first row.
			
			The largest diagonal sum found = 15. */
	        for (int i = 0; i < matrix.length; i++){
	            int x = 0;
	            int y = i;
	            int diagonalSum = 0;
	            for (int j = i; j < matrix.length; j++){
	                diagonalSum += matrix[x][y];
	                x += 1;
	                y += 1;

	                if ( diagonalSum > maxSum) {
	                    maxSum = diagonalSum;
	                }
	            }
	        }

	        //Find max sum of lowest diagonal path
	        for (int i = 1; i < matrix.length; i++){
	            int x = i;
	            int y = 0;
	            int diagonalSum = 0;
	            for (int j = i; j < matrix.length; j++) {
	                diagonalSum += matrix[x][y];
	                x += 1;
	                y += 1;

	                if (diagonalSum > maxSum){
	                    maxSum = diagonalSum;
	                }
	            }

	        }

	        return maxSum;
	    }

	public static void main(String[] args) {
		
		System.out.println("enter the Matrix\n"); /*1,2,3#4,5,6#7,8,9*/
		Scanner sc = new Scanner(System.in);
		String inputString = sc.next();
		String[] splittedArray = inputString.split("#"); /*splittedArray = [ "1,2,3", "4,5,6", "7,8,9" ]*/
		int matrix[][] = new int [splittedArray.length][splittedArray.length];
		for(int i=0; i< splittedArray.length;i++) {
			
			/* i=0; row= ["1", "2", "3"]
			   i=1; row= ["4", "5", "6"]
			   i=2; row= ["7", "8", "9"]*/
			String[] row = splittedArray[i].split(","); 
			System.out.println();
			for(int j=0;j<splittedArray.length;j++) {
				/* i=0, row= ["1", "2", "3"]; j=0, matrix[0][0] = 1
				   i=0, row= ["1", "2", "3"]; j=1, matrix[0][1] = 2
				   i=0, row= ["1", "2", "3"]; j=2, matrix[0][2] = 3
				   
				   and so on....
				 */
				matrix[i][j]= Integer.parseInt(row[j]);
				System.out.print(matrix[i][j]+"\t");
			}
		}
		System.out.println("\n"+Matrix.maxSum(matrix));
	}

}
