// LeetCode 3349 · 检测相邻递增子数组 I / Adjacent Increasing Subarrays Detection I · Easy
// 配套笔记  ../LT_3349_数组与哈希_检测相邻递增子数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,7,8,9,2,3,4,3,1],3] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1223
// https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-i/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 要判断是否存在两个相邻、长度均为 $k$ 的严格递增段。 $n ≤ 100$，枚举起点可行，一次扫描也能直接得到最大可行 $k$。 相邻两段要么来自同一段递增被从中切开（长度为 $⌊ cur/2 ⌋$），要么来自两段紧邻递增的较短者 $min(pre,cur)$。 在递增断裂处更新这两种候选，最后看最大值是否至少为 $k$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
namespace method1 {
class Solution {
public:
    bool hasIncreasingSubarrays(vector<int>& nums, int k) {
        int mx = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums[i] >= nums[i + 1]) {
                mx = max({mx, cur / 2, min(pre, cur)});
                pre = cur;
                cur = 0;
            }
        }
        return mx >= k;
    }
};
}

using Solution = method1::Solution;
