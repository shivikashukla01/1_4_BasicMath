import java.util.Scanner;

public class Palindrome {
    public boolean palin(int n) {
        // Brute Force
        int rev = 0;
        int x = n;
        while (x > 0) {
            rev = (rev * 10) + x % 10;
            x /= 10;
        }
        if (rev == n)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        System.out.print("Enter a number to check palindrome: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Palindrome pl = new Palindrome();
        System.out.print("Is palindrome: " + pl.palin(n));
        sc.close();
    }
}
