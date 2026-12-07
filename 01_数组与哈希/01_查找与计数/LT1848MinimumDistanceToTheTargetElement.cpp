// LeetCode 1848 · 到目标元素的最小距离 / Minimum Distance to the Target Element · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1513
// https://leetcode.cn/problems/minimum-distance-to-the-target-element/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1848.Minimum%20Distance%20to%20the%20Target%20Element/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 目标值保证出现，求与 $start$ 下标距离最小的出现位置。不必构造额外结构。 一次遍历所有等于 $target$ 的下标，取 $|i-start|$ 的最小值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1848.Minimum%20Distance%20to%20the%20Target%20Element/README.md
namespace method1 {
class Solution {
public:
    int getMinDistance(vector<int>& nums, int target, int start) {
        int n = nums.size();
        int ans = n;
        for (int i = 0; i < n; ++i) {
            if (nums[i] == target) {
                ans = min(ans, abs(i - start));
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
