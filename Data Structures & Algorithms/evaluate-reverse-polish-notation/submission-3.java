class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack=new ArrayDeque<>();int i;int a;
        for(String s:tokens){
            switch(s){
                case "+":
                    stack.push(stack.pop()+stack.pop());break;
                case "-":
                    a=stack.pop();stack.push(stack.pop()-a);break;
                case "/":
                    a=stack.pop();stack.push(stack.pop()/a);break;
                case "*":
                    stack.push(stack.pop()*stack.pop());break;
                default:
                    stack.push(Integer.parseInt(s));break;
            }
        }
        return stack.pop();
    }
}
