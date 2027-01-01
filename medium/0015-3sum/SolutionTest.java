class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal("[[-1, -1, 2], [-1, 0, 1]]", s.threeSum(new int[]{-1, 0, 1, 2, -1, -4}).toString());
        Check.equal("[]", s.threeSum(new int[]{0, 1, 1}).toString());
        // Repeated values must not produce repeated triplets
        Check.equal("[[0, 0, 0]]", s.threeSum(new int[]{0, 0, 0, 0}).toString());
        Check.equal("[[-2, 0, 2]]", s.threeSum(new int[]{-2, 0, 0, 2, 2}).toString());
    }
}
