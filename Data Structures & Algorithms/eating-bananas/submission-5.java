class Solution {
    private long eatingRate(int[] piles, int k) {
        long count = 0;
        for (int pile : piles) {
            count += (pile + k - 1) / k;
        }
        return count;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long totalBananas = 0;
        int max = 0;
        for (int pile : piles) {
            totalBananas += pile;
            max = Math.max(max, pile);
        }
        int low = (int) Math.max(1L, (totalBananas + h - 1) / h);
        int high = max;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (eatingRate(piles, mid) <= h) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}