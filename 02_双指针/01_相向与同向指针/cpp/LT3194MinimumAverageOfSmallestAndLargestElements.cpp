// LeetCode 3194 · 最小元素和最大元素的最小平均值 / Minimum Average of Smallest and Largest Elements · Easy
// 配套笔记  ../LT_3194_双指针_最小元素和最大元素的最小平均值.md
// 手算样例 1（参数列表 → 参考结果）  [[7,8,3,4,15,13,4,1]] → 5.5
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1969
// https://leetcode.cn/problems/minimum-average-of-smallest-and-largest-elements/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3194.Minimum%20Average%20of%20Smallest%20and%20Largest%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 每次取当前最小与最大求平均，重复 $n/2$ 次后取这些平均的最小者。 multiset 模拟是对的，但每次取端点等价于排序后的配对。 排序后第 $i$ 小与第 $i$ 大配成一对，平均为 $(nums[i]+nums[n-1-i])/2$。 对 $i=0..n/2-1$ 取这些和的最小再除以 $2$。排序一次即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3194.Minimum%20Average%20of%20Smallest%20and%20Largest%20Elements/README.md
namespace method1 {
class Solution {
public:
    double minimumAverage(vector<int>& nums) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int ans = 1 << 30, n = nums.size();
        for (int i = 0; i < n; ++i) {
            // 2. ans 是滚动维护的历史最小值。新候选 nums[i] + nums[n - i - 1] 不能改进时保留原值。
            ans = min(ans, nums[i] + nums[n - i - 1]);
        }
        return ans / 2.0;
    }
};
}

using Solution = method1::Solution;
