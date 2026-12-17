// LeetCode 56 · 合并区间 / Merge Intervals · Medium
// 12_区间与扫描线 / 01_合并插入与交集 · 全局 #3
// https://leetcode.cn/problems/merge-intervals/
// 排序 + 一次遍历、起点与终点事件扫描、以左端点为下标记录最远右端
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 一次遍历
// 重叠关系在无序时难以定位。若反复任取区间与其余区间两两合并，最坏时间 $O(n^2)$，且合并顺序杂乱。 $n ≤ 10^4$ 偏紧。 按左端点排序后，一个区间只会与「当前尚未闭合的那段」重叠：后续区间的起点更大，不可能跳过中间再叠回来。 因此排序后扫一遍，用一对端点维护正在合并的区间，一旦与下一个断开就写入答案。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(intervals.begin(), intervals.end());
        int st = intervals[0][0], ed = intervals[0][1];
        vector<vector<int>> ans;
        for (int i = 1; i < intervals.size(); ++i) {
            if (ed < intervals[i][0]) {
                ans.push_back({st, ed});
                st = intervals[i][0];
                ed = intervals[i][1];
            } else {
                ed = max(ed, intervals[i][1]);
            }
        }
        ans.push_back({st, ed});
        return ans;
    }
};
}

// 解法 2 · 起点与终点事件扫描
// This approach treats each interval as a pair of events on a number line: - an interval starts at `start` - an interval ends at `end` Instead of merging intervals directly, we track how many intervals are currently active as we move from left to right along the number line. The key idea: - when the number of active intervals goes from `0 → positive`, a merged interval starts - when it goes from `positive → 0`, a merged inter…
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        map<int, int> mp;
        for (const auto& interval : intervals) {
            mp[interval[0]]++;
            mp[interval[1]]--;
        }

        vector<vector<int>> res;
        vector<int> interval;
        int have = 0;
        for (const auto& [i, count] : mp) {
            if (interval.empty()) {
                interval.push_back(i);
            }
            have += count;
            if (have == 0) {
                interval.push_back(i);
                res.push_back(interval);
                interval.clear();
            }
        }
        return res;
    }
};
}

// 解法 3 · 以左端点为下标记录最远右端
// We want to merge all overlapping intervals so the result contains only non-overlapping ranges. This solution uses a greedy idea with an auxiliary array: - For every possible start point `start`, we record the farthest end of any interval that begins at `start` - Then we scan from left to right, maintaining the farthest point we must still cover (`have`) While scanning:
// 时间: O(n + m) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        int max_val = 0;
        for (const auto& interval : intervals) {
            max_val = max(interval[0], max_val);
        }

        vector<int> mp(max_val + 1, 0);
        for (const auto& interval : intervals) {
            int start = interval[0];
            int end = interval[1];
            mp[start] = max(end + 1, mp[start]);
        }

        vector<vector<int>> res;
        int have = -1;
        int intervalStart = -1;
        for (int i = 0; i < mp.size(); i++) {
            if (mp[i] != 0) {
                if (intervalStart == -1) intervalStart = i;
                have = max(mp[i] - 1, have);
            }
            if (have == i) {
                res.push_back({intervalStart, have});
                have = -1;
                intervalStart = -1;
            }
        }

        if (intervalStart != -1) {
            res.push_back({intervalStart, have});
        }

        return res;
    }
};
}

using Solution = method1::Solution;
