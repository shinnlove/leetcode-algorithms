// LeetCode 1975 · 最大方阵和 / Maximum Matrix Sum · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #648
// https://leetcode.cn/problems/maximum-matrix-sum/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 相邻两格可同时变号，等价于把负号在网格上移动。零或偶数个负号可全部消掉；奇数个负号必然剩一个。 答案为绝对值之和，奇数负号时再减去两倍最小绝对值，把负号留在绝对值最小的格子上。 如果矩阵中存在零，或者矩阵中负数的个数为偶数，那么最大和就是矩阵中所有元素的绝对值之和。 否则，说明矩阵中有奇数个负数，最终一定会剩下一个负数，我们选择绝对值最小的数，将其变为负数，这样可以使得最终的和最大。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
namespace method1 {
class Solution {
public:
    long long maxMatrixSum(vector<vector<int>>& matrix) {
        long long s = 0;
        int mi = 1 << 30, cnt = 0;
        for (const auto& row : matrix) {
            for (int x : row) {
                cnt += x < 0 ? 1 : 0;
                int y = abs(x);
                mi = min(mi, y);
                s += y;
            }
        }
        return cnt % 2 == 0 ? s : s - mi * 2;
    }
};
}

// 解法 2 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return absSum - oddNeg * minAbs * 2` 给出了这一版最终取值的位置。
// 时间 O(n^2)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1975.%20Maximum%20Matrix%20Sum
namespace method2 {
class Solution {
 public:
  long long maxMatrixSum(vector<vector<int>>& matrix) {
    long absSum = 0;
    int minAbs = INT_MAX;
    // 0 := even number of negatives
    // 1 := odd number of negatives
    int oddNeg = 0;

    for (const vector<int>& row : matrix)
      for (const int num : row) {
        absSum += abs(num);
        minAbs = min(minAbs, abs(num));
        if (num < 0)
          oddNeg ^= 1;
      }

    return absSum - oddNeg * minAbs * 2;
  }
};
}

using Solution = method1::Solution;
