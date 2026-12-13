class Solution {
    private void backtrack(List<String> result,char[] buffer,int currently_open,int yet_to_be_opened,int index){
        if(index==buffer.length){
            result.add(new String(buffer));
            return;
        }
        if(yet_to_be_opened>0){
            buffer[index]='(';
            backtrack(result,buffer,currently_open+1,yet_to_be_opened-1,index+1);
        }
        if(currently_open>0){
            buffer[index]=')';
            backtrack(result,buffer,currently_open-1,yet_to_be_opened,index+1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        char[] buffer=new char[n*2];
        buffer[0]='(';
        backtrack(result,buffer,1,n-1,1);
        return result;
    }
}
