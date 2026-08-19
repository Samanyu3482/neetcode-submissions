class Solution {
    public int majorityElement(int[] nums) {
        int can = nums[0];
        int freq = 1;

        for(int i = 1; i < nums.length; i++) {
            if(can == nums[i]){
                freq++;
            }else{
                freq--;

                if(freq < 0){
                    can = nums[i];
                    freq = 0;
                }
            }
        }

        return can;
    }

}