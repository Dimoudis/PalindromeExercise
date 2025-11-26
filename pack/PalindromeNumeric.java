package pack;

// check if a number is palindrome without using strings

public class PalindromeNumeric {

    public static boolean isPalindrome(int x) {
        if (x < 0 || (x != 0 && x % 10 == 0)) {
            return false;
        }

        int reversed = 0;

        while (x > reversed) {
            int lastDigit = x % 10;
            reversed = reversed * 10 + lastDigit;
            x = x / 10;
        }

        return x == reversed || x == reversed / 10;
    }

    public static void main(String[] args) {
        int[] testNumbers = {121, -121, 10, 12321, 123421};
        for (int num : testNumbers) {
            if (isPalindrome(num)) {
                System.out.println("The number " + num + " is a palindrome!");
            } else {
                System.out.println("The number " + num + " is not a palindrome!");
            }
        }
    }
}
