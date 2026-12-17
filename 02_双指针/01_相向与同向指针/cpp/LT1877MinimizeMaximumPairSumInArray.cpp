// LeetCode 1877 · 数组中最大数对和的最小值 / Minimize Maximum Pair Sum in Array · Medium
// 配套笔记  ../LT_1877_双指针_数组中最大数对和的最小值.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,2,3]] → 7
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #613
// https://leetcode.cn/problems/minimize-maximum-pair-sum-in-array/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1877.Minimize%20Maximum%20Pair%20Sum%20in%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 把数组两两配对，使最大数对和尽量小。若两大数配对，该和必然偏大。 排序后最小与最大配对、次小与次大配对，取这些和的最大值。这样避免两个大数落在同一对。 要使得数组中最大数对和的值最小，那么我们可以将数组中最小的数和最大的数配对，次小的数和次大的数配对，依此类推。 因此，我们可以先对数组进行排序，然后使用两个指针分别指向数组的两端，求出两个指针指向的数的和，更新最大数对和的值，然后将左指针右移一位，右指针左移一位，继续进行操作，直到两个指针相遇为止，即可得到最小的最大数对和。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1877.Minimize%20Maximum%20Pair%20Sum%20in%20Array/README.md
namespace method1 {
class Solution {
public:
    int minPairSum(vector<int>& nums) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        ranges::sort(nums);
        int ans = 0, n = nums.size();
        for (int i = 0; i < n >> 1; ++i) {
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, nums[i] + nums[n - i - 1]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
