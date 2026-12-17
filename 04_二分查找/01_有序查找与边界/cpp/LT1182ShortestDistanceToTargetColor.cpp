// LeetCode 1182 · 与目标颜色间的最短距离 / Shortest Distance to Target Color · Medium
// 配套笔记  ../LT_1182_二分查找_与目标颜色间的最短距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,1,3,2,2,3,3],[[1,3],[2,2],[6,1]]] → [3,0,3]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1789
// https://leetcode.cn/problems/shortest-distance-to-target-color/
// 预处理
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1182.Shortest%20Distance%20to%20Target%20Color/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理
// 每次查询若从 $i$ 向两侧找颜色 $c$，总时间与查询次数、数组长度之积成正比。颜色只有三种，可预处理每个位置左侧、右侧最近的 $1/2/3$ 下标，查询时取两侧距离的较小值；哨兵 $\pm\infty$ 使缺失颜色自然大于 $n$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 colors 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1182.Shortest%20Distance%20to%20Target%20Color/README.md
namespace method1 {
class Solution {
public:
    vector<int> shortestDistanceColor(vector<int>& colors, vector<vector<int>>& queries) {
        int n = colors.size();
        int right[n + 1][3];
        const int inf = 1 << 30;
        fill(right[n], right[n] + 3, inf);
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j < 3; ++j) {
                right[i][j] = right[i + 1][j];
            }
            right[i][colors[i] - 1] = i;
        }
        int left[n + 1][3];
        fill(left[0], left[0] + 3, -inf);
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 3; ++j) {
                left[i][j] = left[i - 1][j];
            }
            left[i][colors[i - 1] - 1] = i - 1;
        }
        vector<int> ans;
        for (auto& q : queries) {
            int i = q[0], c = q[1] - 1;
            int d = min(i - left[i + 1][c], right[i][c] - i);
            ans.push_back(d > n ? -1 : d);
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(n)，空间
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1182.%20Shortest%20Distance%20to%20Target%20Color
namespace method2 {
class Solution {
 public:
  vector<int> shortestDistanceColor(vector<int>& colors,
                                    vector<vector<int>>& queries) {
    constexpr int kNumColor = 3;
    const int n = colors.size();
    vector<int> ans;
    // left[i][c] := the closest index of color c in index i to the left
    vector<vector<int>> left(n, vector<int>(kNumColor + 1));
    // right[i][c] := the closest index of color c in index i to the right
    vector<vector<int>> right(n, vector<int>(kNumColor + 1));

    vector<int> colorToClosestIndex{0, -1, -1, -1};  // 0-indexed, -1 := N/A
    for (int i = 0; i < n; ++i) {
      colorToClosestIndex[colors[i]] = i;
      for (int c = 1; c <= kNumColor; ++c)
        left[i][c] = colorToClosestIndex[c];
    }

    colorToClosestIndex = {0, -1, -1, -1};  // Reset.
    for (int i = n - 1; i >= 0; --i) {
      colorToClosestIndex[colors[i]] = i;
      for (int c = 1; c <= kNumColor; ++c)
        right[i][c] = colorToClosestIndex[c];
    }

    for (const vector<int>& query : queries) {
      const int i = query[0];
      const int c = query[1];
      const int leftDist = left[i][c] == -1 ? INT_MAX : i - left[i][c];
      const int rightDist = right[i][c] == -1 ? INT_MAX : right[i][c] - i;
      const int minDist = min(leftDist, rightDist);
      ans.push_back(minDist == INT_MAX ? -1 : minDist);
    }

    return ans;
  }
};
}


using Solution = method1::Solution;
