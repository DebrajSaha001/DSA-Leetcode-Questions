class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        // Handle zero numerator
        if (numerator == 0)
            return "0";

        StringBuilder sb = new StringBuilder();

        // Check whether the result is negative
        if ((numerator < 0) ^ (denominator < 0))
            sb.append("-");

        // Convert to positive long values
        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);

        // Calculate integer part
        sb.append(num / den);

        // Calculate remainder
        long remainder = num % den;

        // If no remainder, return the answer
        if (remainder == 0)
            return sb.toString();

        sb.append(".");

        // Store remainder and its position
        HashMap<Long, Integer> map = new HashMap<>();

        while (remainder != 0) {
            // Check whether remainder has appeared before
            if (map.containsKey(remainder)) {
                int index = map.get(remainder);
                sb.insert(index, "(");
                sb.append(")");
                break;
            }

            // Store current remainder and its position
            map.put(remainder, sb.length());

            // Generate next decimal digit
            remainder *= 10;
            long digit = remainder / den;
            sb.append(digit);

            // Calculate new remainder
            remainder %= den;
        }

        return sb.toString();
    }
}
