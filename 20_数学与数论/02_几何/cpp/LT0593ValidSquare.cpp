// LeetCode 593 · 有效的正方形 / Valid Square · Medium
// 配套笔记  ../LT_0593_数学与数论_有效的正方形.md
// 手算样例 1（参数列表 → 参考结果）  [[0,0],[1,1],[1,0],[0,1]] → true
// 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
// 20_数学与数论 / 02_几何 · 全局 #868
// https://leetcode.cn/problems/valid-square/
// 数学、哈希集合、回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 四点能否构成正方形：四边相等且邻边垂直，或等价地任意三点都是等腰直角三角形。枚举排列再判断 quadrilateral 较繁。 对每三个点检查三条边是否满足两边相等且勾股（并排除零边长）。四个三点组都成立则四点构成正方形。用平方距离避免开方。 若任选三个点，都能构成等腰直角三角形，说明是有效的正方形。
// 时间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
namespace method1 {
class Solution {
public:
    bool validSquare(vector<int>& p1, vector<int>& p2, vector<int>& p3, vector<int>& p4) {
        return check(p1, p2, p3) && check(p1, p3, p4) && check(p1, p2, p4) && check(p2, p3, p4);
    }

    bool check(vector<int>& a, vector<int>& b, vector<int>& c) {
        int x1 = a[0], y1 = a[1];
        int x2 = b[0], y2 = b[1];
        int x3 = c[0], y3 = c[1];
        int d1 = (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
        int d2 = (x1 - x3) * (x1 - x3) + (y1 - y3) * (y1 - y3);
        int d3 = (x2 - x3) * (x2 - x3) + (y2 - y3) * (y2 - y3);
        if (d1 == d2 && d1 + d2 == d3 && d1 > 0) return true;
        if (d1 == d3 && d1 + d3 == d2 && d1 > 0) return true;
        if (d2 == d3 && d2 + d3 == d1 && d2 > 0) return true;
        return false;
    }
};
}

// 解法 2 · 哈希集合、回溯
// 时间 O(4^2) = O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
namespace method2 {
class Solution {
 public:
  bool validSquare(vector<int>& p1, vector<int>& p2,  //
                   vector<int>& p3, vector<int>& p4) {
    unordered_set<int> distSet;
    vector<vector<int>> points{p1, p2, p3, p4};

    for (int i = 0; i < 4; ++i)
      // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
      for (int j = i + 1; j < 4; ++j)
        distSet.insert(dist(points[i], points[j]));

    return !distSet.contains(0) && distSet.size() == 2;
  }

 private:
  int dist(vector<int>& p1, vector<int>& p2) {
    return (p1[0] - p2[0]) * (p1[0] - p2[0]) +
           (p1[1] - p2[1]) * (p1[1] - p2[1]);
  }
};
}

using Solution = method1::Solution;
