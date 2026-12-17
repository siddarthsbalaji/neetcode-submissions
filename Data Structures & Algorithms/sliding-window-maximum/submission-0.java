class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length-k+1;int[] result=new int[n];
        PriorityQueue<Integer> Q=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<k;i++){
            Q.add(nums[i]);
        }
        result[0]=Q.peek();
        for(int i=1;i<n;i++){
            Q.remove(nums[i-1]);Q.add(nums[i-1+k]);
            result[i]=Q.peek();
        }
        return result;
    }
}
