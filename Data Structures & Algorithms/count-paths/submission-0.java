class Solution {
    public int uniquePaths(int m, int n) {
        if(m<2 || n<2){
            return 1;
        }
        int[][] DP=new int[m][n];
        for(int i=0;i<m;i++){
            DP[i][n-1]=1;
        }
        for(int i=0;i<n;i++){
            DP[m-1][i]=1;
        }
        for(int i=m-2;i>=0;i--){
            for(int j=n-2;j>=0;j--){
                DP[i][j]=DP[i+1][j]+DP[i][j+1];
            }
        }
        return DP[0][0];
    }
}
