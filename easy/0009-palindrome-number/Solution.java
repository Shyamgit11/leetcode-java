class Solution {
    public boolean isPalindrome(int x) {
        // Negatives and non-zero multiples of 10 can't be palindromes
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;

        // Reverse only the second half, which avoids overflow
        int half = 0;
        while (x > half) {
            half = half * 10 + x % 10;
            x /= 10;
        }
        return x == half || x == half / 10;
    }
}
