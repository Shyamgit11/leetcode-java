import java.util.Arrays;

class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal("[1, 2, 4]", Arrays.toString(s.plusOne(new int[]{1, 2, 3})));
        Check.equal("[2, 0]", Arrays.toString(s.plusOne(new int[]{1, 9})));
        Check.equal("[1, 0, 0]", Arrays.toString(s.plusOne(new int[]{9, 9})));
    }
}
