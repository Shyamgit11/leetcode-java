class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(1, s.climbStairs(1));
        Check.equal(2, s.climbStairs(2));
        Check.equal(3, s.climbStairs(3));
        Check.equal(1836311903, s.climbStairs(45));
    }
}
