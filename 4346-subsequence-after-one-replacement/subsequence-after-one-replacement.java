class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        int i0 = 0, i1 = 0;

        for (int j = 0; j < n && i1 < m; j++) {
            char c = t.charAt(j);

            if (s.charAt(i1) == c) i1++;
            i1 = Math.max(i1, i0 + 1);
            if (s.charAt(i0) == c) i0++;
        }

        return i1 == m;
    }
}