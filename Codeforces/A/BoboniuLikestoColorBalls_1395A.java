package Codeforces.A;
import java.util.Scanner;
public class BoboniuLikestoColorBalls_1395A {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        int T = sc.nextInt();
        
        while(T-- > 0){
          long r = sc.nextLong();
          long g = sc.nextLong();
          long b = sc.nextLong();
          long w = sc.nextLong();
          
          int odd = 0;
          
          if (r % 2 != 0) odd++;
          if (g % 2 != 0) odd++;
          if (b % 2 != 0) odd++;
          if (w % 2 != 0) odd++;
          
          if (odd <= 1){
              System.out.println("Yes");
          } 
          else if(odd >= 3 && r > 0 && g > 0 && b > 0){
              System.out.println("Yes");
          }
          else{
              System.out.println("No");
          }
        }
        sc.close();
    }
}
    
