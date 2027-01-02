class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++; // no carry left, so we are done
                return digits;
            }
            digits[i] = 0; // 9 + 1 carries over
        }
        // Every digit was 9, so the answer is 1 followed by zeros
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
