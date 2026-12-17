// LeetCode 818 · 赛车 / Race Car · Hard
// 配套笔记  ../LT_0818_动态规划_赛车.md
// 手算样例 1（参数列表 → 参考结果）  [3] → 2
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1525
// https://leetcode.cn/problems/race-car/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 指令序列对应在数轴上加速或掉头，目标位置可达 $10^4$，直接 BFS 状态（位置、速度）偏多。注意到连续 $k$ 次 A 到达 $2^k-1$，任何目标都可由「越过再回头」或「中途回头再加速」拼成。 令 $dp[i]$ 为到达位置 $i$ 的最少指令。若 $i=2^k-1$ 则恰好 $k$ 次 A；否则比较「冲到 $2^k-1$ 再回头」以及在第 $k-1$ 次加速后提前回头走 $j$ 步再折返的代价，取最小。
// 时间复杂度 O(n log n)。其中 n 为 target。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
namespace method1 {
class Solution {
public:
    int racecar(int target) {
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(target + 1);
        for (int i = 1; i <= target; ++i) {
            int k = 32 - __builtin_clz(i);
            // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            if (i == (1 << k) - 1) {
                dp[i] = k;
                continue;
            }
            dp[i] = dp[(1 << k) - 1 - i] + k + 1;
            for (int j = 0; j < k; ++j) {
                dp[i] = min(dp[i], dp[i - (1 << (k - 1)) + (1 << j)] + k - 1 + j + 2);
            }
        }
        // 3. 需要交出的状态是 dp[target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[target];
    }
};
}

using Solution = method1::Solution;
