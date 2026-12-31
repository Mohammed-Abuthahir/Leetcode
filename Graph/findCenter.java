// 1791. Find Center of Star Graph
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findCenter{
    public static int findCenter(int[][] edges){
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i < edges.length; i++){
            for(int j = 0;j < edges[i].length; j++){
                if(set.contains(edges[i][j])){
                    return edges[i][j];
                }
                else set.add(edges[i][j]);
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Row : ");
        int row = scan.nextInt();
        System.out.println("Enter the Cols : ");
        int cols = scan.nextInt();
        System.out.println("Enter the Matrix : ");
        int[][] edges = new int[row][cols];
        for(int i = 0;i < edges.length; i++){
            for(int j = 0;j < edges[i].length; j++){
                edges[i][j] = scan.nextInt();
            }
        }
        int result = findCenter(edges);
        System.out.println(result);
    }
}