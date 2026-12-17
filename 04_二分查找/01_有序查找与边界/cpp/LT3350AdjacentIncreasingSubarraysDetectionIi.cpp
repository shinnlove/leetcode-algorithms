// LeetCode 3350 · 检测相邻递增子数组 II / Adjacent Increasing Subarrays Detection II · Medium
// 配套笔记  ../LT_3350_二分查找_检测相邻递增子数组_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,7,8,9,2,3,4,3,1]] → 3
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1948
// https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-ii/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 在 I 的判定之外，要求最大的 $k$。 $n ≤ 2 × 10^5$，必须在同一次断裂扫描中维护答案。 候选仍是「单段对半切」与「两段取短」，与 I 相同，只是把判定改成取最大。 扫描结束时的 $ans$ 即为所求 $k$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
namespace method1 {
class Solution {
public:
    int maxIncreasingSubarrays(vector<int>& nums) {
        int ans = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums[i] >= nums[i + 1]) {
                ans = max({ans, cur / 2, min(pre, cur)});
                pre = cur;
                cur = 0;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
