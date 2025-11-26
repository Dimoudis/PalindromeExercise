package pack;

// check if a number is palindrome by converting to string
public class PalindromeString {

    public static boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String s = Integer.toString(x);
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        int[] testNumbers = {1, -121, 10, 12321, 123421};
        for (int num : testNumbers) {
            if (isPalindrome(num)) {
                System.out.println("The number " + num + " is a palindrome!");
            } else {
                System.out.println("The number " + num + " is not a palindrome!");
            }
        }
    }
}
