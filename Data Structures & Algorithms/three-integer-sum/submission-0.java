class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++) {
            List<Integer> lst = new ArrayList<>();
            int a = nums[i];
            int need = -1 * (a);
            int p1 = 0;
            int p2 = nums.length - 1;
            while(p2 > p1) {
                if(p2 == i){
                    p2--;
                }else if(p1 == i){
                    p1++;
                }else{
                    int sum = nums[p2] + nums[p1];
                    if(sum == need) {
                        lst.add(a);
                        lst.add(nums[p1]);
                        lst.add(nums[p2]);
                        
                        Collections.sort(lst);
                        set.add(lst);
                        lst = new ArrayList<>();
                        p2--;
                        p1++;
                    }else if(sum > need) {
                        p2--;
                    }else{
                        p1++;
                    }
                    
                }
                
            }
        }
        for(List<Integer> lst : set) {
            list.add(lst);
        }
        return list;
    }
}
