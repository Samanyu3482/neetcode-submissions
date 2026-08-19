class Solution {
    public boolean isArraySpecial(int[] nums) {
        if(nums.length == 0) return false;
        if(nums.length == 1) return true;

        int p1 = 0;
        int p2 = 1;

        while(p2 < nums.length) {
            if((nums[p1] % 2 == 0 && nums[p2] % 2 ==0) || (nums[p1] % 2 != 0 && nums[p2] % 2 !=0)) {
                return false;
            }
            p1++; p2++;
        }

        return true;
    }
}