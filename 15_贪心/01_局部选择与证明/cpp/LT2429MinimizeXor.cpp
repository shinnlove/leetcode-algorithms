// LeetCode 2429 · 最小异或 / Minimize XOR · Medium
// 配套笔记  ../LT_2429_贪心_最小异或.md
// 手算样例 1（参数列表 → 参考结果）  [3,5] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1558
// https://leetcode.cn/problems/minimize-xor/
// 贪心 + 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 位运算
// $x$ 的置位数必须等于 $num2$，并与 $num1$ 的异或尽量小，即尽量让 $x$ 在高位上对齐 $num1$ 的 $1$。置位数至多 $31$，可按位贪心。 先从高到低占用 $num1$ 已有的 $1$；若名额仍剩，再从低到高填 $num1$ 为 $0$ 的位，以免抬高异或结果。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为 num1 和 num2 的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
namespace method1 {
class Solution {
public:
    int minimizeXor(int num1, int num2) {
        int cnt = __builtin_popcount(num2);
        int x = 0;
        for (int i = 30; ~i && cnt; --i) {
            if (num1 >> i & 1) {
                x |= 1 << i;
                --cnt;
            }
        }
        for (int i = 0; cnt; ++i) {
            if (num1 >> i & 1 ^ 1) {
                x |= 1 << i;
                --cnt;
            }
        }
        return x;
    }
};
}

// 解法 2 · 位运算
// 设 $n_1$ 为 $num_1$ 的二进制表示的长度，$c_1$ 为 $num_1$ 的置位数，$c_2$ 为 $num_2$ 的置位数。 基本思路： $x$ 的置位数和 $num_2$ 相同，意味着 $x$ 的二进制表示中有 $c_2$ 个 $1$，我们需要合理地分配这 $c_2$ 个 $1$。 为了让异或和尽量小，这些 $1$ 应当从高位到低位匹配 $num_1$ 中的 $1$；如果匹配完了还有多余的 $1$，那么就从低位到高位把 $0$ 改成 $1$。
// 时间复杂度：O(／lognum_1 - lognum_2／)。 空间复杂度：O(1)，仅用到若干变量。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/313/c/README.md
namespace method2 {
class Solution {
public:
    int minimizeXor(int num1, int num2) {
        int c1 = popcount((unsigned) num1);
        int c2 = popcount((unsigned) num2);
        // 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
        for (; c2 < c1; c2++) num1 &= num1 - 1; // 最低的 1 变成 0
        for (; c2 > c1; c2--) num1 |= num1 + 1; // 最低的 0 变成 1
        return num1;
    }
};
}

using Solution = method1::Solution;
