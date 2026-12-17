// LeetCode 218 · 天际线问题 / The Skyline Problem · Hard
// 配套笔记  ../LT_0218_高级查询数据结构_天际线问题.md
// 扫描横坐标事件，维护当前活动建筑最高高度。
// 手算样例 2（参数列表 → 参考结果）  [[[0,2,3],[2,5,3]]] → [[0,3],[5,0]]
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #446
// https://leetcode.cn/problems/the-skyline-problem/
// Merge 排序
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Merge 排序
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
namespace method1 {
class Solution {
 public:
  vector<vector<int>> getSkyline(const vector<vector<int>>& buildings) {
    const int n = buildings.size();
    if (n == 0)
      return {};
    if (n == 1) {
      const int left = buildings[0][0];
      const int right = buildings[0][1];
      const int height = buildings[0][2];
      return {{left, height}, {right, 0}};
    }

    const vector<vector<int>> left =
        getSkyline({buildings.begin(), buildings.begin() + n / 2});
    const vector<vector<int>> right =
        getSkyline({buildings.begin() + n / 2, buildings.end()});
    return merge(left, right);
  }

 private:
  vector<vector<int>> merge(const vector<vector<int>>& left,
                            const vector<vector<int>>& right) {
    vector<vector<int>> ans;
    int i = 0;  // left's index
    int j = 0;  // right's index
    int leftY = 0;
    int rightY = 0;

    while (i < left.size() && j < right.size())
      // Choose the point with the smaller x.
      if (left[i][0] < right[j][0]) {
        leftY = left[i][1];  // Update the ongoing `leftY`.
        addPoint(ans, left[i][0], max(left[i++][1], rightY));
      } else {
        rightY = right[j][1];  // Update the ongoing `rightY`.
        addPoint(ans, right[j][0], max(right[j++][1], leftY));
      }

    // 边界自测  令 i 恰好等于 left.size()，不会进入循环体。若改变比较符号，最小反例是什么？
    while (i < left.size())
      addPoint(ans, left[i][0], left[i++][1]);

    while (j < right.size())
      addPoint(ans, right[j][0], right[j++][1]);

    return ans;
  }

  void addPoint(vector<vector<int>>& ans, int x, int y) {
    if (!ans.empty() && ans.back()[0] == x) {
      ans.back()[1] = y;
      return;
    }
    if (!ans.empty() && ans.back()[1] == y)
      return;
    ans.push_back({x, y});
  }
};
}

// 解法 2 · 扫描线+优先队列
// 建筑互相遮挡，按每个横坐标比较全部高度不可行。轮廓只在左右边界处可能变化，可将这些竖线作为扫描事件。 按横坐标排序后扫描，用优先队列维护当前仍覆盖该线的最高建筑；高度变化处输出关键点，相邻同高则合并。
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0218.The%20Skyline%20Problem/README.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> getSkyline(vector<vector<int>>& buildings) {
        vector<int> lines;
        for (auto& v : buildings) {
            lines.push_back(v[0]);
            lines.push_back(v[1]);
        }
        // 直接重排 lines 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(lines.begin(), lines.end());
        priority_queue<pair<int, int>> pq;
        vector<vector<int>> skys;
        int city = 0, n = buildings.size();
        for (int line : lines) {
            while (city < n && buildings[city][0] <= line && buildings[city][1] > line) {
                pq.emplace(buildings[city][2], buildings[city][1]);
                ++city;
            }
            while (!pq.empty() && pq.top().second <= line) {
                pq.pop();
            }
            int high = pq.empty() ? 0 : pq.top().first;
            if (!skys.empty() && skys.back()[1] == high) {
                continue;
            }
            skys.push_back({line, high});
        }
        return skys;
    }
};
}

using Solution = method1::Solution;
