// LeetCode 1413 · 逐步求和得到正数的最小值 / Minimum Value to Get Positive Step by Step Sum · Easy
// 配套笔记  ../LT_1413_前后缀与差分_逐步求和得到正数的最小值.md
// 最小前缀和：从0累计所有前缀和，最小值为minPrefix。起始值至少为1-minPrefix，并且至少为1，才能保证每个中间和都为正。
// 手算样例 1（参数列表 → 参考结果）  [[-3,2,-3,4,2]] → 5
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #968
// https://leetcode.cn/problems/minimum-value-to-get-positive-step-by-step-sum/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护最小前缀和
// 逐步和必须始终至少为 $1$。设起始值为 $x$，则所有前缀和加上 $x$ 都不小于 $1$，即 $x≥ 1-minprefix$。 $x$ 本身还至少为 $1$。 $n≤ 100$，一遍扫描即可同时得到前缀和与其最小值 $t$，答案为 $max(1,1-t)$。
// 顺序维护当前前缀和及最小前缀。时间 O(n)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
namespace method1 {
class Solution {
public:
    int minStartValue(vector<int>& nums) {
        int s = 0, t = INT_MAX;
        for (int num : nums) {
            // 本轮对 s 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            s += num;
            t = min(t, s);
        }
        return max(1, 1 - t);
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-value-to-get-positive-step-by-step-sum.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int minStartValue(vector<int>& nums) {
        int min_prefix = 0, prefix = 0;
        for (const auto& num : nums) {
            prefix += num;
            // min_prefix 是滚动维护的历史最小值。新候选 prefix 不能改进时保留原值。
            min_prefix = min(min_prefix, prefix);
        }
        return 1 - min_prefix;
    }
};
}

using Solution = method1::Solution;
