// LeetCode 1118 · 一月有多少天 / Number of Days in a Month · Easy
// 配套笔记  ../LT_1118_数学与数论_一月有多少天.md
// 手算样例 1（参数列表 → 参考结果）  [1992,7] → 31
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1951
// https://leetcode.cn/problems/number-of-days-in-a-month/
// 判断闰年
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1118.Number%20of%20Days%20in%20a%20Month/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 判断闰年
// 各月天数固定，唯一随年份变化的是二月。用「能被 $4$ 整除但不能被 $100$ 整除，或能被 $400$ 整除」判定闰年，据此写入二月天数后查表即可，无需枚举该月每一天。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1118.Number%20of%20Days%20in%20a%20Month/README.md
namespace method1 {
class Solution {
public:
    int numberOfDays(int year, int month) {
        bool leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        vector<int> days = {0, 31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return days[month];
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1118.%20Number%20of%20Days%20in%20a%20Month
namespace method2 {
class Solution {
 public:
  int numberOfDays(int year, int month) {
    const vector<int> days = {0,  31, 28, 31, 30, 31, 30,
                              31, 31, 30, 31, 30, 31};
    return month == 2 && isLeapYear(year) ? 29 : days[month];
  }

 private:
  bool isLeapYear(int year) {
    return year % 4 == 0 && year % 100 != 0 || year % 400 == 0;
  };
};
}

using Solution = method1::Solution;
