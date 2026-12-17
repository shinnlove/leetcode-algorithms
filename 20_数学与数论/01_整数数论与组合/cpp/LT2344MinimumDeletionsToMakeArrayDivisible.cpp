// LeetCode 2344 · 使数组可以被整除的最少删除次数 / Minimum Deletions to Make Array Divisible · Hard
// 配套笔记  ../LT_2344_数学与数论_使数组可以被整除的最少删除次数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,2,4,3],[9,6,9,3,15]] → 2
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1943
// https://leetcode.cn/problems/minimum-deletions-to-make-array-divisible/
// 数学 + 排序、数学 + 枚举（无需排序）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 排序
// 删去若干元素后，剩下的最小值须整除 $numsDivide$ 中每一个。该最小值必是 $\gcd(numsDivide)$ 的因子。 $n$ 可达 $10^5$。 先求 $x=\gcd(numsDivide)$，再将 $nums$ 升序扫描，第一个整除 $x$ 的值之前的个数即为删除次数；若没有则无解。
// 时间复杂度 O(m + log M + n log n)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums, vector<int>& numsDivide) {
        int x = 0;
        for (int& v : numsDivide) {
            x = gcd(x, v);
        }
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        for (int i = 0; i < nums.size(); ++i) {
            if (x % nums[i] == 0) {
                return i;
            }
        }
        return -1;
    }
};
}

// 解法 2 · 数学 + 枚举（无需排序）
// 方法一为找最小合法因子而排序。直接扫描得到能整除 $x$ 的最小 $y$，再数小于 $y$ 的元素，时间降为线性。
// 时间复杂度 O(m + log M + n)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
namespace method2 {
class Solution {
public:
    int minOperations(vector<int>& nums, vector<int>& numsDivide) {
        int x = 0;
        for (int& v : numsDivide) {
            x = gcd(x, v);
        }
        int y = 1 << 30;
        for (int& v : nums) {
            if (x % v == 0) {
                // y 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                y = min(y, v);
            }
        }
        if (y == 1 << 30) {
            return -1;
        }
        int ans = 0;
        for (int& v : nums) {
            ans += v < y;
        }
        return ans;
    }
};
}

// 解法 3 · 数学, gcd
// 时间 O(n + m + logr), r is max(numsDivide)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-deletions-to-make-array-divisible.cpp
namespace method3 {
// Time:  O(n + m + logr), r is max(numsDivide)
// Space: O(1)

// math, gcd
class Solution {
public:
    int minOperations(vector<int>& nums, vector<int>& numsDivide) {
        const int g = accumulate(cbegin(numsDivide), cend(numsDivide), numsDivide[0],
                                 [](const auto& total, const auto& x) {
                                     return gcd(total, x);
                                 });
        int mn = numeric_limits<int>::max();
        for (const auto& x : nums) {
            if (g % x == 0) {
                // mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                mn = min(mn, x);
            }
        }
        return mn != numeric_limits<int>::max() ? accumulate(cbegin(nums), cend(nums), 0,
                                                             [&](const auto& total, const auto& x) {
                                                                 return total + static_cast<int>(x < mn);
                                                             }): -1;
    }
};
}

using Solution = method1::Solution;
