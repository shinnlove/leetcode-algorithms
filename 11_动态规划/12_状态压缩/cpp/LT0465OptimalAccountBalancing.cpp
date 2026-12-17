// LeetCode 465 · 最优账单平衡 / Optimal Account Balancing · Hard
// 配套笔记  ../LT_0465_动态规划_最优账单平衡.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1,10],[2,0,5]]] → 2
// 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
// 11_动态规划 / 12_状态压缩 · 全局 #1105
// https://leetcode.cn/problems/optimal-account-balancing/
// 状态压缩动态规划 + 子集枚举、DFS、回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/465.%20Optimal%20Account%20Balancing
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态压缩动态规划 + 子集枚举
// 把债务清零的最少转账次数。余额为 $0$ 的人可以忽略。对剩余 $m$ 个人枚举转账顺序， $m≤ 12$ 仍偏大，但可以按子集划分。 一个和为 $0$ 的子集最少需要 $|S|-1$ 次转账。令 $f[i]$ 为集合 $i$ 清零的最少次数：仅当收支和为 $0$ 时， $f[i]$ 不超过 $|i|-1$，再与所有非空真子集之和取最小。 子集枚举是 $O(3^m)$。先把交易收成余额数组，再只对和为零的集合做转移。
// 时间复杂度 O(3^n)，空间复杂度 O(2^n)。其中 n 是人的数量，本题中 n ≤ 12。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
namespace method1 {
class Solution {
public:
    int minTransfers(vector<vector<int>>& transactions) {
        int g[12]{};
        for (auto& t : transactions) {
            g[t[0]] -= t[2];
            g[t[1]] += t[2];
        }
        vector<int> nums;
        for (int x : g) {
            if (x) {
                nums.push_back(x);
            }
        }
        int m = nums.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[1 << m];
        memset(f, 0x3f, sizeof(f));
        f[0] = 0;
        for (int i = 1; i < 1 << m; ++i) {
            int s = 0;
            for (int j = 0; j < m; ++j) {
                if (i >> j & 1) {
                    // 2. 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[j];
                }
            }
            if (s == 0) {
                f[i] = __builtin_popcount(i) - 1;
                for (int j = (i - 1) & i; j; j = (j - 1) & i) {
                    // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = min(f[i], f[j] + f[i ^ j]);
                }
            }
        }
        return f[(1 << m) - 1];
    }
};
}

// 解法 2 · 动态规划、哈希计数、位运算
// 时间 O(n * 2^n), n is the size of debts.，空间 O(2^n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/optimal-account-balancing.cpp
namespace method2 {
// Time:  O(n * 2^n), n is the size of debts.
// Space: O(2^n)

class Solution {
public:
    int minTransfers(vector<vector<int>>& transactions) {
        unordered_map<int, int> account;
        for (const auto& transaction : transactions) {
            account[transaction[0]] += transaction[2];
            account[transaction[1]] -= transaction[2];
        }
        vector<int> debts;
        for (const auto& [_, debt] : account) {
            if (debt) {
                debts.emplace_back(debt);
            }
        }

        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(1 << debts.size());
        vector<int> sums(1 << debts.size());
        for (int i = 0; i < dp.size(); ++i) {
            for (int j = 0, bit = 1; j < debts.size(); ++j, bit <<= 1) {
                if ((i & bit) == 0) {
                    auto nxt = i | bit;
                    sums[nxt] = sums[i] + debts[j];
                    if (sums[nxt] == 0) {
                        // 2. 写入 dp[nxt] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[nxt] = max(dp[nxt], dp[i] + 1);
                    } else {
                        dp[nxt] = max(dp[nxt], dp[i]);
                    }
                }
            }
        }
        return debts.size() - dp.back();
    }
};
}


using Solution = method1::Solution;
