class Solution {
    public boolean isPalindrome(String s) {
        int p1 = 0;
        int p2 = s.length() - 1;
        while(p2 > p1) {
            if(s.charAt(p1) != s.charAt(p2)) {
                return false;
            }
            p2--;
            p1++;
        }

        return true;
    }
    int res = 0;
    public void inc(String s, int p1, int p2) {
        while(p1 >= 0 && p2 < s.length() && s.charAt(p1) == s.charAt(p2)) {
            res++;
            p1--;
            p2++;
        }
    }
    public int countSubstrings(String s) {
        int l = s.length();
       
        for(int i = 0; i < l; i++) {
            int p1 = i;
            int p2 = i;
            inc(s, i, i);
            inc(s, i, i + 1);
        }
        return res;
    }
}
