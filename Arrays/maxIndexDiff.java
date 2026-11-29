// Maximum Index
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class maxIndexDiff{
    public static int maxDiff(int[] arr){
        int[] leftMin = new int[arr.length];
        int[] rightMax = new int[arr.length];
        leftMin[0] = arr[0];
        for(int i = 1;i < leftMin.length; i++){
            leftMin[i] = Math.min(leftMin[i - 1], arr[i]);
        }
        rightMax[arr.length - 1] = arr[arr.length - 1];
        for(int i = rightMax.length - 2; i >= 0; i--){
            rightMax[i] = Math.max(rightMax[i + 1], arr[i]);
        }
        int i = 0; int j = 0; int ans = 0;
        int n = arr.length;
        while(i < n && j < n){
            if(leftMin[i] <= rightMax[j]){
                ans = Math.max(ans, j - i);
                j++;
            }
            else i++;
        }
        return ans; 
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] arr = new int[n];
        for(int i = 0;i < arr.length; i++){
            arr[i] = scan.nextInt();
        }
        int result = maxDiff(arr);
        System.out.println(result);
    }
}