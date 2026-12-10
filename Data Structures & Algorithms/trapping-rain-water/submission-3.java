class Solution {
    private int amount(int[] height,int l,int r){
        int h=Math.min(height[l],height[r]);
        int amt=0;
        for(int i=l+1;i<r;i++){
            amt+=h-height[i];
        }
        return amt;
    }
    public int trap(int[] height) {
        int l=0,r=1,count=0;
        while(true){
            while(r<height.length && height[r]<height[l]){
                r++;
            }
            if(r==height.length){
                break;
            }
            count+=amount(height,l,r);
            l=r;r++;
        }
        int peak=l;
        l=height.length-2;r=height.length-1;
        while(true){
            while(l>=peak && height[l]<height[r]){
                l--;
            }
            if(l<peak){
                return count;
            }
            count+=amount(height,l,r);
            r=l;l--;
        }
    }
}
