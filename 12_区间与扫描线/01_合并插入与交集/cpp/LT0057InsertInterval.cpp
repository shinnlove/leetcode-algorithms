// LeetCode 57 · 插入区间 / Insert Interval · Medium
// 配套笔记  ../LT_0057_区间与扫描线_插入区间.md
// 输入已排序且不重叠，只需处理插入区间相交段。
// 手算样例 1（参数列表 → 参考结果）  [[[1,3],[6,9]],[2,5]] → [[1,5],[6,9]]
// 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
// 12_区间与扫描线 / 01_合并插入与交集 · 全局 #142
// https://leetcode.cn/problems/insert-interval/
// 排序 + 区间合并、一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 区间合并
// 原区间已按左端排好且互不重叠。将 $newInterval$ 并入列表后，即可当作普通的「合并区间」处理： $n ≤ 10^4$，排序加一次扫描的 $O(n log n)$ 可以通过。 这一写法没有用上「已经有序」的条件，但实现最短，把插入化归为已有过程。 我们可以先将新区间 $newInterval$ 加入到区间列表 `intervals` 中，然后按照区间合并的常规方法进行合并。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是区间的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> insert(vector<vector<int>>& intervals, vector<int>& newInterval) {
        intervals.emplace_back(newInterval);
        return merge(intervals);
    }

    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(intervals.begin(), intervals.end());
        vector<vector<int>> ans;
        ans.emplace_back(intervals[0]);
        for (int i = 1; i < intervals.size(); ++i) {
            if (ans.back()[1] < intervals[i][0]) {
                ans.emplace_back(intervals[i]);
            } else {
                ans.back()[1] = max(ans.back()[1], intervals[i][1]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 一次遍历
// 方法一重新排序，没有利用原序列已经有序这一条件，时间多出一个对数因子。 区间已经有序且互不重叠，插入段与原区间的相对位置只有「在左、相交、在右」三类，一次线性扫描即可完成插入与合并，无需再次排序。 我们可以遍历区间列表 `intervals`，记当前区间为 $interval$，对于每个区间有三种情况： - 当前区间在新区间的右侧，即 $newInterval[1] \lt interval[0]$，此时如果新区间还没有被加入，那么将新区间加入到答案中，然后将当前区间加入到答案中。 - 当前区间在新区间的左侧，即 $interval[1] \lt newInterval[0]$，此时将当前区间加入到答案中。 - 否则，说明当前区间与新区间有交集，我们取当前区间的左端点和新区间的左端点的最小值，以及当前区间的右端点和新区间的右端点的最大值，作为新区间的左右端点，然后继续遍历区间列表。 遍历结束，如果新区间还没有被加入，那么将新区间加入到答案中。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是区间的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> insert(vector<vector<int>>& intervals, vector<int>& newInterval) {
        vector<vector<int>> ans;
        int st = newInterval[0], ed = newInterval[1];
        bool insert = false;
        for (auto& interval : intervals) {
            int s = interval[0], e = interval[1];
            if (ed < s) {
                if (!insert) {
                    ans.push_back({st, ed});
                    insert = true;
                }
                ans.push_back(interval);
            } else if (e < st) {
                ans.push_back(interval);
            } else {
                // st 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                st = min(st, s);
                ed = max(ed, e);
            }
        }
        if (!insert) {
            ans.push_back({st, ed});
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
