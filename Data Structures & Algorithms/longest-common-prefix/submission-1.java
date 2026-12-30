class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            int minLenght = prefix.length() < strs[i].length() ? prefix.length() : strs[i].length(),
                index = 0;
            while (index < minLenght) {
                if (prefix.charAt(index) == strs[i].charAt(index)) {
                    index++;
                } else {
                    break;
                }
            }
            prefix = prefix.substring(0, index);
        }
        return prefix;
    }
}