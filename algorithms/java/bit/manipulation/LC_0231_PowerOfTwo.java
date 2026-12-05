package bit.manipulation;

public class LC_0231_PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        if (n < 1) {
            return false;
        }

        int ones = 0;
        while (n > 0) {
            ones += n & 1;
            n >>= 1;
        }
        return ones <= 1;
    }
}
