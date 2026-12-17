// LeetCode 1229 · 安排会议日程 / Meeting Scheduler · Medium
// 配套笔记  ../LT_1229_区间与扫描线_安排会议日程.md
// 手算样例 1（参数列表 → 参考结果）  [[[10,50],[60,120],[140,210]],[[0,15],[60,70]],8] → [60,68]
// 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
// 12_区间与扫描线 / 02_调度与资源占用 · 全局 #738
// https://leetcode.cn/problems/meeting-scheduler/
// 排序 + 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 双指针
// 两人各有最多 $10^4$ 段空闲，两两求交为 $O(mn)$。各自按起点排序后，交集只可能发生在当前两段之间：交区间为起点取大、终点取小。 若长度达到 $duration$，取最早的一段即可。否则结束较早的一段不可能再与对方更靠后的段产生更早的可行交，对应指针前进。 排序保证候选按时间推进，双指针每次丢弃已无前途的一段，总比较次数线性。 我们可以将两个人的空闲时间分别排序，然后使用双指针遍历两个数组，找到两个人的空闲时间段的交集，如果交集的长度大于等于 $duration$，则返回交集的起始时间和起始时间加上 $duration$。否则，如果第一个人的空闲时间段的结束时间小于第二个人的空闲时间段的结束时间，我们就移动第一个人的指针，否则移动第二个人的指针。继续遍历，直到找到满足条件的时间段或者遍历结束。
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。其中 m 和 n 分别为两个数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
namespace method1 {
class Solution {
public:
    vector<int> minAvailableDuration(vector<vector<int>>& slots1, vector<vector<int>>& slots2, int duration) {
        // 先把 slots1 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(slots1.begin(), slots1.end());
        sort(slots2.begin(), slots2.end());
        int m = slots1.size(), n = slots2.size();
        int i = 0, j = 0;
        while (i < m && j < n) {
            int start = max(slots1[i][0], slots2[j][0]);
            int end = min(slots1[i][1], slots2[j][1]);
            if (end - start >= duration) {
                return {start, start + duration};
            }
            if (slots1[i][1] < slots2[j][1]) {
                ++i;
            } else {
                ++j;
            }
        }
        return {};
    }
};
}

// 解法 2 · 堆
// 时间 O(n) ~ O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/meeting-scheduler.cpp
namespace method2 {
// Time:  O(n) ~ O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<int> minAvailableDuration(vector<vector<int>>& slots1, vector<vector<int>>& slots2, int duration) {
        vector<pair<int, int>> min_heap;
        for (const auto& slot : slots1) {
            if (slot[1] - slot[0] >= duration) {
                min_heap.emplace_back(slot[0], slot[1]);
            }
        }
        for (const auto& slot : slots2) {
            if (slot[1] - slot[0] >= duration) {
                min_heap.emplace_back(slot[0], slot[1]);
            }
        }
        make_heap(min_heap.begin(), min_heap.end(), greater<>());  // Time: O(n)
        while (min_heap.size() > 1) {
            pop_heap(min_heap.begin(), min_heap.end(), greater<>());  // Time: O(logn)
            const auto left = min_heap.back();
            min_heap.pop_back();
            pop_heap(min_heap.begin(), min_heap.end(), greater<>());
            const auto right = min_heap.back();
            min_heap.pop_back();
            min_heap.emplace_back(right);
            push_heap(min_heap.begin(), min_heap.end(), greater<>());
            if (left.second - right.first >= duration) {
                return {right.first, right.first + duration};
            }
        }
        return {};
    }
};
}

// 解法 3 · 堆、排序
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/meeting-scheduler.cpp
namespace method3 {
class Solution {
public:
    vector<int> minAvailableDuration(vector<vector<int>>& slots1, vector<vector<int>>& slots2, int duration) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
        for (const auto& slot : slots1) {
            if (slot[1] - slot[0] >= duration) {
                min_heap.emplace(slot[0], slot[1]);
            }
        }
        for (const auto& slot : slots2) {
            if (slot[1] - slot[0] >= duration) {
                min_heap.emplace(slot[0], slot[1]);
            }
        }
        while (min_heap.size() > 1) {
            const auto left = min_heap.top();
            min_heap.pop();
            const auto right = min_heap.top();
            if (left.second - right.first >= duration) {
                return {right.first, right.first + duration};
            }
        }
        return {};
    }
};
}

using Solution = method1::Solution;
