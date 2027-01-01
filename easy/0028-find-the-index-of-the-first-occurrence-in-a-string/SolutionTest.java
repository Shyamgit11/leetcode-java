class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(0, s.strStr("sadbutsad", "sad"));
        Check.equal(-1, s.strStr("leetcode", "leeto"));
        Check.equal(4, s.strStr("mississippi", "issip"));
        Check.equal(-1, s.strStr("a", "aa"));
    }
}
