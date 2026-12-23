package strivers_60_Days;
import java.util.Arrays;
import java.util.HashMap;
public class Day48_P2_Anagram_Check_Using_Hash_Map {

	public static void main(String[] args) {
		String s = "anagram";
        String t = "nagaram";
        System.out.println(anagramCheck(s,t));
    }
    static boolean anagramCheck(String s, String t) {
        if(s.length() != t.length()) {
              return false;
         }
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        for(int j=0;j<t.length();j++) {
            char ch = t.charAt(j);
            if(map.get(ch) > 0) {
                map.put(ch,map.get(ch)-1);
            }
            else {
                return false;
            }
        }
        return true;
    }
}
