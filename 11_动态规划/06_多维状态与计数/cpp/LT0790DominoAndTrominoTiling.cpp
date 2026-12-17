// LeetCode 790 · 多米诺和托米诺平铺 / Domino and Tromino Tiling · Medium
// 配套笔记  ../LT_0790_动态规划_多米诺和托米诺平铺.md
// 铺砖需表示完整覆盖和缺角状态。
// 手算样例 1（参数列表 → 参考结果）  [3] → 5
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #190
// https://leetcode.cn/problems/domino-and-tromino-tiling/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 铺满 $2× n$，可用多米诺与 L 型三格，方案对 $10^9+7$ 取模。 $n≤ 1000$，按列枚举形状会重复子问题。 一列有四种填充：全满、只上、只下、全空。转移到第 $i$ 列只依赖第 $i-1$ 列这四态，对应补上一块竖/横/L。 滚动四个变量， $f[0]$ 为铺满前 $i$ 列的方案。初值空板为 $1$。 我们首先要读懂题意，题目实际上是让我们求铺满 $2× n$ 的面板的方案数，其中面板上的每个正方形只能被一个瓷砖覆盖。 瓷砖的形状有两种，分别是 `2 x 1` 型 和 `L` 型，并且两种瓷砖都可以旋转。我们将旋转后的瓷砖分别记为 `1 x 2` 型 和 `L'` 型。 我们定义 $f[i][j]$ 表示平铺前 $2× i$ 的面板，其中 $j$ 表示最后一列的状态。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为面板的列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
namespace method1 {
class Solution {
public:
    int numTilings(int n) {
        const int mod = 1e9 + 7;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        long long f[4] = {1, 0, 0, 0};
        for (int i = 1; i <= n; ++i) {
            long long g[4];
            g[0] = (f[0] + f[1] + f[2] + f[3]) % mod;
            g[1] = (f[2] + f[3]) % mod;
            g[2] = (f[1] + f[3]) % mod;
            g[3] = f[0];
            memcpy(f, g, sizeof(g));
        }
        // 2. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0];
    }
};
}

using Solution = method1::Solution;
