class Solution {
    List<String> result;
    HashMap<Integer,String> map;
    private void backtrack(String current,int index,String digits){
        if(index==digits.length()){
            result.add(current);
            return;
        }
        int digit=(digits.charAt(index)-'2');
        String charset=map.get(digit);
        for(char c:charset.toCharArray()){
            backtrack(current+String.valueOf(c),index+1,digits);
        }
    }
    public List<String> letterCombinations(String digits) {
        result=new ArrayList<>();
        if(digits.length()==0){
            return result;
        }
        map=new HashMap<>();
        map.put(0,"abc");
        map.put(1,"def");
        map.put(2,"ghi");
        map.put(3,"jkl");
        map.put(4,"mno");
        map.put(5,"pqrs");
        map.put(6,"tuv");
        map.put(7,"wxyz");
        String current="";
        backtrack(current,0,digits);
        return result;
    }
}
