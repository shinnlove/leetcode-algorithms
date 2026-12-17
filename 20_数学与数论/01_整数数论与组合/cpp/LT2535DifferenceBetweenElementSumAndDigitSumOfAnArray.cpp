// LeetCode 2535 · 数组元素和与数字和的绝对差 / Difference Between Element Sum and Digit Sum of an Array · Easy
// 配套笔记  ../LT_2535_数学与数论_数组元素和与数字和的绝对差.md
// 手算样例 1（参数列表 → 参考结果）  [[1,15,6,3]] → 9
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1638
// https://leetcode.cn/problems/difference-between-element-sum-and-digit-sum-of-an-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 元素和减去各位数字之和的绝对值。每个数拆位即可，无需额外结构。 遍历时累加原值到 $x$，同时除十取余累加到 $y$。元素和从不小于数字和，直接返回 $x-y$。
// 时间复杂度 O(n log_{10} M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中元素的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int differenceOfSum(vector<int>& nums) {
        int x = 0, y = 0;
        for (int v : nums) {
            x += v;
            for (; v; v /= 10) {
                y += v % 10;
            }
        }
        return x - y;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2535.%20Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array
namespace method2 {
class Solution {
 public:
  int differenceOfSum(vector<int>& nums) {
    const int elementSum = accumulate(nums.begin(), nums.end(), 0);
    const int allDigitSum = getAllDigitSum(nums);
    return abs(elementSum - allDigitSum);
  }

 private:
  int getAllDigitSum(const vector<int>& nums) {
    int allDigitSum = 0;
    for (const int num : nums)
      allDigitSum += getDigitSum(num);
    return allDigitSum;
  }

  int getDigitSum(int num) {
    int digitSum = 0;
    // 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
    while (num > 0) {
      digitSum += num % 10;
      num /= 10;
    }
    return digitSum;
  }
};
}

using Solution = method1::Solution;
