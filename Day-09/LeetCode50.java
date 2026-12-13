// ----------------------LeetCode 50 : Pow(x, n)-------------------------

// we can do it simply by using return Math.pow(x, n)
// ----------but we can not use functions direclty sometimes so we have to optimize our approach

// Optimized approach: Binary Exponentiation
// Time	O(log n) --->  Power gets divided by 2 in every iteration

// --but this is not running whole testcases...


public class LeetCode50 {
    public static double myPow(double x, int n) {
        long power = n;

        if(power < 0){
            x = 1/x;
            power = -power;
        }

        double ans = 1.0;

        while(power != 0){
            if((power&1) != 0){
                ans *= x;
            }

            x *= x;
            power >>= 1;
        }

        return ans;
    }

    public static void main(String[] args) {
        double x = 2.00000;
        int n = 10;

        System.out.println(myPow(x, n));
    }
}
