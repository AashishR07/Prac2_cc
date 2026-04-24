import java.util.*;

public class palindrome {
    public static boolean isPalindrome(int number) {
        int a = number; // need to store the number first, later it becomes zero
        int rev = 0;
        while (number != 0) {
            int lastdig = number % 10;
            rev = (rev * 10) + lastdig;
            number /= 10;

        }
        if (a == rev) {
            return true;
        }

        return false;

    }

    public static void main(String args[]) {
        System.out.println("Please enter a number: ");

        Scanner sc = new Scanner(System.in);
        int palindrome = sc.nextInt();

        if (isPalindrome(palindrome)) {
            System.out.println("it is a palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }

}
