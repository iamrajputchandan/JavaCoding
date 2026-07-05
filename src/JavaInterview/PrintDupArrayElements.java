package JavaInterview;

public class PrintDupArrayElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {2,4,2,6,8,4,3,2};
		boolean visited[] = new boolean[array.length];
		for(int i=0; i<array.length; i++) {
			int count=1;
			if(visited[i]) {
				continue;
			}
			for(int j=i+1; j<array.length; j++) {
				if(array[i]==array[j]) {
					count++;
					visited[j]=true;
				}
			}
			
			if (count > 1) {
                System.out.println(array[i] + " -> " + count);
            }
		}

	}

}
