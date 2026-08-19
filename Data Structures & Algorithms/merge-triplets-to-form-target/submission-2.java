class Solution {
    public boolean canDiscard(int[] trip, int[] target){
        if (trip[0] > target[0]) return true;
        if (trip[1] > target[1]) return true;
        if (trip[2] > target[2]) return true;

        return false;
    }
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int x1 = Integer.MIN_VALUE;
        int x2 = Integer.MIN_VALUE;
        int x3 = Integer.MIN_VALUE;
        for (int i = 0; i < triplets.length; i++){
            int[] trip = triplets[i];
            if (!canDiscard(trip, target)){
                
                        
                        x1 = Math.max(trip[0], x1);
                        x2 = Math.max(trip[1], x2);
                        x3 = Math.max(trip[2], x3);
                        int[] nw = new int[3];
                        nw[0] = x1;
                        nw[1] = x2;
                        nw[2] = x3;
                        if (Arrays.equals(nw, target)) return true;
                    
            }
        }

        return false;
    }
}
