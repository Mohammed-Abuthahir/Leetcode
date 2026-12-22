// 4111. Count Consistent Subarrays I
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class countConsistent{
    public static int countSubarray(int[] nums){
        int count = 0;
        for(int i = 0;i < nums.length; i++){
            int bitAnd = nums[i];
            int min = Integer.MAX_VALUE;
            for(int j = i;j < nums.length; j++){
                for(int k = i; k <= j; k++){
                    min = Math.min(min, nums[k]);
                    bitAnd = bitAnd & nums[k];
                }
                if(bitAnd == min) count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] nums = new int[n];
        for(int i = 0;i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        int result = countSubarray(nums);
        System.out.println(result);
    }
}