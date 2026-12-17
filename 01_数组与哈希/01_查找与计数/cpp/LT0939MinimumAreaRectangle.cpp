// LeetCode 939 · 最小面积矩形 / Minimum Area Rectangle · Medium
// 配套笔记  ../LT_0939_数组与哈希_最小面积矩形.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],[1,3],[3,1],[3,3],[2,2]]] → 4
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1289
// https://leetcode.cn/problems/minimum-area-rectangle/
// 哈希表 + 排序 + 枚举、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序 + 枚举
// 轴对齐矩形由两对相同纵坐标撑开。 $n≤ 500$，枚举四个点不可行，枚举同一竖线上的点对则可以。按 $x$ 分组并排序，从左向右扫；对当前竖线上的每一对 $(y_1,y_2)$，若该对曾在更左的竖线出现，即可用两次出现的 $x$ 差计算面积。哈希表记下每对纵坐标最近一次的 $x$。
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 是点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
namespace method1 {
class Solution {
public:
    int minAreaRect(vector<vector<int>>& points) {
        map<int, vector<int>> d;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            d[x].emplace_back(y);
        }
        unordered_map<int, int> pos;
        int ans = 1 << 30;
        for (auto& [x, ys] : d) {
            // 1. 直接重排 ys 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(ys.begin(), ys.end());
            int n = ys.size();
            for (int i = 0; i < n; ++i) {
                int y1 = ys[i];
                // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; ++j) {
                    int y2 = ys[j];
                    int p = y1 * 40001 + y2;
                    if (pos.count(p)) {
                        // 3. ans 是滚动维护的历史最小值。新候选 (x - pos[p]) * (y2 - y1) 不能改进时保留原值。
                        ans = min(ans, (x - pos[p]) * (y2 - y1));
                    }
                    pos[p] = x;
                }
            }
        }
        return ans == 1 << 30 ? 0 : ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
namespace method2 {
class Solution {
 public:
  int minAreaRect(vector<vector<int>>& points) {
    // 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MAX;
    unordered_map<int, unordered_set<int>> xToYs;

    for (const vector<int>& p : points)
      xToYs[p[0]].insert(p[1]);

    for (int i = 1; i < points.size(); ++i)
      for (int j = 0; j < i; ++j) {
        const vector<int>& p = points[i];
        const vector<int>& q = points[j];
        if (p[0] == q[0] || p[1] == q[1])
          continue;
        if (xToYs[p[0]].contains(q[1]) && xToYs[q[0]].contains(p[1]))
          ans = min(ans, abs(p[0] - q[0]) * abs(p[1] - q[1]));
      }

    return ans == INT_MAX ? 0 : ans;
  }
};
}

// 解法 3 · 排序、哈希计数、哈希集合
// 时间 O(n^1.5) on average，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-area-rectangle.cpp
namespace method3 {
// Time:  O(n^1.5) on average
//        O(n^2) on worst
// Space: O(n)

class Solution {
public:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };
    
    int minAreaRect(vector<vector<int>>& points) {
        unordered_set<int> x_set, y_set;
        for (const auto& point : points) {
            x_set.emplace(point[0]);
            y_set.emplace(point[1]);
        }
        map<int, vector<int>> p;
        if (x_set.size() > y_set.size()) {
            for (const auto& point : points) {
                p[point[0]].emplace_back(point[1]);
            }
        } else {
            for (const auto& point : points) {
                p[point[1]].emplace_back(point[0]);
            }
        }

        unordered_map<pair<int, int>, int, PairHash<int>> lookup;
        int result = numeric_limits<int>::max();
        for (const auto& kvp : p) {
            auto x = kvp.first;
            sort(p[x].begin(), p[x].end());
            for (int j = 0; j < p[x].size(); ++j) {
                for (int i = 0; i < j; ++i) {
                    int y1 = p[x][i], y2 = p[x][j];
                    if (lookup.count(make_pair(y1, y2))) {
                        result = min(result, (x - lookup[make_pair(y1, y2)]) * abs(y2 - y1));
                    }
                    lookup[make_pair(y1, y2)] = x;
                }
            }
        }
        return result != numeric_limits<int>::max() ? result : 0;
    }
};
}

using Solution = method1::Solution;
