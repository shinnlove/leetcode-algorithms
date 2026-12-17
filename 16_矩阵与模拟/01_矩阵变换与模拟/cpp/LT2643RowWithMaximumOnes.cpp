// LeetCode 2643 · 一最多的行 / Row With Maximum Ones · Easy
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1115
// https://leetcode.cn/problems/row-with-maximum-ones/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 矩阵只含 $0/1$，求 $1$ 最多的行（并列取最小行号）。行列至多 $100$，逐行求和并维护当前最优即可，无需预处理。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
namespace method1 {
class Solution {
public:
    vector<int> rowAndMaximumOnes(vector<vector<int>>& mat) {
        vector<int> ans(2);
        for (int i = 0; i < mat.size(); ++i) {
            int cnt = accumulate(mat[i].begin(), mat[i].end(), 0);
            if (ans[1] < cnt) {
                ans = {i, cnt};
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(mn)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2643.%20Row%20With%20Maximum%20Ones
namespace method2 {
class Solution {
 public:
  vector<int> rowAndMaximumOnes(vector<vector<int>>& mat) {
    vector<int> ans{0, 0};

    for (int i = 0; i < mat.size(); ++i) {
      const int ones = ranges::count(mat[i], 1);
      if (ones > ans[1]) {
        ans[0] = i;
        ans[1] = ones;
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
