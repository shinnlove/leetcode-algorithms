// LeetCode 2441 · 与对应负数同时存在的最大正整数 / Largest Positive Integer That Exists With Its Negative · Easy
// 配套笔记  ../LT_2441_数组与哈希_与对应负数同时存在的最大正整数.md
// 手算样例 1（参数列表 → 参考结果）  [[-1,2,-3,3]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1256
// https://leetcode.cn/problems/largest-positive-integer-that-exists-with-its-negative/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// $n ≤ 1000$，判断 $x$ 与 $-x$ 是否同时出现。放入集合后遍历集合，取同时存在相反数的最大正值；没有则 $-1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
namespace method1 {
class Solution {
public:
    int findMaxK(vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        int ans = -1;
        for (int x : s) {
            if (s.count(-x)) {
                // ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                ans = max(ans, x);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
