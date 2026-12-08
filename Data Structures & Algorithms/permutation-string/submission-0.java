class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] s1arr=new int[26];int[] s2arr=new int[26];
        for(char c:s1.toCharArray()){
            s1arr[c-'a']++;
        }
        int l=0;
        int r=s1.length()-1;
        for(int i=0;i<=r;i++){
            s2arr[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(s1arr,s2arr)){
            return true;
        }
        while(r<s2.length()-1){
            s2arr[s2.charAt(l)-'a']--;
            l++;r++;
            s2arr[s2.charAt(r)-'a']++;
            if(Arrays.equals(s1arr,s2arr)){
                return true;
            }
            
        }
        return false;
    }
}
