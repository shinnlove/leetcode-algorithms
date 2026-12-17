// LeetCode 1025 · 除数博弈 / Divisor Game · Easy
// 配套笔记  ../LT_1025_动态规划_除数博弈.md
// 手算样例 1（参数列表 → 参考结果）  [2] → true
// 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
// 11_动态规划 / 09_博弈状态 · 全局 #599
// https://leetcode.cn/problems/divisor-game/
// 数学归纳法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学归纳法
// $n≤ 1000$，可用 DP 记录每个剩余值的胜负：存在一种 $x$ 使对手面对必败态则先手胜。观察小值可知奇数先手败、偶数先手胜，随后可用归纳确认。 奇数的真因数仍为奇数，减去后留给对手偶数；偶数总能减 $1$ 留给对手奇数。因此胜负完全由 $n$ 的奇偶决定。 返回 $n$ 为偶数即可，不必再做递推。 - 当 $n=1$，先手败 - 当 $n=2$，先手拿 $1$，剩下 $1$，后手败，先手胜 - 当 $n=3$，先手拿 $1$，剩下 $2$，后手胜，先手败 - 当 $n=4$，先手拿 $1$，剩下 $3$，后手败，先手胜 - ... 猜想，当 $n$ 为奇数时，先手败；当 $n$ 为偶数时，先手胜。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
namespace method1 {
class Solution {
public:
    bool divisorGame(int n) {
        return n % 2 == 0;
    }
};
}

// 解法 2 · 动态规划, 数论
// 时间 O(nlogn)，空间 O(nlogn)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divisor-game.cpp
namespace method2 {
class Solution {
public:
    bool divisorGame(int n) {
        const auto& factors = [](int n) {
            vector<vector<int>> result(n + 1);
            for (int i = 1; i <= n; ++i) {
                for (int j = i; j <= n; j += i) {
                    result[j].emplace_back(i);
                }
            }
            return result;
        };

        const auto& FACTORS = factors(n);
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<bool> dp(n + 1);
        for (int i = 2; i <= n; ++i) {
            for (const auto& j : FACTORS[i]) {
                if (j != i && !dp[i - j]) {
                    dp[i] = true;
                    break;
                }
            }
        }
        // 2. 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n];
    }
};
}

using Solution = method1::Solution;
