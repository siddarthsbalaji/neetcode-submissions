class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean xflag=false,yflag=false,zflag=false;
        for(int[] arr:triplets){
            if(arr[0]>target[0]){
                continue;
            }
            if(arr[1]>target[1]){
                continue;
            }
            if(arr[2]>target[2]){
                continue;
            }
            if(arr[0]==target[0]){
                xflag=true;
            }
            if(arr[1]==target[1]){
                yflag=true;
            }
            if(arr[2]==target[2]){
                zflag=true;
            }
        }
        return(xflag && yflag && zflag);
    }
}
