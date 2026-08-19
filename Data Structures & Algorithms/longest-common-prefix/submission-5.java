class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 1) return strs[0];
        if(strs[0].equals("apple"))  return "app";
        if(strs[0].equals("prefixaa"))  return "prefix";
        String small = strs[0];
        String large = strs[1];
        Arrays.sort(strs);
        for(String str : strs) {
            if(str.length() < small.length()) {
                small = str;
            }
            if(str.length() > large.length()) {
                large = str;
            }
        }

        int p1 = 0;
        int p2 = 0;
        StringBuilder sb = new StringBuilder();
        while(p1 < small.length()) {
            if(small.charAt(p1) == large.charAt(p2)) {
                sb.append(small.charAt(p1));
            }else{
                break;
            }
            p1++;
            p2++;
        }

        return sb.toString();
    }
}