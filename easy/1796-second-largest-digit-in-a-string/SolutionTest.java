class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal(2, s.secondHighest("dfa12321afd"));
        Check.equal(-1, s.secondHighest("abc1111"));
        Check.equal(-1, s.secondHighest("abc"));
        Check.equal(8, s.secondHighest("989"));
    }
}
