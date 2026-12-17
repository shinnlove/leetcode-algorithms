// LeetCode 1335 · 工作计划的最低难度 / Minimum Difficulty of a Job Schedule · Hard
// 配套笔记  ../LT_1335_动态规划_工作计划的最低难度.md
// 手算样例 1（参数列表 → 参考结果）  [[6,5,4,3,2,1],2] → 7
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1495
// https://leetcode.cn/problems/minimum-difficulty-of-a-job-schedule/
// 动态规划、动态规划 (自顶向下)、动态规划 (自顶向下 Optimized)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 把工作序列切成 $d$ 段，每段难度为段内最大值，总和尽量小。工作不可重排， $n ≤ 300$、 $d ≤ 10$，枚举切分点仍过多。前 $i$ 份工作用 $j$ 天的最优只依赖「最后一天做完 $[k..i]$」。 令 $f[i][j]$ 为该最优。倒序枚举 $k$ 时可同步维护段内最大值，转移到 $f[k-1][j-1]$。工作数不足天数则无解。
// 时间复杂度 O(n^2d)，空间复杂度 O(nd)。其中 n 和 d 分别为工作数量和需要计划的天数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
namespace method1 {
class Solution {
public:
    int minDifficulty(vector<int>& jobDifficulty, int d) {
        int n = jobDifficulty.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1][d + 1];
        memset(f, 0x3f, sizeof(f));
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= min(d, i); ++j) {
                int mx = 0;
                for (int k = i; k; --k) {
                    // 2. mx 是滚动维护的历史最大值。新候选 jobDifficulty[k - 1] 不能改进时保留原值。
                    mx = max(mx, jobDifficulty[k - 1]);
                    f[i][j] = min(f[i][j], f[k - 1][j - 1] + mx);
                }
            }
        }
        return f[n][d] == 0x3f3f3f3f ? -1 : f[n][d];
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// 以 dfs(0, d, -1, jobDifficulty) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// We need to split `n` jobs across `d` days, where each day must have at least one job, and the difficulty of a day is the maximum difficulty among all jobs scheduled that day. This is a classic partitioning problem. At each step, we decide how many consecutive jobs to assign to the current day, then recursively solve for the remaining jobs and days. We track the maximum job difficulty seen so far for the current day and expl…
// 时间: O(n * d * m) 空间: O(n * d * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
namespace method2 {
class Solution {
    vector<vector<vector<int>>> dp;

    int dfs(int i, int d, int curMax, const vector<int>& jobDifficulty) {
        if (i == jobDifficulty.size()) return d == 0 ? 0 : INT_MAX / 2;
        if (d == 0) return INT_MAX / 2;
        if (dp[i][d][curMax + 1] != -1) return dp[i][d][curMax + 1];

        int maxSoFar = max(curMax, jobDifficulty[i]);
        int res = min(
            dfs(i + 1, d, maxSoFar, jobDifficulty),
            maxSoFar + dfs(i + 1, d - 1, -1, jobDifficulty)
        );

        dp[i][d][curMax + 1] = res;
        return res;
    }

public:
    int minDifficulty(vector<int>& jobDifficulty, int d) {
        int n = jobDifficulty.size();
        if (n < d) return -1;

        int m = *max_element(jobDifficulty.begin(), jobDifficulty.end());
        dp = vector<vector<vector<int>>>(n, vector<vector<int>>(d + 1, vector<int>(m + 5, -1)));
        return dfs(0, d, -1, jobDifficulty);
    }
};
}

// 解法 3 · 动态规划 (自顶向下 Optimized)
// The previous approach tracks `cur_max` as part of the state, which can lead to many states. We can optimize by restructuring: instead of tracking the current maximum, we iterate over all possible ending positions for the current day. For each starting position `i` and remaining days `d`, we try ending the day at positions `i, i+1, ..., n-d` (leaving enough jobs for remaining days). While iterating, we maintain a running max…
// 时间: O(n ^ 2 * d) 空间: O(n * d)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
namespace method3 {
class Solution {
    vector<vector<int>> dp;

public:
    int minDifficulty(vector<int>& jobDifficulty, int d) {
        int n = jobDifficulty.size();
        if (n < d) return -1;

        dp.assign(n, vector<int>(d + 1, -1));
        return dfs(0, d, jobDifficulty);
    }

private:
    int dfs(int i, int d, vector<int>& jobDifficulty) {
        if (dp[i][d] != -1) return dp[i][d];

        int n = jobDifficulty.size();
        int maxi = jobDifficulty[i];
        if (d == 1) {
            for (int j = i; j < n; j++) {
                // 1. maxi 是滚动维护的历史最大值。新候选 jobDifficulty[j] 不能改进时保留原值。
                maxi = max(maxi, jobDifficulty[j]);
            }
            dp[i][d] = maxi;
            return maxi;
        }

        int res = INT_MAX / 2;
        // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < n; j++) {
            res = min(res, maxi + dfs(j, d - 1, jobDifficulty));
            maxi = max(maxi, jobDifficulty[j]);
        }
        dp[i][d] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
