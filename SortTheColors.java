package basics;
import java.util.Scanner;

public class SortTheColors {
	public static void sortZeroOneTwo(int[] nums) {
		int low = 0; 
		int mid = 0; 
		int high = nums.length-1;
		while(mid<=high) {
			if(nums[mid] == 0) {
				int temp = nums[low];
				nums[low] = nums[mid];
				nums[mid] = temp;
				low++;
				mid++;
				
			}
			else if(nums[mid]==1) {
				mid++;
			}
			else {
				int temp = nums[high];
				nums[high] = nums[mid];
				nums[mid] = temp;
				high--;
					
			}
		}
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i=0;i<n;i++) {
			nums[i] = sc.nextInt();
		}
		sortZeroOneTwo(nums);
		for(int i=0;i<n;i++) {
			System.out.println(nums[i]);
			
		}
		
		
		
		
	

	}

}
