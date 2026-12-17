// LeetCode 835 · 图像重叠 / Image Overlap · Medium
// 配套笔记  ../LT_0835_矩阵与模拟_图像重叠.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,0],[0,1,0]],[[0,0,0],[0,1,1],[0,0,1]]] → 3
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #610
// https://leetcode.cn/problems/image-overlap/
// 枚举、暴力枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 将 $img1$ 平移后与 $img2$ 重叠的 $1$ 的个数取最大。 $n≤ 30$，枚举平移量再逐格比较可行，但可改为只枚举两图中 $1$ 的点对。 一对 $1$ 决定一个平移向量，用计数器统计每个向量出现次数，最大值即最大重叠。全零时计数器为空，返回 $0$。 我们可以枚举 $img1$ 和 $img2$ 的每个 $1$ 的位置，分别记为 $(i, j)$ 和 $(h, k)$。然后我们计算得到偏移量 $(i - h, j - k)$，记为 $(dx, dy)$，用哈希表 $cnt$ 记录每个偏移量出现的次数。最后我们遍历哈希表 $cnt$，找到出现次数最多的偏移量，即为答案。
// 时间复杂度 O(n^4)，空间复杂度 O(n^2)。其中 n 是 img1 的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
namespace method1 {
class Solution {
public:
    int largestOverlap(vector<vector<int>>& img1, vector<vector<int>>& img2) {
        int n = img1.size();
        map<pair<int, int>, int> cnt;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (img1[i][j]) {
                    for (int h = 0; h < n; ++h) {
                        for (int k = 0; k < n; ++k) {
                            if (img2[h][k]) {
                                // ans 是滚动维护的历史最大值。新候选 ++cnt[{i - h, j - k}] 不能改进时保留原值。
                                ans = max(ans, ++cnt[{i - h, j - k}]);
                            }
                        }
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 暴力枚举
// 为方便描述，把 $img_1$ 简记为 $A$，把 $img_2$ 简记为 $B$。 如果把 $A$ 向下移动 $x$ 个单位，向右移动 $y$ 个单位（向上/向左则 $x,y$ 为负），那么 $A_{i,j}$ 对应着 $B_{i+x,\,j+y}$。例如，把 $A$ 向下移动 $1$ 个单位，向右移动 $1$ 个单位，那么 $A_{0,0}$ 对应 $B_{1,1}$。
// 时间复杂度：O(n^4)，其中 n 是 img_i 的行数和列数。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
namespace method2 {
class Solution {
public:
    int largestOverlap(vector<vector<int>>& img1, vector<vector<int>>& img2) {
        int n = img1.size();
        int ans = 0;
        for (int dx = 1 - n; dx < n; dx++) {
            for (int dy = 1 - n; dy < n; dy++) {
                int cnt1 = 0;
                for (int i = max(-dx, 0); i < min(n - dx, n); i++) {
                    for (int j = max(-dy, 0); j < min(n - dy, n); j++) {
                        // 两个数都是 1，才能让 cnt1 增加 1
                        cnt1 += img1[i][j] * img2[i + dx][j + dy];
                    }
                }
                // ans 是滚动维护的历史最大值。新候选 cnt1 不能改进时保留原值。
                ans = max(ans, cnt1);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希计数
// 时间 O(n^4)，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/835.%20Image%20Overlap
namespace method3 {
class Solution {
 public:
  int largestOverlap(vector<vector<int>>& img1, vector<vector<int>>& img2) {
    constexpr int kMagic = 100;
    const int n = img1.size();
    int ans = 0;
    vector<pair<int, int>> ones1;
    vector<pair<int, int>> ones2;
    unordered_map<int, int> offsetCount;

    for (int i = 0; i < n; ++i)
      for (int j = 0; j < n; ++j) {
        if (img1[i][j] == 1)
          ones1.emplace_back(i, j);
        if (img2[i][j] == 1)
          ones2.emplace_back(i, j);
      }

    for (const auto& [ax, ay] : ones1)
      for (const auto& [bx, by] : ones2)
        ++offsetCount[(ax - bx) * kMagic + (ay - by)];

    for (const auto& [_, count] : offsetCount)
      // ans 是滚动维护的历史最大值。新候选 count 不能改进时保留原值。
      ans = max(ans, count);

    return ans;
  }
};
}

using Solution = method1::Solution;
