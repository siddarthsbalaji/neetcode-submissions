class Solution {
    List<List<Integer>> result = new ArrayList<>();
    private void generatesubsets(int n, int[] nums, List<Integer> current) {
        if (n == nums.length) {
            List<Integer> temp=new ArrayList<>(current);
            Collections.sort(temp);
            if(!result.contains(temp)){
                result.add(new ArrayList<>(temp));
            }
            return;
        }
        generatesubsets(n + 1, nums, current);
        current.add(nums[n]);
        generatesubsets(n + 1, nums, current);
        current.remove(current.size() - 1);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> current = new ArrayList<>();
        generatesubsets(0, nums, current);
        return result;
    }
}