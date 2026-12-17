// LeetCode 253 · 会议室 II / Meeting Rooms II · Medium
// 配套笔记  ../LT_0253_区间与扫描线_会议室_II.md
// 要同时满足的会议数，用最小堆或事件扫描。
// 手算样例 1（参数列表 → 参考结果）  [[[0,30],[5,10],[15,20]]] → 2
// 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
// 12_区间与扫描线 / 02_调度与资源占用 · 全局 #131
// https://leetcode.cn/problems/meeting-rooms-ii/
// 差分数组、差分（哈希表）、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 所需会议室数等于同一时刻正在进行的会议数的最大值。在开始处 $+1$、结束处 $-1$，前缀和即当前占用。 用差分数组覆盖到最大结束时间，再扫一遍取前缀和的峰值。 我们可以用差分数组来实现。 我们首先找到所有会议的最大结束时间，记为 $m$，然后创建一个长度为 $m + 1$ 的差分数组 $d$，将每个会议的开始时间和结束时间分别加到差分数组的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们计算差分数组的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
// 时间复杂度 O(n + m)，空间复杂度 O(m)。其中 n 和 m 分别为会议数量和最大结束时间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
namespace method1 {
class Solution {
public:
    int minMeetingRooms(vector<vector<int>>& intervals) {
        int m = 0;
        for (const auto& e : intervals) {
            // 1. m 是滚动维护的历史最大值。新候选 e[1] 不能改进时保留原值。
            m = max(m, e[1]);
        }
        vector<int> d(m + 1);
        for (const auto& e : intervals) {
            d[e[0]]++;
            d[e[1]]--;
        }
        int ans = 0, s = 0;
        for (int v : d) {
            // 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v;
            ans = max(ans, s);
        }
        return ans;
    }
};
}

// 解法 2 · 差分（哈希表）
// 结束时间很大时，长度为 $m$ 的数组浪费空间。改用哈希表只在出现过的端点上加减，按键排序后同样求前缀和最大值。 如果题目中的会议时间跨度很大，那么我们可以使用哈希表来代替差分数组。 我们首先创建一个哈希表 $d$，将每个会议的开始时间和结束时间分别加到哈希表的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们将哈希表按照键进行排序，计算哈希表的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为会议数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
namespace method2 {
class Solution {
public:
    int minMeetingRooms(vector<vector<int>>& intervals) {
        map<int, int> d;
        for (const auto& e : intervals) {
            d[e[0]]++;
            d[e[1]]--;
        }
        int ans = 0, s = 0;
        for (auto& [_, v] : d) {
            // 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v;
            ans = max(ans, s);
        }
        return ans;
    }
};
}

// 解法 3 · 排序
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
namespace method3 {
class Solution {
 public:
  int minMeetingRooms(vector<vector<int>>& intervals) {
    // Store the end times of each room.
    priority_queue<int, vector<int>, greater<>> minHeap;

    // 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(intervals);

    for (const vector<int>& interval : intervals) {
      // There's no overlap, so we can reuse the same room.
      if (!minHeap.empty() && interval[0] >= minHeap.top())
        minHeap.pop();
      minHeap.push(interval[1]);
    }

    return minHeap.size();
  }
};
}

using Solution = method1::Solution;
