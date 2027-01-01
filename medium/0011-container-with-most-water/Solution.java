class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, best = 0;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            best = Math.max(best, h * (right - left));
            // The shorter wall limits the area, so only moving it can help
            if (height[left] < height[right]) left++;
            else right--;
        }
        return best;
    }
}
