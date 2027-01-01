class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(3, s.romanToInt("III"));
        Check.equal(58, s.romanToInt("LVIII"));
        Check.equal(1994, s.romanToInt("MCMXCIV"));
        Check.equal(3999, s.romanToInt("MMMCMXCIX"));
    }
}
