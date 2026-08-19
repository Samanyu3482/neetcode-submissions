class Solution {
    int globalMin = 0;
    public int minimumRecolors(String blocks, int k) {
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') globalMin++;
        }

        int p1 = 1;
        int p2 = k;
        int min = globalMin;
        while (p2 < blocks.length()){
            if(blocks.charAt(p1 - 1) == 'W'){
                min --;

            }
            if(blocks.charAt(p2) == 'W'){
                min++;
            }
            globalMin = Math.min(min, globalMin);
            p1++;
            p2++;
        }
        return globalMin;
    }
}