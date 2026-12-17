// LeetCode 3032 · 统计各位数字都不同的数字个数 II / Count Numbers With Unique Digits II · Easy
// 配套笔记  ../LT_3032_动态规划_统计各位数字都不同的数字个数_II.md
// 手算样例 1（参数列表 → 参考结果）  [1,20] → 19
// 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
// 11_动态规划 / 11_数位约束 · 全局 #1596
// https://leetcode.cn/problems/count-numbers-with-unique-digits-ii/
// 状态压缩 + 数位 DP、枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态压缩 + 数位 DP
// 统计 $[a,b]$ 中各位互不相同的整数。区间可写成 $f(b)-f(a-1)$。按位枚举会遇到前导零与重复数字。 用二进制掩码记录已用数字，并带上是否贴上界，即可按数位 DP 计数。 $b ≤ 1000$，状态很少。 记忆化 $dfs(pos, mask, limit)$，前导零不占用掩码，空掩码表示尚未形成数字。
// 时间复杂度 O(10m 2^{10})，空间复杂度 O(m 2^{10})。其中 m 为 b 的位数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
namespace method1 {
class Solution {
public:
    int numberCount(int a, int b) {
        string num = to_string(b);
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[num.size()][1 << 10];
        memset(f, -1, sizeof(f));
        function<int(int, int, bool)> dfs = [&](int pos, int mask, bool limit) {
            if (pos >= num.size()) {
                return mask ? 1 : 0;
            }
            if (!limit && f[pos][mask] != -1) {
                // 2. 需要交出的状态是 f[pos][mask]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[pos][mask];
            }
            int up = limit ? num[pos] - '0' : 9;
            int ans = 0;
            for (int i = 0; i <= up; ++i) {
                if (mask >> i & 1) {
                    continue;
                }
                // 3. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                int nxt = mask == 0 && i == 0 ? 0 : mask | 1 << i;
                ans += dfs(pos + 1, nxt, limit && i == up);
            }
            if (!limit) {
                f[pos][mask] = ans;
            }
            return ans;
        };

        int y = dfs(0, 0, true);
        num = to_string(a - 1);
        memset(f, -1, sizeof(f));
        int x = dfs(0, 0, true);
        return y - x;
    }
};
}

// 解法 2 · 枚举
// $a,b ≤ 1000$，数位 DP 的状态开销并无必要。 直接枚举区间内每个整数，用集合判断各位是否互异即可，实现更短。
// 时间复杂度 O((b - a + 1) log b)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
namespace method2 {
class Solution {
public:
    bool isvalid(int n) {
        vector<bool> present(10, false);
        while (n) {
            const int dig = n % 10;
            if (present[dig])
                return false;
            present[dig] = true;
            n /= 10;
        }
        return true;
    }
    int numberCount(int a, int b) {
        int res = 0;
        for (int i = a; i <= b; ++i) {
            if (isvalid(i)) {
                ++res;
            }
        }
        return res;
    }
};
}

// 解法 3 · 哈希表, bitmask, 组合计数
// 时间 O(logb)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-numbers-with-unique-digits-ii.cpp
namespace method3 {
// Time:  O(logb)
// Space: O(1)

// hash table, bitmask, combinatorics
class Solution {
public:
    int numberCount(int a, int b) {
        const auto& count2 = [&](int n) {
            if (n == 0) {
                return 0;
            }
            int result = 1;
            for (int i = 0, cnt = 1; i < n - 1; ++i) {
                cnt *= 9 - i;
                result += cnt;
            }
            return 9 * result;
        };

        const auto& count = [&](int x) {
            int n = 1, base = 1;
            for (; x / (base * 10); base *= 10, ++n);
            int result = count2(n - 1);
            int lookup = 0;
            int cnt = 1;
            for (int i = 0; i < n - 1; ++i) {
                cnt *= 9 - i;
            }
            for (int i = 0; i < n; ++i, base /= 10) {
                const int d = (x / base) % 10;
                const int mask = lookup & (((1 << d) - 1) - (i == 0 ? 1 : 0));
                result += ((d - (i == 0 ? 1 : 0)) - __builtin_popcount(mask)) * cnt;
                cnt /= 9 - i;
                if (lookup & (1 << d)) {
                    break;
                }
                lookup |= 1 << d;
            }
            return result;
        };

        return count(b + 1) - count(a);
    }
};
}

using Solution = method1::Solution;
