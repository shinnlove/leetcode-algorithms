// LeetCode 2419 · 按位与最大的最长子数组 / Longest Subarray With Maximum Bitwise AND · Medium
// 配套笔记  ../LT_2419_位运算_按位与最大的最长子数组.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,2,2]] → 2
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1852
// https://leetcode.cn/problems/longest-subarray-with-maximum-bitwise-and/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2419.Longest%20Subarray%20With%20Maximum%20Bitwise%20AND/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 按位与不会使数值变大，故子数组 AND 的最大值只能是数组最大值 $mx$。一段子数组的 AND 等于 $mx$，当且仅当其中每个元素都是 $mx$。 问题化为 $mx$ 的最长连续段。先求最大值，再扫一遍统计其连续出现次数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2419.Longest%20Subarray%20With%20Maximum%20Bitwise%20AND/README.md
namespace method1 {
class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int mx = ranges::max(nums);
        int ans = 0, cnt = 0;
        for (int x : nums) {
            if (x == mx) {
                // ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                ans = max(ans, ++cnt);
            } else {
                cnt = 0;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
