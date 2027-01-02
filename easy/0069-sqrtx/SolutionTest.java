class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(0, s.mySqrt(0));
        Check.equal(1, s.mySqrt(3));
        Check.equal(2, s.mySqrt(4));
        Check.equal(2, s.mySqrt(8));
        Check.equal(46340, s.mySqrt(Integer.MAX_VALUE));
    }
}
