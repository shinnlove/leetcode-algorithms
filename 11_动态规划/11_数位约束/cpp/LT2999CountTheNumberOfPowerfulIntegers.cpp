// LeetCode 2999 · 统计强大整数的数目 / Count the Number of Powerful Integers · Hard
// 配套笔记  ../LT_2999_动态规划_统计强大整数的数目.md
// 手算样例 1（参数列表 → 参考结果）  [1,6000,4,"124"] → 5
// 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
// 11_动态规划 / 11_数位约束 · 全局 #1746
// https://leetcode.cn/problems/count-the-number-of-powerful-integers/
// 数位 DP
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2999.Count%20the%20Number%20of%20Powerful%20Integers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数位 DP
// 统计 $[start,finish]$ 中、每位 $≤ limit$ 且以 $s$ 为后缀的个数。区间计数化为 $f(finish)-f(start-1)$。数位 DP 按位填写，高位受 $limit$ 与上界紧约束，低 $|s|$ 位必须匹配 $s$（紧约束时还须 $s ≤$ 上界剩余）。 $t$ 比 $s$ 短则方案为 $0$。记忆化 $(pos,lim)$ 即可，上界长度不超过 $16$。
// 时间复杂度 O(D log M)，空间复杂度 O(log M)。其中 M 为数字的上限，而 D = 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2999.Count%20the%20Number%20of%20Powerful%20Integers/README.md
namespace method1 {
class Solution {
public:
    long long numberOfPowerfulInt(long long start, long long finish, int limit, string s) {
        string t = to_string(start - 1);
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        long long f[20];
        memset(f, -1, sizeof(f));

        auto dfs = [&](this auto&& dfs, int pos, int lim) -> long long {
            if (t.size() < s.size()) {
                return 0;
            }
            if (!lim && f[pos] != -1) {
                // 2. 需要交出的状态是 f[pos]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[pos];
            }
            if (t.size() - pos == s.size()) {
                return lim ? s <= t.substr(pos) : 1;
            }
            long long ans = 0;
            int up = min(lim ? t[pos] - '0' : 9, limit);
            for (int i = 0; i <= up; ++i) {
                ans += dfs(pos + 1, lim && i == (t[pos] - '0'));
            }
            if (!lim) {
                f[pos] = ans;
            }
            return ans;
        };

        long long a = dfs(0, true);
        t = to_string(finish);
        memset(f, -1, sizeof(f));
        long long b = dfs(0, true);
        return b - a;
    }
};
}

// 解法 2 · 深度优先搜索、记忆化
// 推演 memo[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 定义 $dfs(i,limitLow,limitHigh)$ 表示构造第 $i$ 位及其之后数位的合法方案数，其余参数的含义为： - $limitHigh$ 表示当前是否受到了 $finish$ 的约束（我们要构造的数字不能超过 $finish$）。若为真，则第 $i$ 位填入的数字至多为 $finish[i]$，否则至多为 $9$，这个数记作 $hi$。如果在受到约束的情况下填了 $finish[i]$，那么后续填入的数字仍会受到 $finish$ 的约束。例如 $finish=123$，那么 $i=0$ 填的是 $1$ 的话，$i=1$ 的这一位至多填 $2$。 - $limitLow$ 表示当前是否受到了 $start$ 的约束（我们要构造的数字不能低于 $start$）。若为真，则第 $i$ 位填入的数字至少为 $start[i]$，否则至少为 $0$，这个数记作 $lo$。
// 时间复杂度：O(nD)，其中 n=O(log finish)，D=10。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数等于 O(n)，单个状态的计算时间为 O(D)，所以动态规划的时间复杂度为 O(nD)。 空间复杂度：O(n)。即状态个数。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/121/d/README.md
namespace method2 {
class Solution {
public:
    long long numberOfPowerfulInt(long long start, long long finish, int limit, string s) {
        string low = to_string(start);
        string high = to_string(finish);
        int n = high.size();
        low = string(n - low.size(), '0') + low; // 补前导零，和 high 对齐
        int diff = n - s.size();

        // 分开记录 memo 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<long long> memo(n, -1);
        auto dfs = [&](this auto&& dfs, int i, bool limit_low, bool limit_high) -> long long {
            if (i == low.size()) {
                return 1;
            }

            if (!limit_low && !limit_high && memo[i] != -1) {
                return memo[i]; // 之前计算过
            }

            // 第 i 个数位可以从 lo 枚举到 hi
            // 如果对数位还有其它约束，应当只在下面的 for 循环做限制，不应修改 lo 或 hi
            int lo = limit_low ? low[i] - '0' : 0;
            int hi = limit_high ? high[i] - '0' : 9;

            long long res = 0;
            if (i < diff) { // 枚举这个数位填什么
                for (int d = lo; d <= min(hi, limit); d++) {
                    res += dfs(i + 1, limit_low && d == lo, limit_high && d == hi);
                }
            } else { // 这个数位只能填 s[i-diff]
                int x = s[i - diff] - '0';
                if (lo <= x && x <= hi) { // 题目保证 x <= limit，无需判断
                    res = dfs(i + 1, limit_low && x == lo, limit_high && x == hi);
                }
            }

            if (!limit_low && !limit_high) {
                memo[i] = res; // 记忆化 (i,false,false)
            }
            return res;
        };
        return dfs(0, true, true);
    }
};
}

// 解法 3 · 数学, 组合计数
// 时间 O(logf)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-the-number-of-powerful-integers.cpp
namespace method3 {
// Time:  O(logf)
// Space: O(1)

// math, combinatorics
class Solution {
public:
    long long numberOfPowerfulInt(long long start, long long finish, int limit, string s) {
        const auto& count = [&](int64_t x) {
            const auto& length = [](int64_t x) {
                int result = 0;
                for (; x; x /= 10) {
                    ++result;
                }
                return result;
            };

            int64_t result = 0;
            const int n = length(x);
            const int l = n - size(s);
            int64_t base = powl(10, n);
            int i = 0;
            for (int64_t cnt = powl(limit + 1, l); i < l; ++i) {
                base /= 10;
                const int curr = x / base % 10;
                cnt /= limit + 1;
                result += (min(curr - 1, limit) - 0 + 1) * cnt;
                // 边界自测  令 curr 恰好等于 limit，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (curr > limit) {
                    break;
                }
            }
            if (i == l) {
                if (x % base >= stoll(s)) {
                    ++result;
                }
            }
            return result;
        };

        return count(finish) - count(start - 1);
    }
};
}

using Solution = method1::Solution;
