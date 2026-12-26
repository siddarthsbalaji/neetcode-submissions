class Solution {
    private boolean ispossible(int[] nums,int target){
        boolean[] can_reach=new boolean[target+1];
        can_reach[0]=true;
        for(int num:nums){
            for(int i=target;i>=num;i--){
                if(can_reach[i-num]){
                    can_reach[i]=true;
                }
            }
        }
        return can_reach[target];
    }
    public boolean canPartition(int[] nums) {
        int target=0;   
        for(int i:nums){
            target+=i;
        }
        if((target%2==1)||(nums.length==1)){
            return false;
        }
        target/=2;
        return ispossible(nums,target);
    }
}
