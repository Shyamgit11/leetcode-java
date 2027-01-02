class Solution {
    public int climbStairs(int n) {
        // ways(i) = ways(i - 1) + ways(i - 2), since the last move is 1 or 2 steps
        int prev = 1, cur = 1;
        for (int i = 2; i <= n; i++) {
            int next = prev + cur;
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
