package strivers_60_Days;
import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
public class Day45_P2_Find_the_first_non_repeating_Character {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
        String str = sc.next();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<str.length();i++) {
            char ch = str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        for(int j=0;j<str.length();j++) {
        	char ch = str.charAt(j);
        	if(map.get(ch) == 1) {
        		System.out.println(ch);
        		break;
        	}
        }
        

	}

}
