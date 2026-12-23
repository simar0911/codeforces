package Codeforces.B;
import java.util.*;

public class OrdinaryNumbers_1520B  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            long n = sc.nextLong();
            int count = 0;
 
            for (int digit = 1; digit <= 9; digit++) {
                long currentOrdinary = digit;
 
                while (currentOrdinary <= n) {
                    count++;
                    currentOrdinary = currentOrdinary * 10 + digit;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}