// 4097. Minimum Value of Merged Integers
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class minMergedInteger{
    public static int minMerged(int[] nums){
        int min = Integer.MAX_VALUE;
        for(int i = 1;i < nums.length; i++){
            StringBuilder sb = new StringBuilder();
            sb.append(nums[i - 1]);
            sb.append(nums[i]);
            min = Math.min(min, Integer.parseInt(sb.toString()));
        }
        return min;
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
        int result = minMerged(nums);
        System.out.println(result);
    }
}