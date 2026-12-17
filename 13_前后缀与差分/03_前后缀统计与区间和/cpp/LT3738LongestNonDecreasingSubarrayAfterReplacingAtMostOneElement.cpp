// LeetCode 3738 · 替换至多一个元素后最长非递减子数组 / Longest Non-Decreasing Subarray After Replacing at Most One Element · Medium
// 配套笔记  ../LT_3738_前后缀与差分_替换至多一个元素后最长非递减子数组.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2]] → 4
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1606
// https://leetcode.cn/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
// 前后缀分解 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3738.Longest%20Non-Decreasing%20Subarray%20After%20Replacing%20at%20Most%20One%20Element/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前后缀分解 + 枚举
// 至多改一个位置，最长非递减段可能跨过该点。先预处理以 $i$ 结尾、以 $i$ 开头的非递减长度；枚举被替换的下标 $i$，若 $nums[i-1]≤ nums[i+1]$ 则可把左右两段接起来，否则只能接其中一段再加 $1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3738.Longest%20Non-Decreasing%20Subarray%20After%20Replacing%20at%20Most%20One%20Element/README.md
namespace method1 {
class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int n = nums.size();
        vector<int> left(n, 1), right(n, 1);

        for (int i = 1; i < n; ++i) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = ranges::max(left);

        for (int i = 0; i < n; ++i) {
            int a = (i - 1 < 0) ? 0 : left[i - 1];
            int b = (i + 1 >= n) ? 0 : right[i + 1];
            if (i - 1 >= 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                ans = max({ans, a + 1, b + 1});
            } else {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, a + b + 1);
            }
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
