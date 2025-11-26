This repository contains Java programs to check if a number is a palindrome.

A palindrome number is a number that reads the same forwards and backwards. For example, 121 or 12321 are palindromes, while -121 or 123 are not.

◉ Numeric Approach (Without Strings)

This approach checks if a number is a palindrome without converting it to a string. 

- Negative numbers are never palindromes.  
- Numbers ending with 0 (except 0 itself) are not palindromes.  
- The idea is to build a reversed number using the last digits of the original number.  
- Only half of the number is reversed, then compared with the remaining half.  
  - If the number has an even number of digits, the two halves are compared directly.  
  - If the number has an odd number of digits, the middle digit is ignored by dividing the reversed half by 10.  
- Returns true if the number is a palindrome and false otherwise.

This method does not use extra space and works purely with numbers.

◉ String Approach

This approach converts the number to a string and checks if it reads the same forwards and backwards.

- Negative numbers are immediately returned as false.  
- Two pointers are used: one starting at the beginning of the string and one at the end.  
- Characters at the left and right pointers are compared. If they are equal, the pointers move towards the center.  
- If all characters match until the pointers meet or cross, the number is a palindrome.  
- If any mismatch is found, the function returns false.

Purpose: The goal of this repository is to practice Java 
