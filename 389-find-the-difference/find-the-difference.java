class Solution {
    public char findTheDifference(String s, String t) {
        int[] freq = new int[26];

        // Count the frequency of characters in s
        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i) - 'a']++;

        // Find the extra character in t
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            if (freq[ch - 'a'] == 0)
                return ch;

            freq[ch - 'a']--;
        }

        return ' ';
    }
}
