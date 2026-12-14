class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> left=new Stack<>();
        Stack<Integer> star=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('){
                left.push(i);
            }
            else if(c==')'){
                if(left.isEmpty()){
                    if(star.isEmpty()){
                        return false;
                    }
                    star.pop();
                }
                else{
                    left.pop();
                }
            }
            else{
                star.push(i);
            }
        }
        while(!left.isEmpty() && !star.isEmpty()){
            if(left.peek()<star.peek()){
                left.pop();star.pop();
            }
            else{
                return false;
            }
        }
        return left.isEmpty();
    }
}
