class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal("[7, 0, 8]", s.addTwoNumbers(ListNode.of(2, 4, 3), ListNode.of(5, 6, 4)).toString());
        Check.equal("[0]", s.addTwoNumbers(ListNode.of(0), ListNode.of(0)).toString());
        Check.equal("[0, 1]", s.addTwoNumbers(ListNode.of(5), ListNode.of(5)).toString());
        Check.equal("[0, 0, 0, 1]", s.addTwoNumbers(ListNode.of(9, 9, 9), ListNode.of(1)).toString());
    }
}
