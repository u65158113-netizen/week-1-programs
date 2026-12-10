import java.util.HashMap;
import java.util.Map;

class BadPairs {
    public long countBadPairs(int[] nums) {
        long n = nums.length;
        long totalPairs = n * (n - 1) / 2;
        long goodPairs = 0;

        Map<Long, Long> freq = new HashMap<>();

        for (int j = 0; j < nums.length; j++) {
            long diff = (long) nums[j] - j;
            goodPairs += freq.getOrDefault(diff, 0L);
            freq.put(diff, freq.getOrDefault(diff, 0L) + 1L);
        }

        return totalPairs - goodPairs;
    }
}