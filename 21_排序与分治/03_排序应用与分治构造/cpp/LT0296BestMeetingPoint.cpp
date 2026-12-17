// LeetCode 296 · 最佳的碰头地点 / Best Meeting Point · Hard
// 配套笔记  ../LT_0296_排序与分治_最佳的碰头地点.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,0,0,1],[0,0,0,0,0],[0,0,1,0,0]]] → 6
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1051
// https://leetcode.cn/problems/best-meeting-point/
// 排序 + 中位数、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 中位数
// 曼哈顿距离可拆成横坐标差之和与纵坐标差之和。一维上到各点距离之和在中位数处最小。 收集所有 $1$ 的行号（已有序）与列号（再排序），取中位数为碰头点，再累加绝对差。 对于每一行，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的横坐标。 对于每一列，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的纵坐标。 最后，我们计算所有 $1$ 到碰头地点 $(i, j)$ 的曼哈顿距离之和即可。 相似题目： - 462. 最少移动次数使数组元素相等 II - 2448. 使数组相等的最小开销
// 时间复杂度 O(mn log(mn))。最多有 m× n 个 1，排序的时间复杂度为 log(m× n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
namespace method1 {
class Solution {
public:
    int minTotalDistance(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<int> rows;
        vector<int> cols;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j]) {
                    rows.emplace_back(i);
                    cols.emplace_back(j);
                }
            }
        }
        // 1. 直接重排 cols 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(cols.begin(), cols.end());
        int i = rows[rows.size() / 2];
        int j = cols[cols.size() / 2];
        auto f = [](vector<int>& arr, int x) {
            int s = 0;
            for (int v : arr) {
                // 2. 本轮对 s 的贡献是 abs(v - x)。手推时保留累加前后的两个值，检查是否多算了一次。
                s += abs(v - x);
            }
            return s;
        };
        return f(rows, i) + f(cols, j);
    }
};
}

// 解法 2 · 位运算
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
namespace method2 {
class Solution {
 public:
  int minTotalDistance(vector<vector<int>>& grid) {
    const int m = grid.size();
    const int n = grid[0].size();
    vector<int> I;  // i indices s.t. grid[i][j] == 1
    vector<int> J;  // j indices s.t. grid[i][j] == 1

    for (int i = 0; i < m; ++i)
      for (int j = 0; j < n; ++j)
        if (grid[i][j])
          I.push_back(i);

    for (int j = 0; j < n; ++j)
      for (int i = 0; i < m; ++i)
        if (grid[i][j])
          J.push_back(j);

    // sum(i - median(I)) + sum(j - median(J))
    return minTotalDistance(I) + minTotalDistance(J);
  }

 private:
  int minTotalDistance(const vector<int>& grid) {
    int sum = 0;
    int i = 0;
    // 1. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
    int j = grid.size() - 1;
    while (i < j)
      // 2. 本轮对 sum 的贡献是 grid[j--] - grid[i++]。手推时保留累加前后的两个值，检查是否多算了一次。
      sum += grid[j--] - grid[i++];
    return sum;
  }
};
}

// 解法 3 · 选择算法实现
// 时间 O(m * n)，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/best-meeting-point.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m + n)

class Solution {
public:
    int minTotalDistance(vector<vector<int>>& grid) {
        vector<int> x, y;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (grid[i][j]) {
                    x.emplace_back(i);
                    y.emplace_back(j);
                }
            }
        }
        nth_element(x.begin(), x.begin() + x.size() / 2, x.end());
        nth_element(y.begin(), y.begin() + y.size() / 2, y.end());
        const int mid_x = x[x.size() / 2];
        const int mid_y = y[y.size() / 2];
        int sum = 0;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (grid[i][j]) {
                    sum += abs(mid_x - i) + abs(mid_y - j);
                }
            }
        }
        return sum;
    }
};
}

using Solution = method1::Solution;
