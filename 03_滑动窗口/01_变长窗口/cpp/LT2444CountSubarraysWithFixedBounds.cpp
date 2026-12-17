// LeetCode 2444 · 统计定界子数组的数目 / Count Subarrays With Fixed Bounds · Hard
// 03_滑动窗口 / 01_变长窗口 · 全局 #1286
// https://leetcode.cn/problems/count-subarrays-with-fixed-bounds/
// 枚举右端点
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2444.Count%20Subarrays%20With%20Fixed%20Bounds/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举右端点
// $n ≤ 10^5$，定界子数组要求元素落在 $[minK,maxK]$ 且两端极值都出现。以右端 $i$ 统计时，左端必须晚于最近的越界位置，且不晚于最近的 $minK$ 与 $maxK$ 中较左者。 维护越界下标 $k$ 以及 $j_1$、 $j_2$，答案累加 $max(0,min(j_1,j_2)-k)$。每个右端 $O(1)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2444.Count%20Subarrays%20With%20Fixed%20Bounds/README.md
namespace method1 {
class Solution {
public:
    long long countSubarrays(vector<int>& nums, int minK, int maxK) {
        long long ans = 0;
        int j1 = -1, j2 = -1, k = -1;
        for (int i = 0; i < static_cast<int>(nums.size()); ++i) {
            if (nums[i] < minK || nums[i] > maxK) {
                k = i;
            }
            if (nums[i] == minK) {
                j1 = i;
            }
            if (nums[i] == maxK) {
                j2 = i;
            }
            ans += max(0, min(j1, j2) - k);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
