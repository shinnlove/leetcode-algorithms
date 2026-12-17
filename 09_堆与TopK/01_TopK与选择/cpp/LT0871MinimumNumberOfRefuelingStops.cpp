// LeetCode 871 · 最低加油次数 / Minimum Number of Refueling Stops · Hard
// 配套笔记  ../LT_0871_堆与TopK_最低加油次数.md
// 手算样例 1（参数列表 → 参考结果）  [1,1,[]] → 0
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1094
// https://leetcode.cn/problems/minimum-number-of-refueling-stops/
// 贪心 + 优先队列（大根堆）、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（大根堆）
// 在加油站选择加油使到达终点的次数最少。 $target$ 很大而站数 $≤ 500$，枚举加油子集可行但偏慢。关键是：走到下一站时若油不够，应补加「已经路过且油量最大」的站。 按位置扫描，把经过的油量放入大根堆；油箱为负就从堆中取出最大油量。堆空仍为负则不可达。终点当作最后一个站。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示加油站的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md
namespace method1 {
class Solution {
public:
    int minRefuelStops(int target, int startFuel, vector<vector<int>>& stations) {
        // 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> pq;
        stations.push_back({target, 0});
        int ans = 0, pre = 0;
        for (const auto& station : stations) {
            int pos = station[0], fuel = station[1];
            int dist = pos - pre;
            startFuel -= dist;
            while (startFuel < 0 && !pq.empty()) {
                startFuel += pq.top();
                pq.pop();
                ++ans;
            }
            if (startFuel < 0) {
                return -1;
            }
            pq.push(fuel);
            pre = pos;
        }
        return ans;
    }
};
}

// 解法 2 · 堆
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops
namespace method2 {
class Solution {
 public:
  int minRefuelStops(int target, int startFuel, vector<vector<int>>& stations) {
    // dp[i] := the farthest position we can reach with i refuels
    vector<long> dp(stations.size() + 1);
    dp[0] = startFuel;

    for (int i = 0; i < stations.size(); ++i)
      for (int j = i + 1; j > 0; --j)
        if (dp[j - 1] >= stations[i][0])
          // 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
          dp[j] = max(dp[j], dp[j - 1] + stations[i][1]);

    for (int i = 0; i < dp.size(); ++i)
      if (dp[i] >= target)
        return i;

    return -1;
  }
};
}

using Solution = method1::Solution;
