// LeetCode 3592 · 硬币面值还原 / Inverse Coin Change · Medium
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
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
namespace method2 {
class Solution {
public:
    vector<int> findCoins(vector<int>& numWays) {
        vector<int> result;
        vector<int> dp(size(numWays) + 1);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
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
