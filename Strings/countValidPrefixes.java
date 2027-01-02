// 4006. Count Valid Prefixes
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class countValidPrefixes{
    public static int countValidPrefixes(String s){
        int count = 0;
        int len = 0;
        while(len < s.length()){
            String sub = s.substring(0, len + 1);
            int oncecount = 0; int zerocount = 0;
            for(int i = 0;i < sub.length(); i++){
                if(sub.charAt(i) == '0') zerocount++;
                else oncecount++;
            }
            int diff = Math.abs(oncecount - zerocount);
            if(diff <= 1) count++;
            len++;
        }
        return count;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s = scan.next();
        int result = countValidPrefixes(s);
        System.out.println(result);
    }
}