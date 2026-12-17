// LeetCode 3592 · 硬币面值还原 / Inverse Coin Change · Medium
// 配套笔记  ../LT_3592_动态规划_硬币面值还原.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,0,2,0,3,0,4,0,5]] → [2,4,6]
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #1265
// https://leetcode.cn/problems/inverse-coin-change/
// 完全背包反推面额、动态规划
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 完全背包反推面额
// 按面额从小到大扫描。当前组合数和题目给定值相差 1 时，唯一的新组合是面额本身；其余差值无法由该面额修正。
// 时间 O(n²)，Java 辅助 O(n)，C++/Python 可在输入上逆向消去面额。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
namespace method1 {
// Time:  O(n^2)
// Space: O(1)

// dp
class Solution {
public:
    vector<int> findCoins(vector<int>& numWays) {
        vector<int> result;
        for (int i = 1; i <= size(numWays); ++i) {
            if (numWays[i - 1] == 1) {
                result.emplace_back(i);
                for (int j = size(numWays); j >= i; --j) {
                    numWays[j - 1] -= (j - i) - 1 >= 0 ? numWays[(j - i) - 1] : 1;
                }
            }
            if (numWays[i - 1]) {
                return {};
            }
        }
        return result;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
namespace method2 {
class Solution {
public:
    vector<int> findCoins(vector<int>& numWays) {
        vector<int> result;
        // 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(size(numWays) + 1);
        dp[0] = 1;
        for (int i = 1; i <= size(numWays); ++i) {
            if (numWays[i - 1] - dp[i] == 1) {
                result.emplace_back(i);
                for (int j = i; j <= size(numWays); ++j) {
                    dp[j] += dp[j - i];
                }
            }
            if (numWays[i - 1] - dp[i]) {
                return {};
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
