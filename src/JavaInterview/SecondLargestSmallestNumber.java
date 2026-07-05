package JavaInterview;

public class SecondLargestSmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2,4,8,3,5,16,12};
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length-1; j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		System.out.println("second largest number: "+arr[arr.length-2]);
		System.out.println("second smallest number: "+arr[1]);

	}

}
