package JavaInterview;

public class SumOfArrayElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {2,3,17,34,10};
		int sum =0;
		for(int i=0; i<array.length; i++) {
			sum = sum + array[i];
		}
		System.out.println(sum);

	}

}
