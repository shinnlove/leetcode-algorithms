// LeetCode 302 · 包含全部黑色像素的最小矩形 / Smallest Rectangle Enclosing Black Pixels · Hard
// 配套笔记  ../LT_0302_二分查找_包含全部黑色像素的最小矩形.md
// 手算样例 1（参数列表 → 参考结果）  [[["0","0","1","0"],["0","1","1","0"],["0","1","0","0"]],0,2] → 6
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1882
// https://leetcode.cn/problems/smallest-rectangle-enclosing-black-pixels/
// 题解实现、广度优先搜索、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找与位运算
// 黑色像素构成一个轴对齐矩形，求包围它的最小面积。从给定黑点出发四向搜索或整图扫描均可，但 $m,n$ 较大时线性扫遍所有格子偏慢。 注意到，某一行（列）是否含黑像素关于行号（列号）呈「先无后有」或「先有后无」的单调性，且已知一点 $(x,y)$ 必在矩形内。为此对上、下、左、右四条边界分别二分：判断中位行/列是否出现 `'1'`，即可把边界收到 $O((m+n) log(mn))$ 量级，面积为高乘宽。
// 行列各做二分，每次扫描正交方向。时间 O(m log(n+1)+n log(m+1))，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
namespace method1 {
class Solution {
public:
    int minArea(vector<vector<char>>& image, int x, int y) {
        int m = image.size(), n = image[0].size();
        int left = 0, right = x;
        while (left < right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) >> 1;
            int c = 0;
            while (c < n && image[mid][c] == '0') ++c;
            if (c < n)
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            else
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
        }
        int u = left;
        left = x;
        right = m - 1;
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            int c = 0;
            while (c < n && image[mid][c] == '0') ++c;
            if (c < n)
                left = mid;
            else
                right = mid - 1;
        }
        int d = left;
        left = 0;
        right = y;
        while (left < right) {
            int mid = (left + right) >> 1;
            int r = 0;
            while (r < m && image[r][mid] == '0') ++r;
            if (r < m)
                right = mid;
            else
                left = mid + 1;
        }
        int l = left;
        left = y;
        right = n - 1;
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            int r = 0;
            while (r < m && image[r][mid] == '0') ++r;
            if (r < m)
                left = mid;
            else
                right = mid - 1;
        }
        int r = left;
        return (d - u + 1) * (r - l + 1);
    }
};
}

// 解法 2 · 广度优先搜索
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
namespace method2 {
class Solution {
 public:
  int minArea(vector<vector<char>>& image, int x, int y) {
    const int x1 = firstAnyOne(image, 0, x, &rowAllZeros);
    const int x2 = firstAllZeros(image, x + 1, image.size(), &rowAllZeros);
    const int y1 = firstAnyOne(image, 0, y, &colAllZeros);
    const int y2 = firstAllZeros(image, y + 1, image[0].size(), &colAllZeros);
    return (x2 - x1) * (y2 - y1);
  }

 private:
  int firstAnyOne(const vector<vector<char>>& image, int l, int r,
                  function<bool(const vector<vector<char>>&, int)> allZeros) {
    while (l < r) {
      const int m = (l + r) / 2;
      if (allZeros(image, m))
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
      else
        r = m;
    }
    return l;
  }

  int firstAllZeros(const vector<vector<char>>& image, int l, int r,
                    function<bool(const vector<vector<char>>&, int)> allZeros) {
    while (l < r) {
      const int m = (l + r) / 2;
      if (allZeros(image, m))
        r = m;
      else
        l = m + 1;
    }
    return l;
  }

  static bool rowAllZeros(const vector<vector<char>>& image, int rowIndex) {
    return all_of(image[rowIndex].cbegin(), image[rowIndex].cend(),
                  [](int pixel) { return pixel == '0'; });
  }

  static bool colAllZeros(const vector<vector<char>>& image, int colIndex) {
    for (int i = 0; i < image.size(); ++i)
      if (image[i][colIndex] == '1')
        return false;
    return true;
  }
};
}

// 解法 3 · 二分查找
// 时间 O(mlog n + nlog m)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
namespace method3 {
class Solution {
 public:
  int minArea(vector<vector<char>>& image, int x, int y) {
    constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    const int m = image.size();
    const int n = image[0].size();
    vector<int> topLeft{x, y};
    vector<int> bottomRight{x, y};
    queue<pair<int, int>> q{{{x, y}}};
    image[x][y] = '2';  // Mark as visited.

    while (!q.empty()) {
      const auto [i, j] = q.front();
      q.pop();
      for (const auto& [dx, dy] : kDirs) {
        const int r = i + dx;
        const int c = j + dy;
        if (r < 0 || r == m || c < 0 || c == n)
          continue;
        if (image[r][c] != '1')
          continue;
        topLeft[0] = min(topLeft[0], r);
        topLeft[1] = min(topLeft[1], c);
        bottomRight[0] = max(bottomRight[0], r);
        bottomRight[1] = max(bottomRight[1], c);
        q.emplace(r, c);
        image[r][c] = '2';
      }
    }

    const int width = bottomRight[1] - topLeft[1] + 1;
    const int height = bottomRight[0] - topLeft[0] + 1;
    return width * height;
  }
};
}

using Solution = method1::Solution;
