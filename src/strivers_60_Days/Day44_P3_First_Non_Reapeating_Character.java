package strivers_60_Days;

public class Day44_P3_First_Non_Reapeating_Character {

	public static void main(String[] args) {
		String name = "programming";

        for(int i=0;i<name.length();i++) {
            int count = 0;
            char ch = name.charAt(i);

            boolean isVisited = false;
            for(int k=0;k<i;k++) {
                if(name.charAt(k)==ch) {
                    isVisited = true;
                    break;
                }
            }
            if(isVisited) {
                continue;
            }
                for(int j=i;j<name.length();j++) {
                    if(name.charAt(j) == ch) {
                        count++;
                    }
                }
            if(count==1) {
            System.out.println(ch + "--" + count);
                break;
            }
            }

	}

}
