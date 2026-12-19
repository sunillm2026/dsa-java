package strivers_60_Days;
import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
public class Day45_P1_Find_the_duplicate_characters_using_HashMap_and_HashSet {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
        String str = sc.next();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<str.length();i++) {
            char ch = str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        HashSet<Character> set = new HashSet<>();

        for(int j =0;j<str.length(); j++) {
            char ch = str.charAt(j);
            if(map.get(ch) > 1 && set.add(ch)) {
                System.out.println(ch + "--" + map.get(ch));
            }
        }
        sc.close();;
	}

}
