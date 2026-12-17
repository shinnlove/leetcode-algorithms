// LeetCode 3531 · 统计被覆盖的建筑 / Count Covered Buildings · Medium
// 配套笔记  ../LT_3531_数组与哈希_统计被覆盖的建筑.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[1,2],[2,2],[3,2],[2,1],[2,3]]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1293
// https://leetcode.cn/problems/count-covered-buildings/
// 哈希表 + 排序、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 覆盖条件是同一行左右、同一列上下都有建筑。若对每个点扫描整行整列，在点数较大时偏慢。 按横坐标、纵坐标分组并排序，则 $(x,y)$ 被覆盖当且仅当 $y$ 严格夹在该列最值之间且 $x$ 严格夹在该行最值之间。一次分组加线性检查即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是建筑物的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
namespace method1 {
class Solution {
public:
    int countCoveredBuildings(int n, vector<vector<int>>& buildings) {
        unordered_map<int, vector<int>> g1;
        unordered_map<int, vector<int>> g2;

        for (const auto& building : buildings) {
            int x = building[0], y = building[1];
            g1[x].push_back(y);
            g2[y].push_back(x);
        }

        for (auto& e : g1) {
            sort(e.second.begin(), e.second.end());
        }
        for (auto& e : g2) {
            sort(e.second.begin(), e.second.end());
        }

        int ans = 0;

        for (const auto& building : buildings) {
            int x = building[0], y = building[1];
            const vector<int>& l1 = g1[x];
            const vector<int>& l2 = g2[y];

            if (l2[0] < x && x < l2[l2.size() - 1] && l1[0] < y && y < l1[l1.size() - 1]) {
                ans++;
            }
        }

        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(／buildings／)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
namespace method2 {
class Solution {
 public:
  int countCoveredBuildings(int n, vector<vector<int>>& buildings) {
    int ans = 0;
    vector<int> northernmost(n + 1, INT_MAX);
    vector<int> southernmost(n + 1, 0);
    vector<int> westernmost(n + 1, INT_MAX);
    vector<int> easternmost(n + 1, 0);

    for (const vector<int>& building : buildings) {
      const int x = building[0];
      const int y = building[1];
      northernmost[x] = min(northernmost[x], y);
      southernmost[x] = max(southernmost[x], y);
      westernmost[y] = min(westernmost[y], x);
      easternmost[y] = max(easternmost[y], x);
    }

    for (const vector<int>& building : buildings) {
      const int x = building[0];
      const int y = building[1];
      if (northernmost[x] < y && y < southernmost[x]  //
          && westernmost[y] < x && x < easternmost[y])
        ++ans;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
