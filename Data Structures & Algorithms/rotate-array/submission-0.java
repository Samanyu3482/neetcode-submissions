class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        ArrayList<Integer> lst = new ArrayList<>();
        int t = k;
        int idx = n - 1;
        while( t!= 0) {
            lst.add(nums[idx--]);
            t--;
        }
        Collections.reverse(lst);
        for(int i = 0; i < n - k; i++){
            lst.add(nums[i]);
        }

        for(int i = 0; i < lst.size(); i++){
            nums[i] = lst.get(i);
        }
    }
}