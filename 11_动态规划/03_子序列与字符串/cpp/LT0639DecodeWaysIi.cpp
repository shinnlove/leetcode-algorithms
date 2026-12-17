// LeetCode 639 · 解码方法 II / Decode Ways II · Hard
// 配套笔记  ../LT_0639_动态规划_解码方法_II.md
// 手算样例 1（参数列表 → 参考结果）  ["*"] → 9
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1623
// https://leetcode.cn/problems/decode-ways-ii/
// 滚动动态规划与通配符计数
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/decode-ways-ii.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滚动动态规划与通配符计数
// 滚动保存长度为 i−1 和 i−2 的解码数。星号单独解码有 9 种，两位都是星号则有 15 种。分别计算单字符贡献和相邻字符配对贡献，再取模。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/decode-ways-ii.cpp
namespace method1 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int numDecodings(string s) {
        static const int M = 1000000007;
        static const int W = 3;
        // 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<long long> dp(W);
        dp[0] = 1;
        dp[1] = s[0] == '*' ? 9 : (s[0] != '0' ? dp[0] : 0);
        for (int i = 1; i < s.length(); ++i) {
            if (s[i] == '*') {
                dp[(i + 1) % W] = 9 * dp[i % W];
                if (s[i - 1] == '1') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + 9 * dp[(i - 1) % W]) % M;
                } else if (s[i - 1] == '2') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + 6 * dp[(i - 1) % W]) % M;
                } else if (s[i - 1] == '*') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + 15 * dp[(i - 1) % W]) % M;
                }
            } else {
                dp[(i + 1) % W] = s[i] != '0' ? dp[i % W] : 0;
                if (s[i - 1] == '1') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + dp[(i - 1) % W]) % M;
                } else if (s[i - 1] == '2' && s[i] <= '6') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + dp[(i - 1) % W]) % M;
                } else if (s[i - 1] == '*') {
                    dp[(i + 1) % W] = (dp[(i + 1) % W] + (s[i] <= '6' ? 2 : 1) * dp[(i - 1) % W]) % M;
                }
            }
        }
        return static_cast<int>(dp[s.length() % W]);
    }
};
}

using Solution = method1::Solution;
