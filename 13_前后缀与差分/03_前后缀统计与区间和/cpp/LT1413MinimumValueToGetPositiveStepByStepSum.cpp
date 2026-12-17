// LeetCode 1413 · 逐步求和得到正数的最小值 / Minimum Value to Get Positive Step by Step Sum · Easy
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
            s += num;
            t = min(t, s);
        }
        return max(1, 1 - t);
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `return 1 - min_prefix` 给出了这一版最终取值的位置。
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
            min_prefix = min(min_prefix, prefix);
        }
        return 1 - min_prefix;
    }
};
}

using Solution = method1::Solution;
