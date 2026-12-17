// LeetCode 252 · 会议室 / Meeting Rooms · Easy
// 配套笔记  ../LT_0252_区间与扫描线_会议室.md
// 只判断是否有时间冲突。
// 手算样例 1（参数列表 → 参考结果）  [[[0,30],[5,10],[15,20]]] → false
// 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
// 12_区间与扫描线 / 02_调度与资源占用 · 全局 #283
// https://leetcode.cn/problems/meeting-rooms/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0252.Meeting%20Rooms/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 一人无法同时参加两场重叠会议。按开始时间排序后，只需检查相邻会议是否满足前一场结束不晚于后一场开始。 我们将会议按照开始时间进行排序，然后遍历排序后的会议，如果当前会议的开始时间小于前一个会议的结束时间，则说明两个会议有重叠，返回 $false$，否则继续遍历。 如果遍历结束都没有发现重叠的会议，则返回 $true$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为会议数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0252.Meeting%20Rooms/README.md
namespace method1 {
class Solution {
public:
    bool canAttendMeetings(vector<vector<int>>& intervals) {
        // 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(intervals, [](const auto& a, const auto& b) {
            return a[0] < b[0];
        });
        for (int i = 1; i < intervals.size(); ++i) {
            if (intervals[i - 1][1] > intervals[i][0]) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
