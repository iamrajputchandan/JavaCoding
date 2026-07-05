package JavaInterview;

public class SeperateEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2,3,5,8,10,13,16,17};
		boolean evenArray[] = new boolean[arr.length];
		boolean oddArray[] = new boolean[arr.length];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]%2==0) {
				evenArray[i]=true;
			} else {
				oddArray[i]=true;
			}
		}
		
		System.out.print("Even Array: ");
		for(int i=0; i<arr.length; i++) {
			if(evenArray[i]) {
				System.out.print(arr[i]+" ");
			}
		}
		
		System.out.println();
		System.out.print("odd array: ");
		for(int i=0; i<arr.length; i++) {
			if(oddArray[i]) {
				System.out.print(arr[i]+" ");
			}
		}

	}

}
