// LeetCode 3453 · 分割正方形 I / Separate Squares I · Medium
// 配套笔记  ../LT_3453_二分查找_分割正方形_I.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,1],[2,2,1]]] → 1.0
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #617
// https://leetcode.cn/problems/separate-squares-i/
// 二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 要用水平线把正方形总面积二等分。面积随切割线高度单调增加，总面积 $≤ 10^{12}$，坐标很大，离散枚举高度不可行。 实数域上的单调性适合二分。判定函数计算直线 $y=y_1$ 以下被切到的面积是否已达一半。 对每个正方形，若底边低于 $y_1$，贡献边长乘以切入深度（不超过边长）。二分至误差 $10^{-5}$，返回右端。 根据题意，我们需要找到一个水平线，使得该线以上正方形的总面积等于该线以下正方形的总面积。由于随着 $y$ 坐标的增加，线以下的面积会增加，线以上的面积会减少，因此我们可以使用二分查找来找到这个水平线的 $y$ 坐标。 我们定义二分查找的左边界 $l = 0$，右边界 $r = max(y_i + l_i)$，即所有正方形的最高点。然后我们计算中间点 $mid = (l + r) / 2$，并计算该水平线以下的面积。如果该面积大于等于总面积的一半，则说明我们需要向下移动右边界 $r$，否则向上移动左边界 $l$。
// 时间复杂度 O(n log(M × U))，空间复杂度 O(1)。其中 n 是正方形的数量，而 M = 10^5, U = max(y_i + l_i)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>>* squares;
    double s;

    bool check(double y1) {
        double t = 0.0;
        for (const auto& a : *squares) {
            int y = a[1];
            int l = a[2];
            if (y < y1) {
                t += (double) l * min(y1 - y, (double) l);
            }
        }
        return t >= s / 2.0;
    }

    double separateSquares(vector<vector<int>>& squares) {
        this->squares = &squares;
        s = 0.0;
        double l = 0.0;
        double r = 0.0;
        for (const auto& a : squares) {
            s += (double) a[2] * a[2];
            // 1. r 是滚动维护的历史最大值。新候选 (double) a[1] + a[2] 不能改进时保留原值。
            r = max(r, (double) a[1] + a[2]);
        }
        const double eps = 1e-5;
        while (r - l > eps) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            double mid = (l + r) / 2.0;
            if (check(mid)) {
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                l = mid;
            }
        }
        return r;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
namespace method2 {
class Solution {
 public:
  double separateSquares(vector<vector<int>>& squares) {
    const double halfArea = accumulate(squares.begin(), squares.end(), 0.0,
                                       [](double sum, vector<int>& square) {
      return sum + static_cast<long>(square[2]) * square[2];
    }) / 2;
    vector<tuple<int, bool, int>> events;

    for (const vector<int>& square : squares) {
      const int y = square[1];
      const int l = square[2];
      events.push_back({y, true, l});       // start of square
      events.push_back({y + l, false, l});  // end of square
    }

    // 先使 events 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(events);

    double area = 0;
    int width = 0;
    int prevY = 0;

    for (const auto& [y, isStart, l] : events) {
      double areaGain = width * static_cast<long>(y - prevY);
      if (area + areaGain >= halfArea)
        return prevY + (halfArea - area) / width;
      area += areaGain;
      width += isStart ? l : -l;
      prevY = y;
    }

    throw;
  }
};
}

// 解法 3 · 排序, line sweep
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/separate-squares-i.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// sort, line sweep
class Solution {
public:
    double separateSquares(vector<vector<int>>& squares) {
        vector<tuple<int, int, int>> events;
        for (const auto& s : squares) {
            events.emplace_back(s[1]       , +1, s[2]);
            events.emplace_back(s[1] + s[2], -1, s[2]);
        }
        sort(begin(events), end(events), [](const auto& a, const auto& b) {
            return get<0>(a) < get<0>(b);
        });
        double total = 0, curr = 0;
        int prev = get<0>(events[0]);
        for (const auto& [y, v, l] : events) {
            if (y != prev) {
                total += (y - prev) * curr;
                prev = y;
            }
            curr += l * v;
        }
        const double expect = total / 2.0;
        total = 0, curr = 0;
        prev = get<0>(events[0]);
        for (const auto& [y, v, l] : events) {
            if (y != prev) {
                if (total + (y - prev) * curr >= expect) {
                    break;
                }
                total += (y - prev) * curr;
                prev = y;
            }
            curr += l * v;
        }
        return prev + (expect - total) / curr; 
    }
};
}

using Solution = method1::Solution;
