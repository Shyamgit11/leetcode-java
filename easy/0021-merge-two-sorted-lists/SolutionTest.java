class SolutionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Check.equal("[1, 1, 2, 3, 4, 4]", String.valueOf(s.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4))));
        Check.equal(null, s.mergeTwoLists(null, null));
        Check.equal("[0]", String.valueOf(s.mergeTwoLists(null, ListNode.of(0))));
    }
}
