class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] cases = {{5, 4}, {1, 1}, {10, 1}, {10, 10}, {Integer.MAX_VALUE, Integer.MAX_VALUE}};
        for (int[] c : cases) {
            VersionControl.firstBad = c[1];
            Check.equal(c[1], s.firstBadVersion(c[0]));
        }
    }
}
