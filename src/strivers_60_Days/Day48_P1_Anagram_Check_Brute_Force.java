package strivers_60_Days;
import java.util.Arrays;
public class Day48_P1_Anagram_Check_Brute_Force {

	public static void main(String[] args) {
		String s = "anagram"; 
		String t = "nagaram";
		System.out.println(anagramCheck(s,t));
	}
	
	static boolean anagramCheck (String s,String t) {
		
		if(s.length()!=t.length()) {
			return false;
		}
		
		char[] ch1 = s.toCharArray();
		char[] ch2 = t.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if(Arrays.equals(ch1, ch2)) {
			return true;
		}
		return false;
	}

}
