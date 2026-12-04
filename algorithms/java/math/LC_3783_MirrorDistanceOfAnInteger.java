// https://leetcode.com/problems/mirror-distance-of-an-integer/description/
package math;

public class LC_3783_MirrorDistanceOfAnInteger {
    public int mirrorDistance(int n) {
        int reversed = 0;
        int copy = n;

        while (copy > 0) {
            int digit = copy % 10;
            reversed = reversed * 10 + digit;
            copy /= 10;
        }

        return Math.abs(n - reversed);
    }
}
