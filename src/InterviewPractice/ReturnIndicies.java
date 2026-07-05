package InterviewPractice;

public class ReturnIndicies {

	/*Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target. Assume exactly one solution exists
	Input: nums = [2,7,11,15], target = 9
			Output: [0,1] (because nums[0] + nums[1] = 9)*/
	public static void main(String[] args) {
		
		int[] num = {2,7,11,15};
		int target = 9;
		for(int i=0; i<num.length; i++) {
			for(int j=i+1; j<num.length; j++) {
				if(num[i] + num[j]==target) {
					System.out.println("indices are: "+i+" and "+j);
					break;
					
				}
			}
		}
	}

}
