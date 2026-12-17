// LeetCode 2652 · 倍数求和 / Sum Multiples · Easy
// 配套笔记  ../LT_2652_数学与数论_倍数求和.md
// 手算样例 1（参数列表 → 参考结果）  [7] → 21
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1250
// https://leetcode.cn/problems/sum-multiples/
// 枚举、数学（容斥原理）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 求和 $[1,n]$ 中能被 $3$、 $5$ 或 $7$ 整除的数。 $n ≤ 1000$，枚举每个 $x$ 判断整除即可，实现最直接。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
namespace method1 {
class Solution {
public:
    int sumOfMultiples(int n) {
        int ans = 0;
        for (int x = 1; x <= n; ++x) {
            if (x % 3 == 0 || x % 5 == 0 || x % 7 == 0) {
                // 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += x;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 数学（容斥原理）
// 方法一线性扫过 $n$。能被 $x$ 整除的数构成等差数列，其和有闭式；容斥去掉重复倍数后可 $O(1)$ 求值。 即 $f(3)+f(5)+f(7)-f(15)-f(21)-f(35)+f(105)$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
namespace method2 {
class Solution {
public:
    int sumOfMultiples(int n) {
        auto f = [&](int x) {
            int m = n / x;
            return (x + m * x) * m / 2;
        };
        return f(3) + f(5) + f(7) - f(3 * 5) - f(3 * 7) - f(5 * 7) + f(3 * 5 * 7);
    }
};
}

// 解法 3 · 递归调用实现
// 在 $[1,n]$ 中，$m$ 的倍数有 $k = ≤ft⌊\dfrac{n}{m}\right⌋$ 个，即 $$ m,2m,…,km $$ 结合等差数列求和公式，这些数的和为 $$ s(m) = \dfrac{k(k+1)}{2} · m $$ 再结合容斥原理，可以算出 $3$ 或 $5$ 或 $7$ 的倍数之和，即 $$ s(3) + s(5) + s(7) - s(15) - s(21) - s(35) + s(105) $$
// 时间复杂度：O(1)。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/342/b/README.md
namespace method3 {
class Solution {
    int s(int n, int m) {
        return n / m * (n / m + 1) / 2 * m;
    }
public:
    int sumOfMultiples(int n) {
        return s(n, 3) + s(n, 5) + s(n, 7) - s(n, 15) - s(n, 21) - s(n, 35) + s(n, 105);
    }
};
}

using Solution = method1::Solution;
