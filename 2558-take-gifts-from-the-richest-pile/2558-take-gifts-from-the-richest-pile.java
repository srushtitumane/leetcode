class Solution {
    public long pickGifts(int[] gifts, int k) {

        for (int i = 0; i < k; i++) {
            int max = 0;
            int index = 0;

            for (int j = 0; j < gifts.length; j++) {
                if (gifts[j] > max) {
                    max = gifts[j];
                    index = j;
                }
            }

            gifts[index] = (int) Math.sqrt(max);
        }

        long sum = 0;
        for (int i = 0; i < gifts.length; i++) {
            sum += gifts[i];
        }

        return sum;
    }
}