// LeetCode 453 · 最小操作次数使数组元素相等 / Minimum Moves to Equal Array Elements · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1077
// https://leetcode.cn/problems/minimum-moves-to-equal-array-elements/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 每次把 $n-1$ 个数加一，等价于把剩下那个数减一，直到全部等于最小值。模拟加一会改动整个数组。 因此答案是每个数减到最小值的次数之和，即 $\sum nums - n·min(nums)$。 一次求最小与总和即可，不必真的执行操作。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
namespace method1 {
class Solution {
public:
    int minMoves(vector<int>& nums) {
        long long s = 0;
        int mi = nums[0];
        int n = nums.size();
        for (int x : nums) {
            s += x;
            mi = min(mi, x);
        }
        return (int) (s - 1LL * mi * n);
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `& { return acc + (num - mn); })` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/453.%20Minimum%20Moves%20to%20Equal%20Array%20Elements
namespace method2 {
class Solution {
 public:
  int minMoves(vector<int>& nums) {
    const int mn = ranges::min(nums);
    return accumulate(nums.begin(), nums.end(), 0,
                      [&](int acc, int num) { return acc + (num - mn); });
  }
};
}

using Solution = method1::Solution;
