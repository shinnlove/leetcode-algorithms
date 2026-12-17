// LeetCode 397 · 整数替换 / Integer Replacement · Medium
// 配套笔记  ../LT_0397_动态规划_整数替换.md
// 手算样例 1（参数列表 → 参考结果）  [8] → 3
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #813
// https://leetcode.cn/problems/integer-replacement/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 偶则除 $2$，奇则加一或减一，求到 $1$ 的最少步。BFS 可行，但贪心按二进制更短。偶必右移；奇时若末两位为 $11$ 且不是 $3$，加一可消更多 $1$，否则减一。 $3$ 特判减一，避免加到 $4$ 再除两次多走。循环直到 $1$。
// 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
namespace method1 {
class Solution {
public:
    int integerReplacement(int N) {
        int ans = 0;
        long n = N;
        while (n != 1) {
            if ((n & 1) == 0)
                n >>= 1;
            else if (n != 3 && (n & 3) == 3)
                ++n;
            else
                --n;
            ++ans;
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(logn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/integer-replacement.cpp
namespace method2 {
// Time:  O(logn)
// Space: O(1)

// Iterative solution.
class Solution {
public:
    int integerReplacement(int n) {
        if (n == 2147483647) {
            return 2 + integerReplacement(n / 2 + 1);
        }

        int result = 0;
        while (n != 1) {
            const auto b = n & 3;
            if (n == 3) {
                --n;
            } else if (b == 3) {
                ++n;
            } else if (b == 1) {
                --n;
            } else {
                n /= 2;
            }
            ++result;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
