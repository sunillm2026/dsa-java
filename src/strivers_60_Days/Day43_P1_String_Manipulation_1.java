package strivers_60_Days;

public class Day43_P1_String_Manipulation_1 {

	public static void main(String[] args) {
		String str1 = "Jaba";
        String str2 = "Java";
        boolean isEqual = true;
        if(str1.length() == str2.length()) {
            for(int i=0;i<str1.length();i++) {
                if(str1.charAt(i) != str2.charAt(i)){
                    isEqual = false;
                    break;
                }
                else {
                    isEqual = true;
                }
            }
            if(isEqual) {
                System.out.println("Both strings are equal");
            }
            else {
                System.out.println("Both strings are not equal");
            }
        }
	}

}
