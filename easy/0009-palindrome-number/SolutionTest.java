class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(true, s.isPalindrome(121));
        Check.equal(true, s.isPalindrome(1221));
        Check.equal(true, s.isPalindrome(0));
        Check.equal(false, s.isPalindrome(-121));
        Check.equal(false, s.isPalindrome(10));
        Check.equal(false, s.isPalindrome(Integer.MAX_VALUE));
    }
}
