class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();
    private int coincount(int[] coins,int amount){
        if(amount==0){
            return 0;
        }
        if(map.containsKey(amount)){
            return map.get(amount);
        }
        int count=Integer.MAX_VALUE;
        for(int i:coins){
            if(amount<i){
                continue;
            }
            int c=coincount(coins,amount-i);
            if(c!=Integer.MAX_VALUE){
                count=Math.min(count,c+1);
            }
        }
        map.put(amount,count);
        return count;
    }
    public int coinChange(int[] coins, int amount) {
        int result=coincount(coins,amount);
        if(result<Integer.MAX_VALUE){
            return result;
        }
        return -1;
    }
}
