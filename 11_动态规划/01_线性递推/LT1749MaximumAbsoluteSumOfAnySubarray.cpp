// LeetCode 1749 · 任意子数组和的绝对值的最大值 / Maximum Absolute Sum of Any Subarray · Medium
// 11_动态规划 / 01_线性递推 · 全局 #670
// https://leetcode.cn/problems/maximum-absolute-sum-of-any-subarray/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 子数组和的绝对值最大，等于最大子段和与最小子段和绝对值之中的较大者。 Kadane 同时维护以当前位置结尾的最大和 $f$ 与最小和 $g$，答案取 $f$ 与 $|g|$ 的全程最大。 我们定义 $f[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最大值，定义 $g[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最小值。那么 $f[i]$ 和 $g[i]$ 的状态转移方程如下： $$ \begin{aligned} f[i] &= max(f[i - 1], 0) + nums[i] \\ g[i] &= min(g[i - 1], 0) + nums[i] \end{aligned} $$ 最后答案为 $max(f[i], |g[i]|)$ 的最大值。
// 由于 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量代替数组，将空间复杂度降低到 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int maxAbsoluteSum(vector<int>& nums) {
        int f = 0, g = 0;
        int ans = 0;
        for (int& x : nums) {
            f = max(f, 0) + x;
            g = min(g, 0) + x;
            ans = max({ans, f, abs(g)});
        }
        return ans;
    }
};
}

// 解法 2 · Kadane's
// 完整实现位于本题的 C++ 文件。返回处 `return maxPrefix - minPrefix` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1749.%20Maximum%20Absolute%20Sum%20of%20Any%20Subarray
namespace method2 {
class Solution {
 public:
  int maxAbsoluteSum(vector<int>& nums) {
    int sum = 0;
    int maxPrefix = 0;
    int minPrefix = 0;

    for (const int num : nums) {
      sum += num;
      maxPrefix = max(maxPrefix, sum);
      minPrefix = min(minPrefix, sum);
    }

    return maxPrefix - minPrefix;
  }
};
}

using Solution = method1::Solution;
