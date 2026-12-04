class Solution {
    List<List<Integer>> result = new ArrayList<>();
    private void generatecombinations(
        int[] nums, int start, List<Integer> current, int sum, int target) {
        if (sum == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (sum > target) {
            return;
        }
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            generatecombinations(nums, i, current, sum + nums[i], target);
            current.remove(current.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> current = new ArrayList<>();
        generatecombinations(nums, 0, current, 0, target);
        return result;
    }
}