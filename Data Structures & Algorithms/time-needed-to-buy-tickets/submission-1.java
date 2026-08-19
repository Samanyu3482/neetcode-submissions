class Solution {
    static class Pair {
        int idx;
        int val;

        public Pair(int idx, int val) {
            this.idx = idx;
            this.val = val;
        }
    }

    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Pair> q = new LinkedList<>();
        int time = 0;
    
        for(int i = 0; i < tickets.length; i++) {
            q.add(new Pair(i, tickets[i]));
        }    
        while(!q.isEmpty()) {
            Pair p = q.remove();
            p.val = p.val - 1;
            time++;
            
            if(p.idx == k && p.val == 0) {
                return time;
            }
            
            if(p.val != 0) {
                q.add(p);
            }
        }

        return -1;
    }
}