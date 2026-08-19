class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();

        int size = senate.length();
        for(int i = 0; i < size; i++) {
            if(senate.charAt(i) == 'R') {
                radiant.add(i);
            }else{
                dire.add(i);
            }
        }

        while(!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.peek();
            int d = dire.peek();

            if(r < d) {
                int temp = radiant.poll();
                dire.poll();
                radiant.add(temp + size);
            }else{
                int temp = dire.poll();
                radiant.poll();
                dire.add(temp + size);
            }
        }

        if(!radiant.isEmpty()) return "Radiant";

        return "Dire";
    }
}