class Solution {
    List<List<Integer>> result=new ArrayList<>();
    private void generatecombinations(
        int[] nums, int start, List<Integer> current, int remaining, int target) {
        if(remaining==0){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]>remaining){
                break;
            }
            current.add(nums[i]);
            generatecombinations(nums,i+1,current,remaining-nums[i],target);
            current.remove(current.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> current=new ArrayList<>();
        generatecombinations(candidates,0,current,target,target);
        return result;
    }
}