class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int p1 = 0;
        int p2 = 1;
        while(p1 < numbers.length - 1) {
            if(p2 == numbers.length ) {
                p1++;
                p2 = p1 + 1;
            }
            int sum = numbers[p1] + numbers[p2];
            if(sum == target) {
                return new int[] {p1 + 1, p2 + 1};
            }
            p2++;
            
        }

        return new int[] {-1, -1};
    }
}
