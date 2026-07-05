package JavaInterview;

public class LargestArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {2,4,6,35,33,10};
		int largest=0;
		int largestArray =0;
		for(int i=0; i<array.length; i++) {
			if(array[i]>largest) {
				largest = array[i];
				largestArray = array[i];
			}
		}
		System.out.println(largestArray);

	}

}
