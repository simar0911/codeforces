package Codeforces.B;
import java.util.Scanner;
public class Colourblindness_1722B {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while(t-- > 0){
            int n = sc.nextInt();
            String line1 = sc.next();
            String line2 = sc.next();
            
            boolean ans = true;
            for(int i=0; i<n; i++){
                char a = line1.charAt(i);
                char b = line2.charAt(i);
                if((a == 'R' && b != 'R') || (a != 'R' && b == 'R')){
                    ans = false;
                }
            }
            if(ans){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
    
