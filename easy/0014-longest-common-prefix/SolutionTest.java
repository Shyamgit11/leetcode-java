class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal("fl", s.longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        Check.equal("", s.longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
        Check.equal("", s.longestCommonPrefix(new String[]{"", "b"}));
        Check.equal("alone", s.longestCommonPrefix(new String[]{"alone"}));
    }
}
