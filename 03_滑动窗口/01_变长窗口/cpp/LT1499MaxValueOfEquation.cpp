// LeetCode 1499 · 满足不等式的最大值 / Max Value of Equation · Hard
// 配套笔记  ../LT_1499_滑动窗口_满足不等式的最大值.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,0],[5,10],[6,-10]],1] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1916
// https://leetcode.cn/problems/max-value-of-equation/
// 优先队列（大根堆）、单调队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（大根堆）
// $x$ 严格递增， $n≤ 10^5$，枚举点对不可行。 $y_i+y_j+|x_i-x_j|=(y_i-x_i)+(x_j+y_j)$，对当前 $j$ 只需窗口 $x_j-x_i≤ k$ 内最大的 $y_i-x_i$。 堆中存 $(x_i-y_i,x_i)$（最小堆即最大 $y-x$），弹出过期点后与当前 $x+y$ 相加。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
namespace method1 {
class Solution {
public:
    int findMaxValueOfEquation(vector<vector<int>>& points, int k) {
        int ans = -(1 << 30);
        priority_queue<pair<int, int>> pq;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            while (pq.size() && x - pq.top().second > k) {
                pq.pop();
            }
            if (pq.size()) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, x + y + pq.top().first);
            }
            pq.emplace(y - x, x);
        }
        return ans;
    }
};
}

// 解法 2 · 单调队列
// 方法一每次操作 $O(log n)$。窗口内 $y-x$ 的最大值可用单调递减双端队列在摊还 $O(1)$ 内维护：过期弹队首，队尾不优于当前的弹出后再入队。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
namespace method2 {
class Solution {
public:
    int findMaxValueOfEquation(vector<vector<int>>& points, int k) {
        int ans = -(1 << 30);
        deque<pair<int, int>> q;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            while (!q.empty() && x - q.front().first > k) {
                q.pop_front();
            }
            if (!q.empty()) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, x + y + q.front().second - q.front().first);
            }
            while (!q.empty() && y - x >= q.back().second - q.back().first) {
                q.pop_back();
            }
            q.emplace_back(x, y);
        }
        return ans;
    }
};
}

// 解法 3 · 堆
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1499.%20Max%20Value%20of%20Equation
namespace method3 {
class Solution {
 public:
  int findMaxValueOfEquation(vector<vector<int>>& points, int k) {
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MIN;
    deque<pair<int, int>> maxQ;  // (y - x, x) max queue

    for (const vector<int>& point : points) {
      const int x = point[0];
      const int y = point[1];
      // Remove the invalid points, xj - xi > k.
      while (!maxQ.empty() && x - maxQ.front().second > k)
        maxQ.pop_front();
      if (!maxQ.empty())
        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, x + y + maxQ.front().first);
      // Remove the points that contribute less value and have a bigger x.
      while (!maxQ.empty() && y - x >= maxQ.back().first)
        maxQ.pop_back();
      maxQ.emplace_back(y - x, x);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
