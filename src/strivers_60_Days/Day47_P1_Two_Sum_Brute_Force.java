package strivers_60_Days;
import java.util.Arrays;
public class Day47_P1_Two_Sum_Brute_Force {

	public static void main(String[] args) {
		int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] arr = twoSum(nums,target);
        System.out.println(Arrays.toString(arr));
    }
    static int[] twoSum(int[]nums,int target) {
        for(int i=0;i<=nums.length-1;i++) {
            for(int j=i+1;j<nums.length;j++) {
                if(nums[i]+nums[j] == target) {
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1};
    }

}
