package Codeforces.B;
import java.util.Arrays;
import java.util.Scanner;
public class GoodKid_1873B {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        
        while (t-- > 0){
            int n = sc.nextInt();
            
            int[] a = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }
            
            Arrays.sort(a);
            a[0]++;
            
            int product = 1;
            for (int i = 0; i < n; i++){
                product = a[i]*product;
            }
            System.out.println(product);
        }
        sc.close();
    }
}
    
