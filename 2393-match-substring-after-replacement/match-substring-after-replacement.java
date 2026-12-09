class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Storing all the allowed replacement
        boolean canReplace[][] = new boolean[128][128];

        for(char mapping[] : mappings)
            canReplace[mapping[0]][mapping[1]] = true;

        int n = s.length();
        int m = sub.length();

        // Trying every possible starting position
        for(int i = 0; i <= n - m; i++) {
            boolean matched = true;

            for(int j = 0; j < m; j++) {
                char og = sub.charAt(j);
                char target = s.charAt(i + j);

                // Characters must be equal or replaceable
                if(og != target && !canReplace[og][target]) {
                    matched = false;
                    break;
                }
            }

            // If every character matched
            if(matched)
                return true;
        }

        return false;
    }
}