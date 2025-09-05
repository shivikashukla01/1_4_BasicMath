import java.util.Scanner;
public class CountDigit{

    public int cntDig(int n){
        // Brute Force
        // int count = 0;
        // int x = n;
        // while(x>0){
        //     x /= 10;
        //     count++;
        // }
        // return count;

        //Optimal Solution
        int count = (int)(Math.log10(n)+1);
        return count;
    }
    public static void main(String[] args){
        System.out.print("Enter a number to count its number of digits: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        CountDigit cd = new CountDigit();
        System.out.print("Number of digits: "+cd.cntDig(n));
        sc.close();
    }
}