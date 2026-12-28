class Solution {
    public int countDigitOne(int n) {

        long count = 0;

        for (long i = 1; i <= n; i *= 10) {

            long high = n / (i * 10);
            long cur = (n / i) % 10;
            long low = n % i;

            count += high * i;

            if (cur == 1) {
                count += low + 1;
            }
            else if (cur > 1) {
                count += i;
            }
        }

        return (int) count;
    }
}