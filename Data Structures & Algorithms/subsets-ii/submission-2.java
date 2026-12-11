class Solution {
    List<List<Integer>> result = new ArrayList<>();
    private void generatesubsets(int n, int[] nums, List<Integer> current) {
        result.add(new ArrayList<>(current));
        for(int i=n;i<nums.length;i++){
            if((i>n)&&(nums[i]==nums[i-1])){
                continue;
            }
            current.add(nums[i]);
            generatesubsets(i+1,nums,current);
            current.remove(current.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> current = new ArrayList<>();
        generatesubsets(0, nums, current);
        return result;
    }
}