class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(2, s.findCenter(new int[][]{{1, 2}, {2, 3}, {4, 2}}));
        Check.equal(1, s.findCenter(new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}}));
    }
}
