// LeetCode 2579 · 统计染色格子数 / Count Total Number of Colored Cells · Medium
// 配套笔记  ../LT_2579_数学与数论_统计染色格子数.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 1
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1155
// https://leetcode.cn/problems/count-total-number-of-colored-cells/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2579.Count%20Total%20Number%20of%20Colored%20Cells/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 第 $1$ 分钟涂一格，之后每分钟在已涂格子的四邻新涂一圈。模拟 $n$ 分钟在 $n≤ 10^5$ 时格子数量平方增长，不必落盘。 第 $n$ 分钟的图形是菱形，十字方向各有 $n$ 格，面积为 $1+4(1+2+…+(n-1))=2n(n-1)+1$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2579.Count%20Total%20Number%20of%20Colored%20Cells/README.md
namespace method1 {
class Solution {
public:
    long long coloredCells(int n) {
        return 2LL * n * (n - 1) + 1;
    }
};
}

using Solution = method1::Solution;
