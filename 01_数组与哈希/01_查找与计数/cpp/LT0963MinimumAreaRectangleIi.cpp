// LeetCode 963 · 最小面积矩形 II / Minimum Area Rectangle II · Medium
// 配套笔记  ../LT_0963_数组与哈希_最小面积矩形_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[1,0],[0,1]]] → 2.0
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1633
// https://leetcode.cn/problems/minimum-area-rectangle-ii/
// 哈希表 + 枚举、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 求任意方向矩形的最小面积， $n≤ 50$，枚举三个顶点即可。以 $p_1$ 为直角顶点时，第四个顶点由两条边的向量和确定。 打包键 $x × 40001 + y$ 在坐标越出 $[0, 4 × 10^4]$ 后会与范围内的点重合，两条边的平方和也会超过 $2^{31}-1$。 坐标落在这个正方形内时键是唯一的，平方和放进 64 位整数才不会回绕。 因此第四点要同时落在范围内且键已存在，再用 64 位整数累加两条边的平方，最后开方得到面积。
// 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
namespace method1 {
class Solution {
public:
    double minAreaFreeRect(vector<vector<int>>& points) {
        auto f = [](int x, int y) {
            return x * 40001 + y;
        };
        int n = points.size();
        unordered_set<int> s;
        for (auto& p : points) {
            s.insert(f(p[0], p[1]));
        }
        double ans = 1e20;
        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < n; ++j) {
                if (j != i) {
                    int x2 = points[j][0], y2 = points[j][1];
                    for (int k = j + 1; k < n; ++k) {
                        if (k != i) {
                            int x3 = points[k][0], y3 = points[k][1];
                            int x4 = x2 - x1 + x3, y4 = y2 - y1 + y3;
                            if (x4 >= 0 && x4 <= 40000 && y4 >= 0 && y4 <= 40000 && s.count(f(x4, y4))) {
                                if ((x2 - x1) * (x3 - x1) + (y2 - y1) * (y3 - y1) == 0) {
                                    long long ww = (long long) (x2 - x1) * (x2 - x1) + (long long) (y2 - y1) * (y2 - y1);
                                    long long hh = (long long) (x3 - x1) * (x3 - x1) + (long long) (y3 - y1) * (y3 - y1);
                                    // ans 是滚动维护的历史最小值。新候选 sqrt(ww * hh) 不能改进时保留原值。
                                    ans = min(ans, sqrt(ww * hh));
                                }
                            }
                        }
                    }
                }
            }
        }
        return ans == 1e20 ? 0 : ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n^6)，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
namespace method2 {
class Solution {
 public:
  double minAreaFreeRect(vector<vector<int>>& points) {
    long ans = LONG_MAX;
    // For each A, B pair points, {hash(A, B): (ax, ay, bx, by)}.
    unordered_map<int, vector<tuple<int, int, int, int>>> centerToPoints;

    for (const vector<int>& A : points)
      for (const vector<int>& B : points) {
        const int center = hash(A, B);
        centerToPoints[center].emplace_back(A[0], A[1], B[0], B[1]);
      }

    // For all pair points "that share the same center".
    for (const auto& [_, points] : centerToPoints)
      for (const auto& [ax, ay, bx, by] : points)
        for (const auto& [cx, cy, dx, dy] : points)
          // AC is perpendicular to AD.
          // AC dot AD = (cx - ax, cy - ay) dot (dx - ax, dy - ay) == 0.
          if ((cx - ax) * (dx - ax) + (cy - ay) * (dy - ay) == 0) {
            const long squaredArea =
                dist(ax, ay, cx, cy) * dist(ax, ay, dx, dy);
            if (squaredArea > 0)
              // ans 是滚动维护的历史最小值。新候选 squaredArea 不能改进时保留原值。
              ans = min(ans, squaredArea);
          }

    return ans == LONG_MAX ? 0 : sqrt(ans);
  }

 private:
  int hash(const vector<int>& p, const vector<int>& q) {
    return ((long)(p[0] + q[0]) << 16) + (p[1] + q[1]);
  }

  long dist(int px, int py, int qx, int qy) {
    return (px - qx) * (px - qx) + (py - qy) * (py - qy);
  }
};
}

// 解法 3 · 排序、哈希计数、回溯
// 时间 O(n^2) ~ O(n^3)，空间 O(n^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-area-rectangle-ii.cpp
namespace method3 {
// Time:  O(n^2) ~ O(n^3)
// Space: O(n^2)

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
    
    double minAreaFreeRect(vector<vector<int>>& points) {
        // 1. 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(points.begin(), points.end());
        unordered_map<pair<double, double>, vector<pair<double, double>>, PairHash<double>> lookup;
        for (int i = 0; i < points.size() - 1; ++i) {
            // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < points.size(); ++j) {
                lookup[make_pair(points[i][0] - points[j][0],
                                 points[i][1] - points[j][1])].emplace_back(
                                     (points[i][0] + points[j][0]) / 2,
                                     (points[i][1] + points[j][1]) / 2
                                );
                
            }
        }
        double result = numeric_limits<double>::infinity();
        for (const auto& kvp : lookup) {
            for (int i = 0; i < kvp.second.size() - 1; ++i) {
                for (int j = i + 1; j < kvp.second.size(); ++j) {
                    auto x1 = kvp.first.first;
                    auto y1 = kvp.first.second;
                    auto x2 = kvp.second[i].first - kvp.second[j].first;
                    auto y2 = kvp.second[i].second - kvp.second[j].second;
                    if (x1 * x2 + y1 * y2 == 0.0) {
                        result = min(result, sqrt((x1 * x1 + y1 * y1) *
                                                  (x2 * x2 + y2 * y2)));
                    }
                }
            }
        }
        return result != numeric_limits<double>::infinity() ? result : 0.0;
    }
};
}

using Solution = method1::Solution;
