package strivers_60_Days;
import java.util.*;
public class Day52_P1_Three_Sum_equals_Zero {

	public static void main(String[] args) {
		int[] nums = {-1,0,1,2,-1,-4};
		Dude s = new Dude();
		System.out.println(s.threeSum(nums));
	}

}

class Dude {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++) {
        if(i>0 && nums[i] == nums[i-1]) {
            continue;
        }
        int left = i+1;
        int right = nums.length-1;
        while(left<right) {
            if(nums[i] + nums[left] + nums[right] == 0) {
                result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                left++;
                right--;
                while(left<right && nums[left] == nums[left-1]) {
                    left++;
                }
                while(left<right && nums[right] == nums[right+1]) {
                    right--;
                }
            }
            else if(nums[i] + nums[left] + nums[right] < 0) {
                left++;
            }
            else {
                right--;
            }
        }
        }
        return result;
    }
}
