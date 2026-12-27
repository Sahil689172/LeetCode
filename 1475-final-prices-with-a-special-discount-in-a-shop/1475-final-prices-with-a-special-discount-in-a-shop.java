class Solution {
    public int[] finalPrices(int[] prices) {

        int k = 0;
        int[] ans = new int[prices.length];

        for (int i = 0; i < prices.length; i++) {

            int j = i + 1;
            boolean found = false;

            while (j < prices.length) {

                if (prices[j] <= prices[i]) {
                    ans[k] = prices[i] - prices[j];
                    found = true;
                    break;
                }
                else {
                    j++;
                }
            }

            if (!found) {
                ans[k] = prices[i];
            }

            k++;
        }

        return ans;
    }
}