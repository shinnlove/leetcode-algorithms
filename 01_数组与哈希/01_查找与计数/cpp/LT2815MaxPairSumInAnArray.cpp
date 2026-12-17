// LeetCode 2815 · 数组中的最大数对和 / Max Pair Sum in an Array · Easy
// 配套笔记  ../LT_2815_数组与哈希_数组中的最大数对和.md
// 手算样例 1（参数列表 → 参考结果）  [[51,71,17,24,42]] → 88
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1577
// https://leetcode.cn/problems/max-pair-sum-in-an-array/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n≤ 100$，枚举所有数对并比较十进制最大数位即可判断是否合法。无需先按最大数位分组再取最大的两个数。
// 时间复杂度 O(n^2 log M)。其中 n 是数组的长度，而 M 是数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int maxSum(vector<int>& nums) {
        int ans = -1;
        int n = nums.size();
        auto f = [](int x) {
            int y = 0;
            for (; x; x /= 10) {
                // 1. y 是滚动维护的历史最大值。新候选 x % 10 不能改进时保留原值。
                y = max(y, x % 10);
            }
            return y;
        };
        for (int i = 0; i < n; ++i) {
            // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                int v = nums[i] + nums[j];
                if (ans < v && f(nums[i]) == f(nums[j])) {
                    ans = v;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(\Sigmalog(nums[i]))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2815.%20Max%20Pair%20Sum%20in%20an%20Array
namespace method2 {
class Solution {
 public:
  int maxSum(vector<int>& nums) {
    int ans = 0;
    // maxNum[i] := the maximum num we met so far with the maximum digit i
    vector<int> maxNum(10);

    for (const int num : nums) {
      const int d = getMaxDigit(num);
      if (maxNum[d] > 0)
        // 1. ans 是滚动维护的历史最大值。新候选 num + maxNum[d] 不能改进时保留原值。
        ans = max(ans, num + maxNum[d]);
      maxNum[d] = max(maxNum[d], num);
    }

    return ans == 0 ? -1 : ans;
  }

 private:
  int getMaxDigit(int num) {
    int maxDigit = 0;
    while (num > 0) {
      // 2. maxDigit 是滚动维护的历史最大值。新候选 num % 10 不能改进时保留原值。
      maxDigit = max(maxDigit, num % 10);
      num /= 10;
    }
    return maxDigit;
  }
};
}

using Solution = method1::Solution;
