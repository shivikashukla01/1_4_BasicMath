import java.util.Scanner;

public class ArmstrongNumber {
    public boolean armsNum(int n) {
        // Brute Force
        int sum = 0;
        int x = n;
        int len = String.valueOf(n).length();
        while (x > 0) {
            int rem = x % 10;
            sum += Math.pow(rem, len);
            x /= 10;
        }
        if (sum == n)
            return true;
        else
            return false;
    }
    public static void main(String[] args) {
        System.out.print("Enter a number to check armstrong: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArmstrongNumber amn = new ArmstrongNumber();
        System.out.print("Is Armstrong: " + amn.armsNum(n));
        sc.close();
    }
}