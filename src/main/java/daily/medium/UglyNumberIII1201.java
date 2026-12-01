package daily.medium;

public class UglyNumberIII1201 {
    static void main() {
        UglyNumberIII1201 u = new UglyNumberIII1201();
        System.out.println(u.nthUglyNumber(3,2,3,5));
    }

//    binary search + inclusion-exclusion principle; time: O(logV + logC), space: O(1)
    public int nthUglyNumber(int n, int a, int b, int c) {
//        precompute 4 LCMs, so that each evaluation takes O(1) time
        long lab = lcm(a, b);
        long lbc = lcm(b,c);
        long lac = lcm(a,c);
        long labc = lcm(lab, c);
//        binary search for the smallest x with f(x) >= n, the nth ugly
        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countU(mid, a, b, c, lab, lbc, lac, labc) >= n)
                hi = mid;
            else
                lo = mid + 1;
        }

        return (int) lo;
    }

//    inclusion-exclusion: count the ugly numbers in [1,x]
    private long countU(long x, long a, long b, long c, long lab, long lbc, long lac, long labc) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}

/*
An ugly number is a positive integer that is divisible by a, b, or c.
Given four integers n, a, b, and c, return the nth ugly number.
Example 1:
Input: n = 3, a = 2, b = 3, c = 5
Output: 4
Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.
Example 2:
Input: n = 4, a = 2, b = 3, c = 4
Output: 6
Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4th is 6.
Example 3:
Input: n = 5, a = 2, b = 11, c = 13
Output: 10
Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5th is 10.

Constraints:
1 <= n, a, b, c <= 10^9
1 <= a * b * c <= 10^18
It is guaranteed that the result will be in range [1, 2 * 10^9].
 */


/*
Since n can be as large as 10^9, we cannot enumerate ugly numbers one by one. Instead of finding the n-th ugly number
directly, we can count how many ugly numbers do not exceed a given value.

For a positive integer x, let f(x) be the number of ugly numbers in the interval [1,x], that is, the number of positive
integers in [1,x] divisible by a, b, or c. Let A, B, and C be the sets of integers in [1,x] divisible by a, b, and c,
respectively. Since f(x)=∣A∪B∪C∣, by the inclusion-exclusion principle:

∣A∪B∪C∣=∣A∣+∣B∣+∣C∣−∣A∩B∣−∣A∩C∣−∣B∩C∣+∣A∩B∩C∣

Here:
There are ⌊x/a⌋ numbers divisible by 'a' in [1,x], so ∣A∣=⌊x/a⌋. Similarly,
∣B∣=⌊x/b⌋ and ∣C∣=⌊x/c⌋.
A number is divisible by both a and b if and only if it is divisible by lcm(a,b). Therefore,
∣A∩B∣=⌊x / lcm(a,b)⌋. We can obtain ∣A∩C∣ and ∣B∩C∣ similarly.
A number is divisible by a, b, and c if and only if it is divisible by lcm(a,b,c). Therefore,
∣A∩B∩C∣=⌊x / lcm(a,b,c)⌋.
This gives the formula for f(x):

f(x) = ⌊x / a⌋ + ⌊x / b⌋ + ⌊x / c⌋ − ⌊x / lcm(a,b)⌋ − ⌊x / lcm(a,c)⌋ − ⌊x / lcm(b,c)⌋ + ⌊x / lcm(a,b,c)⌋.

The function f(x) is nondecreasing: as x increases, [1,x] contains more integers, so the count of ugly numbers in
it cannot decrease.
Let x0 be the smallest positive integer satisfying f(x0)≥n (taking f(0)=0).
Then x0 is the n-th ugly number:
If x0 were not ugly, the ugly numbers in [1,x0] and [1,x0−1] would be identical, so f(x0) = f(x0−1).
Since f(x0)≥n, we would have f(x0−1)≥n, contradicting the minimality of x0. Thus, x0 must be ugly, and f(x0)=f(x0−1)+1.
By minimality, f(x0−1) < n ≤ f(x0).
Together with f(x0)=f(x0−1)+1, this gives f(x0−1)=n−1 and f(x0)=n. Therefore, exactly n ugly numbers do not exceed x0,
making x0 the n-th ugly number.
By the problem constraints, the answer lies in [1,2×10^9], so we can find x0
with binary search over this range. For a candidate x, if f(x)≥n, then x0 ≤x; otherwise, x0 >x. When the binary
search ends, the left endpoint gives the answer.

To evaluate f(x) in O(1) time during the search, we precompute the four LCMs using lcm(x,y)=
(x * y) / gcd(x,y)  via the Euclidean algorithm and lcm(a,b,c)=lcm(lcm(a,b),c).

Time Complexity:
Let V = 2×10^9 be the upper bound of the binary search, and let C = max(a,b,c), where a, b, and c are the given
divisors.
Time complexity: O(logV+logC).
Precomputing the four least common multiples takes O(logC) time using the Euclidean algorithm. The binary search
performs O(logV) iterations, each of which computes f(x) using a constant number of integer arithmetic operations.
 */