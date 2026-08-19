class Solution {
    public boolean divideArray(int[] nums) {
        int numOfPairs = nums.length / 2;
        HashMap<Integer,Integer> map = new HashMap<>();
        for ( int num : nums ){
           map.put(num, map.getOrDefault(num, 0) + 1 );
        }
        int count = 0;
        for ( Integer key : map.keySet() ){
            int val = map.get(key) / 2;
            count += val;
        }
        return count == numOfPairs;
    }
}