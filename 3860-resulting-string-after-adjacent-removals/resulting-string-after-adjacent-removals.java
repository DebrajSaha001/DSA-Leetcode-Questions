class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            // If stack is not empty, check the top character
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                // Check whether characters are consecutive
                if (Math.abs(current - top) == 1 || Math.abs(current - top) == 25) {
                    // Remove the top character
                    stack.deleteCharAt(stack.length() - 1);
                    // Current character is also removed
                    continue;
                }
            }

            // No valid pair: add current character
            stack.append(current);
        }

        return stack.toString();
    }
}