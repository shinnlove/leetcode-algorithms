// LeetCode 826 · 安排工作以达到最大收益 / Most Profit Assigning Work · Medium
// 配套笔记  ../LT_0826_贪心_安排工作以达到最大收益.md
// 手算样例 1（参数列表 → 参考结果）  [[2,4,6,8,10],[10,20,30,40,50],[4,5,6,7]] → 100
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #699
// https://leetcode.cn/problems/most-profit-assigning-work/
// 排序 + 双指针、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 双指针
// 每个工人只能做难度不超过其能力的工作，并取其中利润最大者。 $n,m≤ 10^4$，对每个工人扫描全部工作偏慢。 将工人与工作分别按能力、难度排序后双指针推进：能力单调不减，可维护当前可达的最大利润。每个工人 $O(1)$ 取该最大值。 我们可以将工作按照能力升序排列，然后将工作按照难度升序排列。 然后我们遍历工人，对于每个工人，我们找出他能完成的工作中收益最大的那个，然后将这个收益加到答案中。
// 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 profit 和 worker 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
namespace method1 {
class Solution {
public:
    int maxProfitAssignment(vector<int>& difficulty, vector<int>& profit, vector<int>& worker) {
        // 1. 先把 worker 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(worker.begin(), worker.end());
        int n = profit.size();
        vector<pair<int, int>> jobs;
        for (int i = 0; i < n; ++i) {
            jobs.emplace_back(difficulty[i], profit[i]);
        }
        // 2. 先把 jobs 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(jobs.begin(), jobs.end());
        int ans = 0, mx = 0, i = 0;
        for (int w : worker) {
            while (i < n && jobs[i].first <= w) {
                // 3. mx 是滚动维护的历史最大值。新候选 jobs[i++].second 不能改进时保留原值。
                mx = max(mx, jobs[i++].second);
            }
            ans += mx;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 双指针需要排序。难度上限为 $10^5$，也可用数组 $f[d]$ 记录难度恰为 $d$ 的最大利润，再前缀取最大值，得到「能力不超过 $i$ 时的最佳利润」。 每个工人直接查表，省去对工人排序，适合难度范围不大的情形。 我们不妨记 $m = max(difficulty)$，定义一个长度为 $m + 1$ 的数组 $f$，其中 $f[i]$ 表示难度小于等于 $i$ 的工作中收益的最大值，初始时 $f[i] = 0$。 然后我们遍历工作，对于每个工作 $(d, p)$，我们更新 $f[d] = max(f[d], p)$。 接下来，我们从 $1$ 到 $m$ 遍历，对于每个 $i$，我们更新 $f[i] = max(f[i], f[i - 1])$。 最后，我们遍历工人，对于每个工人 $w$，我们将 $f[min(w, m)]$ 加到答案中。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 profit 的长度，而 M 是数组 difficulty 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
namespace method2 {
class Solution {
public:
    int maxProfitAssignment(vector<int>& difficulty, vector<int>& profit, vector<int>& worker) {
        int m = *max_element(begin(difficulty), end(difficulty));
        int f[m + 1];
        memset(f, 0, sizeof(f));
        int n = profit.size();
        for (int i = 0; i < n; ++i) {
            int d = difficulty[i];
            // 1. 写入 f[d] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[d] = max(f[d], profit[i]);
        }
        for (int i = 1; i <= m; ++i) {
            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i], f[i - 1]);
        }
        int ans = 0;
        for (int w : worker) {
            ans += f[min(w, m)];
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
