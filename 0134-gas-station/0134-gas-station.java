class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
      int n=gas.length;
      int start=0;
      int curr=0;
      int gassum=0;
      int costsum=0;
      for (int i=0;i<n;i++){
        gassum=gassum+gas[i];
        costsum=costsum+cost[i];
      }
      if (gassum<costsum){
        return -1;
      }


      for (int i=0;i<n;i++){
        curr=curr+gas[i]-cost[i];
        
        if (curr<0){
            start=i+1;
            curr=0;
        }
      }
    return start;
     
    }
}