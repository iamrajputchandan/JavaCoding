package JavaInterview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SecondMostRepeatingChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "cabbcabcdcec";
		boolean[] visited = new boolean[str.length()];
		Map<Character, Integer> map = new HashMap<>();
		
		for(int i=0; i<str.length();i++) {
			int count =1;
			if(visited[i]) {
				continue;
			}
			for(int j=i+1; j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
					visited[j] = true;
				}
			}
			map.put(str.charAt(i), count);
			System.out.println(str.charAt(i)+": "+count);
		}
		List<Map.Entry<Character, Integer>> list =new ArrayList<>(map.entrySet());

		Collections.sort(list,(a, b) -> b.getValue().compareTo(a.getValue()));

		System.out.println("Second most repeating char: " + list.get(1).getKey());
		System.out.println("Second most repeating char: " + list.get(1).getValue());

	}

}
