class Solution {
    public void reverse(int[] arr, int start, int end) {
        while(end > start) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            end--;
            start++;
        }
    }
    public void rotate(int[] nums, int k) {
        k =  k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }
}