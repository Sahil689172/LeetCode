class Solution {
    public int maximumWealth(int[][] accounts) {
       int sum=0;
       for(int i=0;i<accounts.length;i++){
           int wealth=0;
        for(int j=0;j<accounts[0].length;j++){
            wealth=wealth+accounts[i][j];
            if(j==accounts[0].length-1){
                sum=Math.max(wealth,sum);
            }
        }
       }
       return sum;

    }
}