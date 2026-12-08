class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack=new ArrayDeque<>();int i;int a;
        for(String s:tokens){
            switch(s){
                case "+":
                    i=stack.pop()+stack.pop();stack.push(i);
                    break;
                case "-":
                a=stack.pop();
                    i=stack.pop()-a;stack.push(i);
                    break;
                case "/":
                    a=stack.pop();
                    i=stack.pop()/a;stack.push(i);
                    break;
                case "*":
                    i=stack.pop()*stack.pop();stack.push(i);
                    break;
                default:
                    stack.push(Integer.parseInt(s));
                    break;
            }
        }
        return stack.pop();
    }
}
