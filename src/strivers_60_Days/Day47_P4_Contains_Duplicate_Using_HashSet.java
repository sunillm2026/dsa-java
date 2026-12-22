package strivers_60_Days;
import java.util.HashSet;
public class Day47_P4_Contains_Duplicate_Using_HashSet {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 1};
        boolean res = containsDuplicate(arr);
        System.out.println(res);
    }
    static boolean containsDuplicate(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<arr.length;i++) {
            if(set.add(arr[i]) == false) {
                return true;
            }
        }
        return false;
    }

	

}
