class Solution {
    List<List<Integer>> result;
    private void backtrack(int[] nums, boolean[] used, List<Integer> current) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current);
            used[i] = false;
            current.remove(current.size() - 1);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>());
        return result;
    }
}
