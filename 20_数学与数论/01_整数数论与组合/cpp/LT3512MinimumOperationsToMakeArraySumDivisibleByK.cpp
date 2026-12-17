// LeetCode 3512 · 使数组和能被 K 整除的最少操作次数 / Minimum Operations to Make Array Sum Divisible by K · Easy
// 配套笔记  ../LT_3512_数学与数论_使数组和能被_K_整除的最少操作次数.md
// 手算样例 1（参数列表 → 参考结果）  [[3,9,7],5] → 4
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1006
// https://leetcode.cn/problems/minimum-operations-to-make-array-sum-divisible-by-k/
// 求和取模
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3512.Minimum%20Operations%20to%20Make%20Array%20Sum%20Divisible%20by%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 求和取模
// 每次操作使某个元素减 $1$，总和随之减 $1$。目标是总和能被 $k$ 整除，故最少次数等于 $S \bmod k$。 一次遍历求和再取模即可，不必模拟每次减一。 题目实际上是求数组元素之和对 $k$ 取模的结果。因此，我们只需要遍历数组，计算出所有元素之和，然后对 $k$ 取模，最后返回这个结果即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3512.Minimum%20Operations%20to%20Make%20Array%20Sum%20Divisible%20by%20K/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums, int k) {
        return reduce(nums.begin(), nums.end(), 0) % k;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3512.%20Minimum%20Operations%20to%20Make%20Array%20Sum%20Divisible%20by%20K
namespace method2 {
class Solution {
 public:
  int minOperations(vector<int>& nums, int k) {
    return accumulate(nums.begin(), nums.end(), 0) % k;
  }
};
}

using Solution = method1::Solution;
