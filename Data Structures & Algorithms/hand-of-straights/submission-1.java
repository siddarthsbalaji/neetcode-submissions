class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int[] cardcount=new int[1001];
        int count=hand.length,start=0;
        for(int i:hand){
            cardcount[i]++;
        }
        while(count!=0){
            while(cardcount[start]==0){
                start++;
            }
            if(start>(1000-groupSize)){
                return false;
            }
            cardcount[start]--;
            for(int i=1;i<groupSize;i++){
                if(cardcount[start+i]==0){
                    return false;
                }
                cardcount[start+i]--;
            }
            count-=groupSize;
        }
        return true;
    }
}
