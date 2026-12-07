// LeetCode 2427 · 公因子的数目 / Number of Common Factors · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1303
// https://leetcode.cn/problems/number-of-common-factors/
// 枚举、枚举优化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 公因子必整除 $\gcd(a,b)$。 $a,b ≤ 1000$，枚举 $[1,g]$ 判断是否整除 $g$ 即可，不必分别检查 $a$ 与 $b$。
// 时间复杂度 O(min(a, b))，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
namespace method1 {
class Solution {
public:
    int commonFactors(int a, int b) {
        int g = gcd(a, b);
        int ans = 0;
        for (int x = 1; x <= g; ++x) {
            ans += g % x == 0;
        }
        return ans;
    }
};
}

// 解法 2 · 枚举优化
// 方法一已线性扫到 $g$。因子成对出现，枚举到 $\sqrt{g}$ 即可同时计入 $x$ 与 $g/x$（平方时只计一次），时间降为 $O(\sqrt{g})$。
// 时间复杂度 O(√{min(a, b)})，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
namespace method2 {
class Solution {
public:
    int commonFactors(int a, int b) {
        int g = gcd(a, b);
        int ans = 0;
        for (int x = 1; x * x <= g; ++x) {
            if (g % x == 0) {
                ans++;
                ans += x * x < g;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
