class Solution {
    public long getDescentPeriods(int[] prices) {
        int i;
        long streak=1,count=1;
        for(i=0;i<prices.length-1;i++){
            if(prices[i]-prices[i+1]==1){
                streak++;
            }
            else{
                streak=1;
            }
            count+=streak;
            
        }
        return count;
        
    }
}
