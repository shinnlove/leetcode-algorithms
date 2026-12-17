// LeetCode 2469 · 温度转换 / Convert the Temperature · Easy
// 配套笔记  ../LT_2469_数学与数论_温度转换.md
// 手算样例 1（参数列表 → 参考结果）  [36.5] → [309.65,97.7]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1476
// https://leetcode.cn/problems/convert-the-temperature/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2469.Convert%20the%20Temperature/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 直接根据题意模拟即可。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2469.Convert%20the%20Temperature/README.md
namespace method1 {
class Solution {
public:
    vector<double> convertTemperature(double celsius) {
        return {celsius + 273.15, celsius * 1.8 + 32};
    }
};
}

using Solution = method1::Solution;
