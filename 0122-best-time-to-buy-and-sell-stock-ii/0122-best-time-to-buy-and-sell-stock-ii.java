class Solution {
    public int maxProfit(int[] prices) {
       
       int n=prices.length;
       int sum=0;
       int i=0;
       int j=i+1;
       while(j<n){
         if (prices[i]<prices[j]){
            sum=sum+prices[j]-prices[i];
            i++;
            j++;
         }
         else{
            i++;
            j++;
         }
       }
       return sum;
    }
}