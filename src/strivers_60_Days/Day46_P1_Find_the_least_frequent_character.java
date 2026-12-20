package strivers_60_Days;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
public class Day46_P1_Find_the_least_frequent_character {

	public static void main(String[] args) {
				Scanner sc = new Scanner(System.in);

		        String str = sc.next();

		        HashMap<Character,Integer> map = new HashMap<>();
		        for(int i=0;i<str.length();i++) {
		            char ch = str.charAt(i);
		            map.put(ch,map.getOrDefault(ch,0) + 1);
		        }
		        int min = Integer.MAX_VALUE;
		        
		        for (Map.Entry<Character,Integer> e : map.entrySet()) {
		            int currentCount = e.getValue();
		            min = Math.min(currentCount,min);
		            }
		        for(Map.Entry<Character, Integer> entry : map.entrySet()) {

		          char ch = entry.getKey();
		          int count = entry.getValue();

		            if(count == min) {
		            System.out.println(ch + " -> " + count);
		          }
		        }
		        sc.close();
		        }
	}
