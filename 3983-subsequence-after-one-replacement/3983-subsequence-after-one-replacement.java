
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];
        left[0] = 0;

        for (int i = 0; i < n; i++) {
            left[i + 1] = left[i];

            while (left[i + 1] < m &&
                   s.charAt(i) != t.charAt(left[i + 1])) {
                left[i + 1]++;
            }

            if (left[i + 1] < m) {
                left[i + 1]++;
            } else {
                left[i + 1] = m + 1;
            }
        }
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            right[i] = right[i + 1];

            while (right[i] > 0 &&
                   s.charAt(i) != t.charAt(right[i] - 1)) {
                right[i]--;
            }

            if (right[i] > 0) {
                right[i]--;
            } else {
                right[i] = -1;
            }
        }
        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
