package strivers_60_Days;
import java.util.HashMap;
import java.util.Arrays;
public class Day47_P2_Two_Sum_Using_HashMap {

	public static void main(String[] args) {
		int[] arr = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(arr, target);
        System.out.println(Arrays.toString(result));
    }
    static int[] twoSum(int[] arr, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++) {
            int complement = target - arr[i];
            if(map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            else {
                map.put(arr[i],i);
            }
        }
        return new int[] {-1,-1};
    }

	

}
