class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean xflag=false,yflag=false,zflag=false;
        int x=target[0],y=target[1],z=target[2];
        for(int[] arr:triplets){
            if(arr[0]>x){
                continue;
            }
            if(arr[1]>y){
                continue;
            }
            if(arr[2]>z){
                continue;
            }
            if(arr[0]==x){
                xflag=true;
            }
            if(arr[1]==y){
                yflag=true;
            }
            if(arr[2]==z){
                zflag=true;
            }
            if(xflag && yflag && zflag){
                return true;
            }
        }
        return false;
    }
}
