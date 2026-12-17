// LeetCode 2643 · 一最多的行 / Row With Maximum Ones · Easy
// 配套笔记  ../LT_2643_矩阵与模拟_一最多的行.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → [0,1]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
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
            // 边界自测  令 ans[1] 恰好等于 cnt，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (ans[1] < cnt) {
                ans = {i, cnt};
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(mn)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2643.%20Row%20With%20Maximum%20Ones
namespace method2 {
class Solution {
 public:
  vector<int> rowAndMaximumOnes(vector<vector<int>>& mat) {
    vector<int> ans{0, 0};

    for (int i = 0; i < mat.size(); ++i) {
      const int ones = ranges::count(mat[i], 1);
      // 边界自测  令 ones 恰好等于 ans[1]，不会进入这一分支。若改变比较符号，最小反例是什么？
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
