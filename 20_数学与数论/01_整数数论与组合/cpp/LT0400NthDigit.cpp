// LeetCode 400 · 第 N 位数字 / Nth Digit · Medium
// 配套笔记  ../LT_0400_数学与数论_第_N_位数字.md
// 按位数区间减去整块数字长度。
// 手算样例 1（参数列表 → 参考结果）  [3] → 3
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #397
// https://leetcode.cn/problems/nth-digit/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0400.Nth%20Digit/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 若将整数逐个拼接成字符串再取第 $n$ 位， $n$ 可达 $2^{31}-1$，整段序列无法物化。 同一位数的整数所贡献的位数可以闭式求出： $k$ 位数共 $9× 10^{k-1}$ 个，合计 $k× 9× 10^{k-1}$ 位。因此先按 $k$ 从 $1$ 递增，用减法判断 $n$ 落在哪一段，再由剩余偏移算出具体整数及其内部下标。 必须先扣完整段再定位，才能把「全局第 $n$ 位」化成「某个数的第 $idx$ 位」。 位数为 $k$ 的最小整数和最大整数分别为 $10^{k-1}$ 和 $10^k-1$，因此 $k$ 位数的总位数为 $k × 9 × 10^{k-1}$。 我们用 $k$ 表示当前数字的位数，用 $cnt$ 表示当前位数的数字的总数，初始时 $k=1$, $cnt=9$。
// 时间复杂度 O(log_{10} n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0400.Nth%20Digit/README.md
namespace method1 {
class Solution {
public:
    int findNthDigit(int n) {
        int k = 1, cnt = 9;
        while (1ll * k * cnt < n) {
            n -= k * cnt;
            ++k;
            cnt *= 10;
        }
        int num = pow(10, k - 1) + (n - 1) / k;
        int idx = (n - 1) % k;
        return to_string(num)[idx] - '0';
    }
};
}

using Solution = method1::Solution;
