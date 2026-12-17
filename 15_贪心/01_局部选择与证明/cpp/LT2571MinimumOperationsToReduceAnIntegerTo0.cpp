// LeetCode 2571 · 将整数减少到零需要的最少操作数 / Minimum Operations to Reduce an Integer to 0 · Medium
// 配套笔记  ../LT_2571_贪心_将整数减少到零需要的最少操作数.md
// 手算样例 1（参数列表 → 参考结果）  [39] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1426
// https://leetcode.cn/problems/minimum-operations-to-reduce-an-integer-to-0/
// 贪心 + 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2571.Minimum%20Operations%20to%20Reduce%20an%20Integer%20to%200/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 位运算
// 每次可加或减一个 $2$ 的幂，把 $n$ 变为 $0$，求最少次数。把每一位单独加减需要与 $1$ 的个数相同的步数，但连续的 $1$ 可以加一个更高位再减，用更少步消掉。 自低向高扫描连续 $1$ 段：长度为 $1$ 则一次减去该位；更长则一次加上更高位，相当于把进位留给后面（计数留 $1$）。扫完后若仍剩一段，长度为 $1$ 再加一次，更长则加两次（先加后清）。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2571.Minimum%20Operations%20to%20Reduce%20an%20Integer%20to%200/README.md
namespace method1 {
class Solution {
public:
    int minOperations(int n) {
        int ans = 0, cnt = 0;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ++cnt;
            } else if (cnt > 0) {
                ++ans;
                cnt = cnt == 1 ? 0 : 1;
            }
        }
        ans += cnt == 1 ? 1 : 0;
        ans += cnt > 1 ? 2 : 0;
        return ans;
    }
};
}

using Solution = method1::Solution;
