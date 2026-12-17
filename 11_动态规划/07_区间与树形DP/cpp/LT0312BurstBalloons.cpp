// LeetCode 312 · 戳气球 / Burst Balloons · Hard
// 配套笔记  ../LT_0312_动态规划_戳气球.md
// 把区间中最后戳破的气球作为分割点。
// 手算样例 1（参数列表 → 参考结果）  [[3,1,5,8]] → 167
// 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
// 11_动态规划 / 07_区间与树形DP · 全局 #382
// https://leetcode.cn/problems/burst-balloons/
// 动态规划、动态规划 (自顶向下)、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0312.Burst%20Balloons/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 戳气球的顺序会改变两侧相邻关系，直接按戳破次序搜索会重复子区间。两端各补 $1$ 后，区间边界成为固定乘数。 若 $k$ 是开区间 $(i,j)$ 中最后戳破的气球，则左右子区间互不干扰，得分多出 $arr[i]· arr[k]· arr[j]$。为此定义 $f[i][j]$ 为戳完 $(i,j)$ 内全部气球的最大得分，按区间长度递增（代码中 $i$ 降序、 $j$ 升序）填表，答案为 $f[0][n+1]$。 我们记数组 $nums$ 的长度为 $n$。根据题目描述，我们可以在数组 $nums$ 的左右两端各添加一个 $1$，记为 $arr$。 然后，我们定义 $f[i][j]$ 表示戳破区间 $[i, j]$ 内的所有气球能得到的最多硬币数，那么答案即为 $f[0][n+1]$。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0312.Burst%20Balloons/README.md
namespace method1 {
class Solution {
public:
    int maxCoins(vector<int>& nums) {
        int n = nums.size();
        vector<int> arr(n + 2, 1);
        for (int i = 0; i < n; ++i) {
            arr[i + 1] = nums[i];
        }

        vector<vector<int>> f(n + 2, vector<int>(n + 2, 0));
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 2; j <= n + 1; ++j) {
                for (int k = i + 1; k < j; ++k) {
                    // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[i][k] + f[k][j] + arr[i] * arr[k] * arr[j]);
                }
            }
        }
        // 2. 需要交出的状态是 f[0][n + 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0][n + 1];
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// The brute-force recursion tries every possible bursting order, which repeats the same work many times. A useful way to think about this problem is: instead of choosing the first balloon to burst, choose the last balloon to burst in a subarray. Why this helps: - If balloon `i` is the last one to burst between indices `l` and `r`, then at that moment: - everything inside `(l..r)` except `i` is already gone - the neighbors of …
// 时间: O(n ^ 3) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
namespace method2 {
class Solution {
public:
    int maxCoins(vector<int>& nums) {
        int n = nums.size();
        vector<int> newNums(n + 2, 1);
        for (int i = 0; i < n; i++) {
            newNums[i + 1] = nums[i];
        }

        vector<vector<int>> dp(n + 2, vector<int>(n + 2, -1));
        return dfs(newNums, 1, newNums.size() - 2, dp);
    }

    int dfs(vector<int>& nums, int l, int r, vector<vector<int>>& dp) {
        if (l > r) return 0;
        if (dp[l][r] != -1) return dp[l][r];

        dp[l][r] = 0;
        for (int i = l; i <= r; i++) {
            int coins = nums[l - 1] * nums[i] * nums[r + 1];
            coins += dfs(nums, l, i - 1, dp) + dfs(nums, i + 1, r, dp);
            // 1. 写入 dp[l][r] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[l][r] = max(dp[l][r], coins);
        }
        // 2. 需要交出的状态是 dp[l][r]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[l][r];
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// We want the maximum coins we can get by bursting balloons in the best order. The key trick is to think in reverse: Instead of choosing which balloon to burst first, we choose which balloon is burst last in a range. If we are only looking at balloons between `l` and `r`, and balloon `i` is the last one burst in that range, then: - all balloons inside `(l..r)` except `i` are already gone - so the neighbors of `i` are fixed as…
// 时间: O(n^3) 空间: O(n^2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
namespace method3 {
class Solution {
public:
    int maxCoins(vector<int>& nums) {
        int n = nums.size();
        vector<int> newNums(n + 2, 1);
        for (int i = 0; i < n; i++) {
            newNums[i + 1] = nums[i];
        }

        vector<vector<int>> dp(n + 2, vector<int>(n + 2, 0));
        for (int l = n; l >= 1; l--) {
            for (int r = l; r <= n; r++) {
                for (int i = l; i <= r; i++) {
                    int coins = newNums[l - 1] * newNums[i] * newNums[r + 1];
                    coins += dp[l][i - 1] + dp[i + 1][r];
                    // 1. 写入 dp[l][r] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[l][r] = max(dp[l][r], coins);
                }
            }
        }

        // 2. 需要交出的状态是 dp[1][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[1][n];
    }
};
}

using Solution = method1::Solution;
