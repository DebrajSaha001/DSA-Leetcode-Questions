class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char arr[] = hamsters.toCharArray();
        int buckets = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] == 'H') {
                // Already fed by a bucket present in left side
                if(i > 0 && arr[i - 1] == 'B')
                    continue;

                // Placing the bucket on the right side if possible
                if(i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }

                // Otherwise, placing the bucket on the left side
                else if(i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }

                // No position available to place the bucket
                else
                    return -1;
            }
        }

        return buckets;
    }
}
