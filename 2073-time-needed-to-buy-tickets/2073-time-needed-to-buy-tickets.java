class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int t=0;
        int target =tickets[k];
        for(int i=0;i<tickets.length;i++){
            if(i<=k){
                t+=Math.min(tickets[i],target);
            }
            else{
                t+=Math.min(tickets[i],target-1);
            }
        }
       return t; 
    }
}