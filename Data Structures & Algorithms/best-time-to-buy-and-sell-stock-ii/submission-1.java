class Solution {
    public int maxProfit(int[] prices) {
        int[] profit = new int[prices.length];
        int sum=0;
        profit[0]=-1;
        for(int i=1;i<prices.length;i++){
            profit[i] = prices[i]-prices[i-1];
        }
        for(int num:profit){
            if(num>0) sum+=num;
        }
        return sum;
    }
}