// LeetCode 2466 · 统计构造好字符串的方案数 / Count Ways To Build Good Strings · Medium
// 配套笔记  ../LT_2466_动态规划_统计构造好字符串的方案数.md
// 手算样例 1（参数列表 → 参考结果）  [3,3,1,1] → 8
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1015
// https://leetcode.cn/problems/count-ways-to-build-good-strings/
// 记忆化搜索、动态规划、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2466.Count%20Ways%20To%20Build%20Good%20Strings/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-ways-to-build-good-strings.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 每次追加 $zero$ 个 $0$ 或 $one$ 个 $1$，长度落在 $[low,high]$ 即好串。 $high ≤ 10^5$，令 $dfs(i)$ 为已拼出长度 $i$ 时的方案：若 $i$ 已在区间内先计 $1$，再分支 $i+zero$ 与 $i+one$。越界为 $0$。 我们设计一个函数 $dfs(i)$ 表示从第 $i$ 位开始构造的好字符串的个数，答案即为 $dfs(0)$。 函数 $dfs(i)$ 的计算过程如下： - 如果 $i \gt high$，返回 $0$； - 如果 $low ≤ i ≤ high$，答案累加 $1$，然后 $i$ 之后既可以添加 $zero$ 个 $0$，也可以添加 $one$ 个 $1$，因此答案累加上 $dfs(i + zero) + dfs(i + one)$。 过程中，我们需要对答案取模，并且可以使用记忆化搜索减少重复计算。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n = high。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2466.Count%20Ways%20To%20Build%20Good%20Strings/README.md
namespace method1 {
class Solution {
public:
    const int mod = 1e9 + 7;

    int countGoodStrings(int low, int high, int zero, int one) {
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(high + 1, -1);
        function<int(int)> dfs = [&](int i) -> int {
            if (i > high) return 0;
            if (f[i] != -1) return f[i];
            long ans = i >= low && i <= high;
            ans += dfs(i + zero) + dfs(i + one);
            ans %= mod;
            f[i] = ans;
            return ans;
        };
        return dfs(0);
    }
};
}

// 解法 2 · 动态规划
// 每次追加 $zero$ 个 $0$ 或 $one$ 个 $1$，长度落在 $[low,high]$ 才是好串。 $high ≤ 10^5$，按追加顺序展开会重复大量长度。 较短的那一档总是先递归。 $zero$ 与 $one$ 都不小于 $1$，这次调用一定走向更大的长度，最坏调用链长度为 $high$，栈会溢出。 更长的长度在从 $high$ 往 $0$ 填时已经就绪。令 $f[i]$ 为当前长度已是 $i$ 时的好串数：区间内先计 $1$，再加上 $f[i+zero]$ 与 $f[i+one]$，越过 $high$ 的项视为 $0$。 令 $f[i]$ 表示当前长度已经是 $i$ 时，能够构造出的好字符串个数。答案为 $f[0]$。长度超过 $high$ 的贡献为 $0$。 从 $i = high$ 填到 $0$。若 $low ≤ i ≤ high$，当前字符串本身就是好串，先计入 $1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n = high。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2466.Count%20Ways%20To%20Build%20Good%20Strings/README.md
namespace method2 {
class Solution {
public:
    const int mod = 1e9 + 7;

    int countGoodStrings(int low, int high, int zero, int one) {
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(high + 1);
        for (int i = high; i >= 0; --i) {
            long ans = i >= low && i <= high;
            if (i + zero <= high) {
                // 2. 本轮对 ans 的贡献是 f[i + zero]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += f[i + zero];
            }
            if (i + one <= high) {
                // 3. 本轮对 ans 的贡献是 f[i + one]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += f[i + one];
            }
            f[i] = ans % mod;
        }
        return f[0];
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 以 dfs(low, high, zero, one, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The recursive solution has overlapping subproblems because we may reach the same string length through different paths. For example, adding `zero` then `one` might give the same length as adding `one` then `zero`. Memoization stores the result for each length we have already computed, avoiding redundant calculations.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-ways-to-build-good-strings.md
namespace method3 {
class Solution {
    const int mod = 1e9 + 7;
    vector<int> dp;

public:
    int countGoodStrings(int low, int high, int zero, int one) {
        dp.assign(high + 1, -1);
        return dfs(low, high, zero, one, 0);
    }

private:
    int dfs(int low, int high, int zero, int one, int length) {
        if (length > high) return 0;
        if (dp[length] != -1) return dp[length];
        dp[length] = (length >= low) ? 1 : 0;
        dp[length] = (dp[length] + dfs(low, high, zero, one, length + zero)) % mod;
        dp[length] = (dp[length] + dfs(low, high, zero, one, length + one)) % mod;
        // 需要交出的状态是 dp[length]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[length];
    }
};
}

using Solution = method1::Solution;
