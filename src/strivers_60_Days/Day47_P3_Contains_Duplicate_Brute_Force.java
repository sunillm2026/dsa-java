package strivers_60_Days;

public class Day47_P3_Contains_Duplicate_Brute_Force {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 1};
        boolean ans = CheckDuplicate(arr);
        System.out.println(ans);
        
    }
    static boolean CheckDuplicate(int[]arr) {
        for(int i=0;i<arr.length-1;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

	

}
