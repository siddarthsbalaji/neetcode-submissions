class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result=new ArrayList<>();
        HashMap<Character,Integer> firstindex=new HashMap<>();
        HashMap<Character,Integer> lastindex=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            lastindex.put(c,i);
            if(!firstindex.containsKey(c)) firstindex.put(c,i);
        }
        int start=0,end=0;
        while(start!=s.length()){
            end=lastindex.get(s.charAt(start));
            for(int i=start+1;i<=end;i++){
                end=Math.max(end,lastindex.get(s.charAt(i)));
            }
            result.add(end-start+1);start=end+1;
        }
        return result;
    }
}
