class Solution {
    public String minWindow(String s, String t) {
        int start=0,end=0,min=Integer.MAX_VALUE;String result="";
        HashMap<Character,Integer> tcount=new HashMap<>();
        HashMap<Character,Integer> window=new HashMap<>();
        for(char c:t.toCharArray()){
            if(tcount.containsKey(c)){
                tcount.put(c,tcount.get(c)+1);
            }
            else{
                tcount.put(c,1);
            }
        }
        int have=0,need=tcount.size();
        while(end!=s.length()){
            char c=s.charAt(end);
            if(window.containsKey(c)){
                window.put(c,window.get(c)+1);
            }
            else{
                window.put(c,1);
            }
            if(tcount.containsKey(c)){
                if(tcount.get(c).equals(window.get(c))){
                    have++;
                }
            }
            while(have==need){
                if(end-start+1<min){
                    result=s.substring(start,end+1);
                    min=end-start+1;
                }
                window.put(s.charAt(start),window.get(s.charAt(start))-1);
                if(tcount.containsKey(s.charAt(start))){
                    if(tcount.get(s.charAt(start))>window.get(s.charAt(start))){
                        have--;
                    }
                }
                start++;
            }
            end++;
        }
        if(min==Integer.MAX_VALUE){
            return "";
        }
        return result;
    }
}
