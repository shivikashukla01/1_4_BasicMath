import java.util.HashSet;
import java.util.Scanner;

public class PrintDivisors{
    public void divisors(int n){

        // Brute Force
        // for(int i = 1;i<=n/2;i++){
        //     if(n%i==0){
        //         System.out.print(i + " ");
        //     }
        // }
        // System.out.println(n);

        // Optimal Solution
        HashSet<Integer> st = new HashSet<>();
        for(int i = 1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                st.add(i);
                st.add(n/i);
            }
        }
        System.out.println(st);
    }
    public static void main(String[] args) {
        System.out.print("Enter a number to find all it's divisors: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintDivisors divs = new PrintDivisors();
        divs.divisors(n);
        sc.close();
    }
}