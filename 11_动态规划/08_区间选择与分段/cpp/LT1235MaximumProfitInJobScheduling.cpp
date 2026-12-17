// LeetCode 1235 · 规划兼职工作 / Maximum Profit in Job Scheduling · Hard
// 配套笔记  ../LT_1235_动态规划_规划兼职工作.md
// 工作按结束时间排序，用二分找到可衔接前驱。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3],[3,4,5,6],[50,10,40,70]] → 120
// 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
// 11_动态规划 / 08_区间选择与分段 · 全局 #325
// https://leetcode.cn/problems/maximum-profit-in-job-scheduling/
// 记忆化搜索 + 二分查找、动态规划 + 二分查找、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-profit-in-job-scheduling.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索 + 二分查找
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 工作区间不可重叠， $n ≤ 5× 10^4$，按时间枚举子集不可行。做到第 $i$ 份与否只影响其后开始时间不早于其结束时间的工作。 按开始时间排序后， $dfs(i)$ 在「跳过 $i$」与「做 $i$ 再跳到第一份 $start≥ end_i$ 的工作」之间取大。后者的下标用二分在有序开始时间上查找。记忆化使每个 $i$ 只算一次。 我们先将工作按照开始时间从小到大排序，然后设计一个函数 $dfs(i)$ 表示从第 $i$ 份工作开始，可以获得的最大报酬。答案即为 $dfs(0)$。 函数 $dfs(i)$ 的计算过程如下： 对于第 $i$ 份工作，我们可以选择做，也可以选择不做。如果不做，最大报酬就是 $dfs(i + 1)$；如果做，我们可以通过二分查找，找到在第 $i$ 份工作结束时间之后开始的第一份工作，记为 $j$，那么最大报酬就是 $profit[i] + dfs(j)$。取两者的较大值即可。
// 时间复杂度 O(n log n)。其中 n 是工作的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
namespace method1 {
class Solution {
public:
    int jobScheduling(vector<int>& startTime, vector<int>& endTime, vector<int>& profit) {
        int n = profit.size();
        vector<tuple<int, int, int>> jobs(n);
        for (int i = 0; i < n; ++i) jobs[i] = {startTime[i], endTime[i], profit[i]};
        // 先使 jobs 有序，后面的二分才能根据中点判断整侧元素。
        sort(jobs.begin(), jobs.end());
        vector<int> f(n);
        function<int(int)> dfs = [&](int i) -> int {
            if (i >= n) return 0;
            if (f[i]) return f[i];
            auto [_, e, p] = jobs[i];
            tuple<int, int, int> t{e, 0, 0};
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(jobs.begin() + i + 1, jobs.end(), t, [&](auto& l, auto& r) -> bool { return get<0>(l) < get<0>(r); }) - jobs.begin();
            int ans = max(dfs(i + 1), p + dfs(j));
            f[i] = ans;
            return ans;
        };
        return dfs(0);
    }
};
}

// 解法 2 · 动态规划 + 二分查找
// 方法一按开始时间排序，并从末尾填一张后缀表。这里改按结束时间排序， $dp[i]$ 表示前 $i$ 份工作的最优报酬：不做则继承 $dp[i-1]$，做则加上在其开始前结束的最后一份工作的 $dp[j]$， $j$ 仍由二分得到。 方法一按开始时间排序并从末尾填表。这里改按结束时间排序，定义前缀表。 先将工作排序，这次我们按照结束时间从小到大排序，然后定义 $dp[i]$，表示前 $i$ 份工作中，可以获得的最大报酬。答案即为 $dp[n]$。初始化 $dp[0]=0$。 对于第 $i$ 份工作，我们可以选择做，也可以选择不做。如果不做，最大报酬就是 $dp[i]$；如果做，我们可以通过二分查找，找到在第 $i$ 份工作开始时间之前结束的最后一份工作，记为 $j$，那么最大报酬就是 $profit[i] + dp[j]$。取两者的较大值即可。
// 时间复杂度 O(n log n)。其中 n 是工作的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
namespace method2 {
class Solution {
public:
    int jobScheduling(vector<int>& startTime, vector<int>& endTime, vector<int>& profit) {
        int n = profit.size();
        vector<tuple<int, int, int>> jobs(n);
        for (int i = 0; i < n; ++i) jobs[i] = {endTime[i], startTime[i], profit[i]};
        // 1. 先使 jobs 有序，后面的二分才能根据中点判断整侧元素。
        sort(jobs.begin(), jobs.end());
        vector<int> dp(n + 1);
        for (int i = 0; i < n; ++i) {
            auto [_, s, p] = jobs[i];
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            int j = upper_bound(jobs.begin(), jobs.begin() + i, s, [&](int x, auto& job) -> bool { return x < get<0>(job); }) - jobs.begin();
            // 2. 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[i + 1] = max(dp[i], dp[j] + p);
        }
        // 3. 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n];
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// This is a classic interval scheduling problem. For each job, we have two choices: skip it or take it. If we take a job, we earn its profit but must skip all overlapping jobs. By sorting jobs by start time and using memoization, we can efficiently explore all valid schedules.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-profit-in-job-scheduling.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> intervals;
    vector<int> cache;

    int jobScheduling(vector<int>& startTime, vector<int>& endTime, vector<int>& profit) {
        int n = startTime.size();
        intervals.resize(n, vector<int>(3));
        cache.assign(n, -1);

        for (int i = 0; i < n; i++) {
            intervals[i] = {startTime[i], endTime[i], profit[i]};
        }
        // 1. 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(intervals.begin(), intervals.end());

        return dfs(0);
    }

private:
    int dfs(int i) {
        if (i == intervals.size()) {
            return 0;
        }
        if (cache[i] != -1) {
            // 2. 需要交出的状态是 cache[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return cache[i];
        }

        // Don't include
        int res = dfs(i + 1);

        // Include
        int j = i + 1;
        while (j < intervals.size() && intervals[i][1] > intervals[j][0]) {
            j++;
        }

        return cache[i] = max(res, intervals[i][2] + dfs(j));
    }
};
}

using Solution = method1::Solution;
