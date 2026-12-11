class Solution {
    private int max_crossing_subarray(int[] nums,int low,int high){
        int left=Integer.MIN_VALUE,right=Integer.MIN_VALUE,sum=0,mid=((high+low)/2);
        for(int i=mid;i>=low;i--){
            sum+=nums[i];
            left=Math.max(left,sum);
        }
        sum=0;
        for(int i=mid+1;i<=high;i++){
            sum+=nums[i];
            right=Math.max(right,sum);
        }
        return left+right;
    }
    private int max_subarray(int[] nums,int low,int high){
        if(low==high){
            return nums[low];
        }
        int mid=(high+low)/2;
        int lmax=max_subarray(nums,low,mid);
        int rmax=max_subarray(nums,mid+1,high);
        int cmax=max_crossing_subarray(nums,low,high);
        return Math.max((cmax),(Math.max(lmax,rmax)));
    }
    public int maxSubArray(int[] nums) {
        return max_subarray(nums,0,nums.length-1);
    }
}
