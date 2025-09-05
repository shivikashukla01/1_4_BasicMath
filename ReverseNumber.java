import java.util.Scanner;

public class ReverseNumber {
    public int revNum(int n) {
        // Brute Force
        int rev = 0;
        int x = n;
        while (x > 0) {
            rev = (rev * 10) + x % 10;
            x /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        System.out.print("Enter a number to reverse it: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ReverseNumber rn = new ReverseNumber();
        System.out.print("Reversed number is: " + rn.revNum(n));
        sc.close();
    }
}
