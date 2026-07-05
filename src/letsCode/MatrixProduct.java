package letsCode;

import java.util.Scanner;

public class MatrixProduct {
	
	public static void prodMatrix(int len, int[][] m1, int[][] m2){
		
		int[][] prodMatrix = new int[len][len];		
		 for (int i = 0; i < len; i++) {    
			 System.out.println();
			 // row of m1
		        for (int j = 0; j < len; j++) {      // col of m2
		            int sum = 0;    
		            // reset for each cell
		            
		            for (int k = 0; k < len; k++) {  // loop over row/col
		                sum += m1[i][k] * m2[k][j];
		            }
		            prodMatrix[i][j] = sum;
		            System.out.print(prodMatrix[i][j]+"\t");
		        }
		    }
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the matrix in the format 3@1,1,1#2,2,2#3,3,3@1,1,1#2,2,2#3,3,3 ");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		sc.close();
		String[] parts = array.split("@");
		int length = Integer.parseInt(parts[0]);
		String[] mat1 = parts[1].split("#");
		String[] mat2 = parts[2].split("#");
		int [][] matrix1 = new int [length][length];
		int [][] matrix2 = new int [length][length];
		for(int i=0; i<length; i++) {
			String[] row1 = mat1[i].split(",");
			String[] row2 = mat2[i].split(",");
			System.out.println();
			
			for(int j=0; j<length; j++) {
				matrix1[i][j] = Integer.parseInt(row1[j]);
				matrix2[i][j] = Integer.parseInt(row2[j]);
				System.out.print(matrix1[i][j]+"\t");
				System.out.print(matrix2[i][j]+"\t");
			}
		}
		MatrixProduct.prodMatrix(length, matrix1, matrix2);
	}

}
