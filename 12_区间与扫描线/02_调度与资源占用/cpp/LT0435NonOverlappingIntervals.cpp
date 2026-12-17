// LeetCode 435 · 无重叠区间 / Non-overlapping Intervals · Medium
// 配套笔记  ../LT_0435_区间与扫描线_无重叠区间.md
// 最多保留互不重叠区间，优先选最早结束。
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[3,4],[1,3]]] → 1
// 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
// 12_区间与扫描线 / 02_调度与资源占用 · 全局 #139
// https://leetcode.cn/problems/non-overlapping-intervals/
// 排序 + 贪心、动态规划 (自顶向下)、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0435.Non-overlapping%20Intervals/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 去掉最少区间使剩下的互不重叠，等价于选出最多互不重叠区间。枚举子集不可行。 按右端点升序后贪心：能接在上一段后面的就留下。先结束的区间给后面留出更多空间，因此按右端排序。 答案初值为区间总数，每留下一段减一，即「总数减去最大相容子集」。 我们首先将区间按照右边界升序排序，用一个变量 $pre$ 记录上一个区间的右边界，用一个变量 $ans$ 记录需要移除的区间数量，初始时 $ans = intervals.length$。 然后遍历区间，对于每一个区间： - 若当前区间的左边界大于等于 $pre$，说明该区间无需移除，直接更新 $pre$ 为当前区间的右边界，然后将 $ans$ 减一； - 否则，说明该区间需要移除，不需要更新 $pre$ 和 $ans$。 最后返回 $ans$ 即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0435.Non-overlapping%20Intervals/README.md
namespace method1 {
class Solution {
public:
    int eraseOverlapIntervals(vector<vector<int>>& intervals) {
        // 1. 先确定 intervals 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        ranges::sort(intervals, [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });
        int ans = intervals.size();
        // 2. 给 pre 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int pre = INT_MIN;
        for (const auto& e : intervals) {
            int l = e[0], r = e[1];
            if (pre <= l) {
                --ans;
                pre = r;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// We want to remove the minimum number of intervals so that the remaining intervals do not overlap. A common trick is to flip the problem: - instead of counting removals directly, find the maximum number of non-overlapping intervals we can keep - then: - `minimum removals = total intervals - maximum kept` This solution sorts intervals by end time. After that, for any interval `i`, the next interval we choose must start at or …
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
namespace method2 {
class Solution {
public:
    int eraseOverlapIntervals(vector<vector<int>>& intervals) {
        sort(intervals.begin(), intervals.end(), [](auto& a, auto& b) {
            return a[1] < b[1];
        });
        int n = intervals.size();
        vector<int> memo(n, -1);

        int maxNonOverlapping = dfs(intervals, 0, memo);
        return n - maxNonOverlapping;
    }

private:
    int dfs(const vector<vector<int>>& intervals, int i, vector<int>& memo) {
        if (i >= intervals.size()) return 0;
        if (memo[i] != -1) return memo[i];

        int res = 1;
        // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < intervals.size(); j++) {
            if (intervals[i][1] <= intervals[j][0]) {
                // 2. res 是滚动维护的历史最大值。新候选 1 + dfs(intervals, j, memo) 不能改进时保留原值。
                res = max(res, 1 + dfs(intervals, j, memo));
            }
        }
        memo[i] = res;
        return res;
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// We want to remove the minimum number of intervals so that the remaining intervals do not overlap. A useful trick is to instead find the maximum number of non-overlapping intervals we can keep. Once we know that: - `minimum removals = total intervals - maximum kept` After sorting intervals by end time, we can build a DP array where: - `dp[i]` = the maximum number of non-overlapping intervals we can keep ending at interval `i…
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
namespace method3 {
class Solution {
public:
    int eraseOverlapIntervals(vector<vector<int>>& intervals) {
        sort(intervals.begin(), intervals.end(), [](auto& a, auto& b) {
            return a[1] < b[1];
        });
        int n = intervals.size();
        vector<int> dp(n, 0);

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (intervals[j][1] <= intervals[i][0]) {
                    // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = max(dp[i], 1 + dp[j]);
                }
            }
        }

        int maxNonOverlapping = *max_element(dp.begin(), dp.end());
        return n - maxNonOverlapping;
    }
};
}

using Solution = method1::Solution;
