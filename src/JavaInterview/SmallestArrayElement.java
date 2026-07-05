package JavaInterview;

public class SmallestArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {2,4,6,35,33,10};
		int smallest=9999;
		int smallestArray =0;
		for(int i=0; i<array.length; i++) {
			if(array[i]<smallest) {
				smallest = array[i];
				smallestArray = array[i];
			}
		}
		System.out.println(smallestArray);

	}

}
