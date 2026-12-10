class Solution {
    public int rob(int[] nums) {
        if(nums.length<2){
            return nums[0];
        }
        int p1=0,p2=0,c1=0,c2=0,max1=0,max2=0;
        for(int i=0;i<nums.length-1;i++){
            max1=Math.max(p1,p2+nums[i]);
            p2=p1;
            p1=max1;
            max2=Math.max(c1,c2+nums[i+1]);
            c2=c1;
            c1=max2;
        }
        return Math.max(max1,max2);
    }
}
