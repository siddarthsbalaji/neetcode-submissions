class Solution {
    private int binarysearch(int[] nums, int target, int l, int r) {
        while (l <= r) {
            int m = (l + r) / 2;
            if (nums[m] == target) {
                return m;
            }
            if (nums[m] > target) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int pivot = -1;
        while (l < r) {
            int m = (l + r) / 2;
            if (nums[m] <= nums[r]) {
                r = m;
            } else {
                l = m + 1;
            }
        }
        pivot = Math.max(l, 1);
        int res = binarysearch(nums, target, 0, pivot - 1);
        if (res != -1) {
            return res;
        }
        return binarysearch(nums, target, pivot, nums.length - 1);
    }
}
