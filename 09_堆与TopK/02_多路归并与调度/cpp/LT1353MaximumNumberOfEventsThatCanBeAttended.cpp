// LeetCode 1353 · 最多可以参加的会议数目 / Maximum Number of Events That Can Be Attended · Medium
// 配套笔记  ../LT_1353_堆与TopK_最多可以参加的会议数目.md
// 按天选最早结束的可参加会议。
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[3,4]]] → 3
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #360
// https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/
// 哈希表 + 贪心 + 优先队列、堆、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 贪心 + 优先队列
// 每天只能参加一场，区间 $[s,e]$ 内任选一天。 $n$ 与天数均可达 $10^5$，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。 我们用一个哈希表 $g$ 记录每个会议的开始和结束时间。键为会议的开始时间，值为一个列表，包含所有在该开始时间开始的会议的结束时间。用两个变量 $l$ 和 $r$ 分别记录会议的最小开始时间和最大结束时间。 对于从小到大每个在 $l$ 到 $r$ 的时间点 $s$，我们需要做以下操作： 1. 从优先队列中移除所有结束时间小于当前时间 $s$ 的会议。 2. 将所有开始时间等于当前时间 $s$ 的会议的结束时间加入优先队列中。 3. 如果优先队列不为空，则取出结束时间最小的会议，累加答案数，并从优先队列中移除该会议。
// 时间复杂度 O(M log n)，空间复杂度 O(n)。其中 M 和 n 分别为会议的最大结束时间和会议的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md
namespace method1 {
class Solution {
public:
    int maxEvents(vector<vector<int>>& events) {
        unordered_map<int, vector<int>> g;
        int l = INT_MAX, r = 0;
        for (auto& event : events) {
            int s = event[0], e = event[1];
            g[s].push_back(e);
            // 1. l 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
            l = min(l, s);
            r = max(r, e);
        }
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> pq;
        int ans = 0;
        for (int s = l; s <= r; ++s) {
            while (!pq.empty() && pq.top() < s) {
                pq.pop();
            }
            for (int e : g[s]) {
                pq.push(e);
            }
            if (!pq.empty()) {
                pq.pop();
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 堆、排序
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended
namespace method2 {
class Solution {
 public:
  int maxEvents(vector<vector<int>>& events) {
    int ans = 0;
    int d = 0;  // the current day
    int i = 0;  // events' index
    // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<int, vector<int>, greater<>> minHeap;

    // 2. 直接重排 events 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(events);

    while (!minHeap.empty() || i < events.size()) {
      // If no events are available to attend today, let time flies to the next
      // available event.
      if (minHeap.empty())
        d = events[i][0];
      // All the events starting from today are newly available.
      while (i < events.size() && events[i][0] == d)
        minHeap.push(events[i++][1]);
      // Greedily attend the event that'll end the earliest since it has higher
      // chance can't be attended in the future.
      minHeap.pop();
      ++ans;
      ++d;
      // Pop the events that can't be attended.
      while (!minHeap.empty() && minHeap.top() < d)
        minHeap.pop();
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
