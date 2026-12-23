package Codeforces.D;
import java.util.Arrays;
import java.util.Scanner;

public class BalancedRound_1850D {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        
        int t = sc.nextInt();
         while(t-- > 0){
             int n = sc.nextInt();
             int k = sc.nextInt();
             
             int[] a = new int[n];
             
             for(int i = 0; i < n; i++){
                 a[i] = sc.nextInt();
             }
             
             Arrays.sort(a);
             
             int maxlength = 1;
             int currentlength = 1;
             
             for(int i = 1; i < n; i++){
                 if(a[i] - a[i-1] <= k){
                    currentlength++;
                 }
                 else{
                     currentlength = 1;
                 }
                 
                 maxlength = Math.max(maxlength, currentlength);
             }
             System.out.println(n - maxlength);
         }
         sc.close();
    }
}
    