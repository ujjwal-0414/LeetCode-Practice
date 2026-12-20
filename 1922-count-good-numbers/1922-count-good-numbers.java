class Solution {
    private final int M = 1_000_000_007;

    public long findPower(long a, long b) {
        if (b == 0) {
            return 1;
        }

        long half = findPower(a, b / 2);
        long result = (half * half) % M;

        if (b % 2 == 1) {
            result = (result * a) % M;
        }

        return result;
    }

    public int countGoodNumbers(long n) {
        long evenIndices = (n + 1) / 2;
        long oddIndices = n / 2;

        long firstPart = findPower(5, evenIndices);
        long secondPart = findPower(4, oddIndices);

        return (int) ((firstPart * secondPart) % M);
    }
}