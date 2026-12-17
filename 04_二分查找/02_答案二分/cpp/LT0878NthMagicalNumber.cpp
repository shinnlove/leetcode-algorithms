// LeetCode 878 · 第 N 个神奇数字 / Nth Magical Number · Hard
// 配套笔记  ../LT_0878_二分查找_第_N_个神奇数字.md
// 手算样例 1（参数列表 → 参考结果）  [1,2,3] → 2
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #915
// https://leetcode.cn/problems/nth-magical-number/
// 数学 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0878.Nth%20Magical%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 二分查找
// 第 $n$ 个能被 $a$ 或 $b$ 整除的正整数， $n$ 达 $10^9$。直接按倍数枚举过慢。不超过 $x$ 的神奇数个数为 $x/a+x/b-x/lcm(a,b)$，该函数对 $x$ 单调。 在足够大的上界上二分最小的 $x$ 使计数达到 $n$，再取模。上界取 $(a+b)· n$ 已覆盖。 根据题目描述，神奇数字是能被 $a$ 或 $b$ 整除的正整数。 而我们知道，对于任意正整数 $x$，在 $[1,..x]$ 范围内，能被 $a$ 整除的数有 $⌊ \frac{x}{a} ⌋$ 个，能被 $b$ 整除的数有 $⌊ \frac{x}{b} ⌋$ 个，能被 $a$ 和 $b$ 同时整除的数有 $⌊ \frac{x}{c} ⌋$ 个，其中 $c$ 是 $a$ 和 $b$ 的最小公倍数。最小公倍数的计算公式为 $c = lcm(a, b) = \frac{a × b}{\gcd(a, b)}$。
// 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 是二分查找的上界，本题可以取 M=(a+b) × n。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0878.Nth%20Magical%20Number/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    const int mod = 1e9 + 7;

    int nthMagicalNumber(int n, int a, int b) {
        int c = lcm(a, b);
        ll l = 0, r = 1ll * (a + b) * n;
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            ll mid = l + r >> 1;
            if (mid / a + mid / b - mid / c >= n)
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            else
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
        }
        return l % mod;
    }
};
}

// 解法 2 · 二分查找
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/95/c/878.md
namespace method2 {
class Solution {
public:
    int nthMagicalNumber(int n, int a, int b) {
        const int MOD = 1'000'000'007;
        long long lcm = std::lcm(a, b);
        long long left = min(a, b) + n - 2;
        long long right = 1LL * min(a, b) * n; // 开区间 (left, right)
        while (left + 1 < right) { // 开区间不为空
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = left + (right - left) / 2;
            (mid / a + mid / b - mid / lcm >= n ? right : left) = mid;
        }
        return right % MOD;
    }
};
}

using Solution = method1::Solution;
