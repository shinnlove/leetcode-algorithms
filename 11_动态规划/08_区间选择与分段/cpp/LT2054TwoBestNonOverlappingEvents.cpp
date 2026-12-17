// LeetCode 2054 · 两个最好的不重叠活动 / Two Best Non-Overlapping Events · Medium
// 配套笔记  ../LT_2054_动态规划_两个最好的不重叠活动.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[2,4,3]]] → 4
// 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
// 11_动态规划 / 08_区间选择与分段 · 全局 #728
// https://leetcode.cn/problems/two-best-non-overlapping-events/
// 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 至多选两个不相交活动，价值最大。 $n ≤ 10^5$，枚举对会平方。按开始时间排序后，某个活动之后能接的活动构成后缀，其最大价值可预处理。 $f[i]$ 为从 $i$ 起选一个活动的最大价值。枚举第一个活动，二分第一个开始时间大于其结束时间的下标，加上 $f[idx]$（也可只选一个）。 排序加二分， $O(n log n)$。 我们可以讲活动按照开始排序，然后预处理出以每个活动为作为开始的最大价值，即 $f[i]$ 表示从第 $i$ 个活动开始，到最后一个活动结束，选择其中一个活动的最大价值。 然后我们枚举每个活动，对于每个活动，我们使用二分查找找到第一个开始时间大于当前活动结束时间的活动，下标记为 $idx$，那么以当前活动为开始的最大价值就是 $f[idx]$，加上当前活动的价值，即为以当前活动为第一个活动，最终能获得的最大价值。求最大值即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为活动的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
namespace method1 {
class Solution {
public:
    int maxTwoEvents(vector<vector<int>>& events) {
        // 1. 先使 events 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(events);
        int n = events.size();
        // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(n + 1);
        for (int i = n - 1; ~i; --i) {
            // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i + 1], events[i][2]);
        }
        int ans = 0;
        for (const auto& e : events) {
            int v = e[2];
            int left = 0, right = n;
            while (left < right) {
                int mid = (left + right) >> 1;
                if (events[mid][0] > e[1]) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            if (left < n) {
                v += f[left];
            }
            ans = max(ans, v);
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2054.%20Two%20Best%20Non-Overlapping%20Events
namespace method2 {
struct Event {
  int time;
  int value;
  bool isStart;
};

class Solution {
 public:
  int maxTwoEvents(vector<vector<int>>& events) {
    int ans = 0;
    int maxValue = 0;
    vector<Event> evts;

    for (const vector<int>& event : events) {
      const int start = event[0];
      const int end = event[1];
      const int value = event[2];
      evts.emplace_back(start, value, true);
      evts.emplace_back(end + 1, value, false);
    }

    // 1. 直接重排 evts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(evts, ranges::less{}, [](const Event& evt) {
      return pair<int, bool>{evt.time, evt.isStart};
    });

    for (const auto& [_, value, isStart] : evts)
      if (isStart)
        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, value + maxValue);
      else
        // 3. maxValue 是滚动维护的历史最大值。新候选 value 不能改进时保留原值。
        maxValue = max(maxValue, value);

    return ans;
  }
};
}

// 解法 3 · 堆、排序
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-best-non-overlapping-events.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    int maxTwoEvents(vector<vector<int>>& events) {
        sort(begin(events), end(events));
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
        int result = 0, best = 0;
        for (int i = 0; i < size(events); ++i) {
            min_heap.emplace(events[i][1], events[i][2]);
            while (!empty(min_heap) && min_heap.top().first < events[i][0]) {
                best = max(best, min_heap.top().second); min_heap.pop();
            }
            // 2. result 是滚动维护的历史最大值。新候选 best + events[i][2] 不能改进时保留原值。
            result = max(result, best + events[i][2]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
