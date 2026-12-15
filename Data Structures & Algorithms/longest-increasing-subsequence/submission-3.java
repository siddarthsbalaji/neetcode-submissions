class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length,max=1;
        int[] DP=new int[n];
        Arrays.fill(DP,1);
        for(int i=1;i<n;i++){
            for(int j=i-1;j>-1;j--){
                if(nums[j]<nums[i]){
                    DP[i]=Math.max(DP[i],DP[j]+1);
                }
            }
            max=Math.max(DP[i],max);
        }
        return max;
    }
}
