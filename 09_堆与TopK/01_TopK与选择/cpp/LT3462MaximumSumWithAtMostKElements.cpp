// LeetCode 3462 · 提取至多 K 个元素的最大总和 / Maximum Sum With at Most K Elements · Medium
// 配套笔记  ../LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]],[1,2],2] → 7
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1464
// https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/
// 贪心 + 优先队列（小根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（小根堆）
// 每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。应优先取全局最大的合法格子。 先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。 小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。堆内之和即答案。
// 时间复杂度 O(nm(log m + log k))，空间复杂度 O(k)。其中 n 和 m 分别为矩阵 grid 的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
namespace method1 {
class Solution {
public:
    long long maxSum(vector<vector<int>>& grid, vector<int>& limits, int k) {
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> pq;
        int n = grid.size();

        for (int i = 0; i < n; ++i) {
            vector<int> nums = grid[i];
            int limit = limits[i];
            // 2. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
            ranges::sort(nums);

            for (int j = 0; j < limit; ++j) {
                pq.push(nums[nums.size() - j - 1]);
                // 3. 先允许第 k+1 个候选进入，再按堆顶的优先级淘汰一项，新加入的也可能马上出局。
                if (pq.size() > k) {
                    pq.pop();
                }
            }
        }

        long long ans = 0;
        while (!pq.empty()) {
            ans += pq.top();
            pq.pop();
        }

        return ans;
    }
};
}

// 解法 2 · 贪心, 快速选择
// 时间 O(n * m)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-with-at-most-k-elements.cpp
namespace method2 {
// Time:  O(n * m)
// Space: O(1)

// greedy, quick select
class Solution {
public:
    long long maxSum(vector<vector<int>>& grid, vector<int>& limits, int k) {
        vector<int> candidates;
        for (int i = 0; i < size(grid); ++i) {
            int cnt = min(k, limits[i]);
            if (cnt - 1 >= 0) {
                nth_element(begin(grid[i]), begin(grid[i]) + (cnt - 1), end(grid[i]), greater<int>());
                while (cnt) {
                    candidates.emplace_back(grid[i][--cnt]);
                }
           }
        }
        int64_t result = 0;
        if (k - 1 >= 0) {
            nth_element(begin(candidates), begin(candidates) + (k - 1), end(candidates), greater<int>());
            result = accumulate(cbegin(candidates), cbegin(candidates) + k, 0ll);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
