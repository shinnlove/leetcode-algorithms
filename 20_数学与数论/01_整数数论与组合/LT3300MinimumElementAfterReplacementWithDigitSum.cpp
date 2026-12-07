// LeetCode 3300 · 替换为数位和以后的最小元素 / Minimum Element After Replacement With Digit Sum · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1361
// https://leetcode.cn/problems/minimum-element-after-replacement-with-digit-sum/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 题目要求对每个元素取数位和后再求最小值。 $n ≤ 100$ 且 $M ≤ 10^4$，逐个数拆位的代价仅为 $O(log M)$，整体可行。 数位和只依赖该数本身，元素之间没有耦合，因此不必排序或建表。遍历时维护当前最小值即可。 为此对每个 $x$ 累加各位数字，再对所有结果取 $min$。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
namespace method1 {
class Solution {
public:
    int minElement(vector<int>& nums) {
        int ans = 100;
        for (int x : nums) {
            int y = 0;
            for (; x > 0; x /= 10) {
                y += x % 10;
            }
            ans = min(ans, y);
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return digitSum` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3300.%20Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum
namespace method2 {
class Solution {
 public:
  int minElement(vector<int>& nums) {
    int ans = INT_MAX;
    for (const int num : nums)
      ans = min(ans, getDigitSum(num));
    return ans;
  }

 private:
  int getDigitSum(int num) {
    int digitSum = 0;
    while (num > 0) {
      digitSum += num % 10;
      num /= 10;
    }
    return digitSum;
  }
};
}

using Solution = method1::Solution;
