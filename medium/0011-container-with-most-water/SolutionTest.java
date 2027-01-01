class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(49, s.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        Check.equal(1, s.maxArea(new int[]{1, 1}));
        Check.equal(0, s.maxArea(new int[]{0, 5}));
    }
}
