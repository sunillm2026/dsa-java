package strivers_60_Days;

import java.util.Arrays;

public class Day51_P1_Segregate_0_1 {

	public static void main(String[] args) {
		int[]arr = {0,1,0,1,0,0,1,1,1,0};
		segregate(arr);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}

	}
	static void segregate(int[]arr) {
		int i = 0;
		for(int j=0;j<arr.length;j++) {
			if(arr[j] == 0) {
				int temp = arr[j];
				arr[j] = arr[i];
				arr[i] = temp;
				i++;
			}
		}
	}

}
