class Solution {
    public String longestCommonPrefix(String[] strs) {
        // Start with the first word and shrink it until every word starts with it
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
