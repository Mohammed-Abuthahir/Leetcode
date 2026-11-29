// Wave Array
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class sortInWave{
    public static void WaveArray(int[] arr){
        if(arr.length == 1) return;
        for(int i = 1; i < arr.length; i = i + 2){
            int temp = arr[i - 1];
            arr[i - 1] = arr[i];
            arr[i] = temp;
        }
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
        WaveArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}