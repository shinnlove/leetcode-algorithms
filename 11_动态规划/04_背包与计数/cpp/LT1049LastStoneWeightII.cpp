// LeetCode 1049 · 最后一块石头的重量 II / Last Stone Weight II · Medium
// 配套笔记  ../LT_1049_动态规划_最后一块石头的重量_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,7,4,1,8,1]] → 1
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #677
// https://leetcode.cn/problems/last-stone-weight-ii/
// 动态规划、动态规划优化、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 dp[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 每次粉碎两块石头等价于给它们相反的符号后求和，最终剩余是把石子分成两堆后的差的绝对值。 $n≤ 30$ 但总和只有几千，可转化为容量 $⌊ s/2⌋$ 的 $0$-$1$ 背包：一堆尽量接近一半。 $dp[i][j]$ 表示前 $i$ 块能否（或最大地）凑出不超过 $j$ 的重量。转移选或不选第 $i$ 块。 答案为 $s-2·dp[n][⌊ s/2⌋]$。 两个石头的重量越接近，粉碎后的新重量就越小。同样的，两堆石头的重量越接近，它们粉碎后的新重量也越小。 所以本题可以转换为，计算容量为 `sum / 2` 的背包最多能装多少重量的石头。 定义 `dp[i][j]` 表示从前 i 个石头中选出若干个，使得所选石头重量之和为不超过 j 的最大重量。
// 我们注意到 dp[i][j] 只与上一行 dp[i - 1][·] 有关，因此可以去掉第一维，从大到小枚举容量，将空间复杂度优化到 O(sum)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
namespace method1 {
class Solution {
public:
    int lastStoneWeightII(vector<int>& stones) {
        int s = accumulate(stones.begin(), stones.end(), 0);
        int m = stones.size(), n = s >> 1;
        vector<vector<int>> dp(m + 1, vector<int>(n + 1));
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                dp[i][j] = dp[i - 1][j];
                // 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                if (stones[i - 1] <= j) dp[i][j] = max(dp[i][j], dp[i - 1][j - stones[i - 1]] + stones[i - 1]);
            }
        }
        return s - dp[m][n] * 2;
    }
};
}

// 解法 2 · 动态规划优化
// 二维表中第 $i$ 行只依赖第 $i-1$ 行。滚动到一维数组并从大到小枚举容量，即可避免同一块石头被用两次，空间降为 $O(s)$。
// 我们注意到 dp[i][j] 只与上一行 dp[i - 1][·] 有关，因此可以去掉第一维，从大到小枚举容量，将空间复杂度优化到 O(sum)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
namespace method2 {
class Solution {
public:
    int lastStoneWeightII(vector<int>& stones) {
        int s = accumulate(stones.begin(), stones.end(), 0);
        int n = s >> 1;
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(n + 1);
        for (int& v : stones)
            for (int j = n; j >= v; --j)
                // 2. 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[j] = max(dp[j], dp[j - v] + v);
        return s - dp[n] * 2;
    }
};
}

// 解法 3 · 递归
// The key insight is that smashing stones is equivalent to partitioning them into two groups and finding the minimum difference between their sums. When two stones collide, the result is the absolute difference of their weights. If we think of assigning a positive or negative sign to each stone, the final result is the absolute value of the sum. This transforms the problem into finding a subset with sum as close to half the t…
// 时间: O(2 ^ n) 空间: O(min(n, m)) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight-ii.md
namespace method3 {
class Solution {
public:
    int lastStoneWeightII(vector<int>& stones) {
        int stoneSum = accumulate(stones.begin(), stones.end(), 0);
        int target = (stoneSum + 1) / 2;
        return dfs(0, 0, stones, stoneSum, target);
    }

private:
    int dfs(int i, int total, const vector<int>& stones, int stoneSum, int target) {
        if (total >= target || i == stones.size()) {
            return abs(total - (stoneSum - total));
        }
        return min(
            dfs(i + 1, total, stones, stoneSum, target),
            dfs(i + 1, total + stones[i], stones, stoneSum, target)
        );
    }
};
}

using Solution = method1::Solution;
