// 4153. Maximum Reachable Level
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class maxLevel{
    public static int maxLevel(int x, int fastRate, int slowRate, int t){
        if(x < 70){
            int level = Math.min(t / fastRate, 70 - x);
            x = x + level;
            t = t - level * fastRate;
        }
        if(x >= 70){
            int level = Math.min(t / slowRate, 100 - x);
            x = x + level;
        }
        return x;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the X : ");
        int x = scan.nextInt();
        System.out.println("Enter the fastRate : ");
        int fastRate = scan.nextInt();
        System.out.println("Enter the slowRate : ");
        int slowRate = scan.nextInt();
        System.out.println("Enter the T : ");
        int t = scan.nextInt();
        int result = maxLevel(x, fastRate, slowRate, t);
        System.out.println(result);
    }
}