// LeetCode 3752 · 字典序最小和为目标值且绝对值是排列的数组 / Lexicographically Smallest Negated Permutation that Sums to Target · Medium
// 配套笔记  ../LT_3752_双指针_字典序最小和为目标值且绝对值是排列的数组.md
// 手算样例 1（参数列表 → 参考结果）  [3,0] → [-3,1,2]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1419
// https://leetcode.cn/problems/lexicographically-smallest-negated-permutation-that-sums-to-target/
// 从大到小确定负号
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 从大到小确定负号
// 全取正数的和为 S。取负的数总和必须是 (S−target)/2。从 n 到 1 优先取能放入剩余和的最大数，最后按符号顺序输出。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
namespace method1 {
// Time:  O(n)
// Space: O(1)

// greedy, two pointers
class Solution {
public:
    vector<int> lexSmallestNegatedPerm(int n, long long target) {
        const auto& count = [](int n) {
            return static_cast<int64_t>(n + 1) * n / 2;
        };

        const auto& total = count(n);
        if (abs(target) > total || (target - total) % 2) {
            return {};
        }
        vector<int> result(n);
        for (int i = n, left = 0, right = n - 1; i >= 1; --i) {
            if (target - (-i) <= count(i - 1)) {
                target -= -i;
                result[left++] = -i;
            } else {
                target -= i;
                result[right--] = i;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
