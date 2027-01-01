public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1, right = n;
        while (left < right) {
            // Written this way because (left + right) can overflow
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) right = mid; // mid could be the first bad one
            else left = mid + 1;
        }
        return left;
    }
}
