// LeetCode 759 · 员工空闲时间 / Employee Free Time · Hard
// 配套笔记  ../LT_0759_区间与扫描线_员工空闲时间.md
// 所有员工忙碌区间合并后找有限空隙。
// 手算样例 1（参数列表 → 参考结果）  [[[[1,2],[5,6]],[[1,3]],[[4,10]]]] → [[3,4]]
// 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
// 12_区间与扫描线 / 02_调度与资源占用 · 全局 #476
// https://leetcode.cn/problems/employee-free-time/
// 区间合并
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 区间合并
// 求所有员工都空闲的交集空隙。每人的区间已各自有序，但跨人之后整体并不有序。人数与区间总数有限，全部摊平再处理即可。 全体都忙的时段是所有忙区间的并。并集之间的空隙即所有人都空闲的时间。 按起点排序后做一次区间合并，再取相邻合并段之间 $[a.end,b.start)$。 我们可以将所有员工的工作时间区间合并成一个列表，然后对该列表进行排序并合并重叠的区间。最后，遍历合并后的区间列表，找出相邻区间之间的空闲时间段。
// 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为员工数量和每个员工的工作时间区间数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
namespace method1 {
/*
// Definition for an Interval.
class Interval {
public:
    int start;
    int end;

    Interval() {}

    Interval(int _start, int _end) {
        start = _start;
        end = _end;
    }
};
*/

class Solution {
public:
    vector<Interval> employeeFreeTime(vector<vector<Interval>> schedule) {
        vector<Interval> intervals;
        for (auto& e : schedule) {
            intervals.insert(intervals.end(), e.begin(), e.end());
        }

        sort(intervals.begin(), intervals.end(), [](const Interval& a, const Interval& b) {
            if (a.start == b.start) return a.end < b.end;
            return a.start < b.start;
        });

        vector<Interval> merged;
        merged.push_back(intervals[0]);
        for (int i = 1; i < intervals.size(); ++i) {
            auto& last = merged.back();
            auto& cur = intervals[i];
            if (last.end < cur.start) {
                merged.push_back(cur);
            } else {
                last.end = max(last.end, cur.end);
            }
        }

        vector<Interval> ans;
        for (int i = 1; i < merged.size(); ++i) {
            auto& a = merged[i - 1];
            auto& b = merged[i];
            ans.emplace_back(a.end, b.start);
        }

        return ans;
    }
};
}

// 解法 2 · 堆
// 时间 O(m * logn), m is the number of schedule, n is the number of employees, m >= n，辅助 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/employee-free-time.cpp
namespace method2 {
// Time:  O(m * logn), m is the number of schedule, n is the number of employees, m >= n
// Space: O(n)

/**
 * Definition for an interval.
 * struct Interval {
 *     int start;
 *     int end;
 *     Interval() : start(0), end(0) {}
 *     Interval(int s, int e) : start(s), end(e) {}
 * };
 */
class Solution {
public:
    vector<Interval> employeeFreeTime(vector<vector<Interval>>& schedule) {
        vector<Interval> result;
        using P = pair<int, pair<int, int>>;
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<P, vector<P>, greater<P>> min_heap;
        for (int i = 0; i < schedule.size(); ++i) {
            min_heap.emplace(schedule[i][0].start, make_pair(i, 0));
        }
        int last_end = -1;
        while (!min_heap.empty()) {
            int t;
            pair<int, int> p;
            tie(t, p) = min_heap.top(); min_heap.pop();
            if (0 <= last_end && last_end < t) {
                result.emplace_back(last_end, t);
            }
            // 2. last_end 是滚动维护的历史最大值。新候选 schedule[p.first][p.second].end 不能改进时保留原值。
            last_end = max(last_end, schedule[p.first][p.second].end);
            if (p.second + 1 < schedule[p.first].size()) {
                min_heap.emplace(schedule[p.first][p.second + 1].start, make_pair(p.first, p.second + 1));
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
