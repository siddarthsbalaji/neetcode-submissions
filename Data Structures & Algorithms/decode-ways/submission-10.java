class Solution {
    public int numDecodings(String s) {
        if(s.charAt(0)=='0'){
            return 0;
        }
        if(s.length()==1){
            return 1;
        }
        int[] DP=new int[s.length()];
        DP[0]=1;
        int combined=(10*(s.charAt(0)-'0'))+(s.charAt(1)-'0');
        if(combined<27){
            if(combined%10==0){
                DP[1]=1;
            }
            else{
                DP[1]=2;
            }
        }
        else{
            if(combined%10==0){
                return 0;
            }
            else{
                DP[1]=1;
            }
        }
        for(int i=2;i<s.length();i++){
            int pd=s.charAt(i-1)-'0';
            int cd=s.charAt(i)-'0';
            combined=(10*pd)+cd;
            if(combined==0){
                return 0;
            }
            if(combined<10){
                DP[i]=DP[i-1];
                continue;
            }
            if(combined==10){
                DP[i]=DP[i-2];continue;
            }
            if(combined<20){
                DP[i]=DP[i-1]+DP[i-2];continue;
            }
            if(combined==20){
                DP[i]=DP[i-2];continue;
            }
            if(combined<27){
                DP[i]=DP[i-1]+DP[i-2];continue;
            }
            if(combined%10==0){
                return 0;
            }
            DP[i]=DP[i-1];
        }
        return DP[s.length()-1];
    }
}
