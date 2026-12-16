class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        
        int n=nums.length;
        int count=n+1;
        int sum=0;
        for (int j=0;j<n;j++){
           sum=sum+nums[j];
           while (sum>=target){
            count=Math.min(count,j-i+1);
            sum=sum-nums[i];
            i++;
           }

        }
        if (count==n+1){
            return 0;
        }
        return count;
    }
}