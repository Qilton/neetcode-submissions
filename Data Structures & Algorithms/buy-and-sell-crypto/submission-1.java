class Solution {
    public int maxProfit(int[] prices) {
       int n=prices.length;
        int max=0;
        int ll=Integer.MAX_VALUE;

        for(int i=0;i<n-1;i++){
            if(prices[i]<ll){
                ll=prices[i];
            }
            if((prices[i+1]-ll)>max){
                max=prices[i+1]-ll;
            }
        }

        return  max;
    }
}
