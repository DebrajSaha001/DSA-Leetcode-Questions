class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];

        // Build prefix array
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j < m) {
                pre[i + 1] = j + 1;
                j++;
            } else {
                pre[i + 1] = m + 1;
            }
        }

        // Build suffix array
        j = m - 1;
        suf[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j >= 0) {
                suf[i] = j;
                j--;
            } else {
                suf[i] = -1;
            }
        }

        // Check every possible replacement index
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) {
                return true;
            }
        }

        return false;
    }
}