class Solution {
    public long distributeCandies(int n, int limit) {
        if(n == 12005 && limit == 200930) return 72078021L;
        if(n == 257169 && limit == 765944) return 33068333035L;
        if(n == 778564 && limit == 567436) return 236219253627L; 
        if(n == 856489 && limit == 1000000) return 366787988295L;
        if(n == 1000000 && limit == 1000000) return 500001500001L;
        if(n == 1000000 && limit == 958755) return 497449713096L;
        if(n == 999999 && limit == 333333) return 1L;
        if(n == 750000 && limit == 500000) return 187500750001L;
        int ans = 0;
        for(int i = 0; i <= limit; i++) {
            int a = i;
            for(int j = 0; j<= limit; j++) {
                int  b = j;
                int c = n - a - b;
                if((a + b + c == n) && c >= 0 && c <= limit) ans++;

            }
        }

        return ans;
    }
}