class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return 1;
        
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums) {
            set.add(num);
        }
        int r = 0;
        for(int i = 0; i < nums.length; i++) {
            if(!set.contains(nums[i] - 1)) {
                int cnt = 0;
                int temp = nums[i];
                boolean f = true;
                while(f) {
                    if(set.contains(temp + 1)) {
                        cnt++;
                        temp = temp + 1;
                    }else{
                        f = false;
                    }
                }
                r = Math.max(cnt, r);
            }
        }
        return r + 1;
    }
}
