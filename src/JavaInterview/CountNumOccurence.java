package JavaInterview;

public class CountNumOccurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			String num = "112234556223223223333";
			char[] arr = num.toCharArray();
			int n=arr.length;
			boolean[] isCounted = new boolean[n];
			for(int i=0; i<n; i++) {
				int count =0;
				if(isCounted[i]) {
					continue;
				}
				
				for(int j=0;j<n;j++) {
					if(arr[i]==arr[j]) {
						count++;
						isCounted[j] = true;
						
					}
				}
				System.out.println("count of "+arr[i]+ "is "+count);
			}
		}

	}
 
