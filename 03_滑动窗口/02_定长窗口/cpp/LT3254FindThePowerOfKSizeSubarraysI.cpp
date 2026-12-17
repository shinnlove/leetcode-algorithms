// LeetCode 3254 · 长度为 K 的子数组的能量值 I / Find the Power of K-Size Subarrays I · Medium
// 配套笔记  ../LT_3254_滑动窗口_长度为_K_的子数组的能量值_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,3,2,5],3] → [3,4,-1,-1,-1]
// 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
// 03_滑动窗口 / 02_定长窗口 · 全局 #1815
// https://leetcode.cn/problems/find-the-power-of-k-size-subarrays-i/
// 递推
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3254.Find%20the%20Power%20of%20K-Size%20Subarrays%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递推
// 窗口能量在「元素恰为连续递增」时等于窗口最大，否则为 $-1$。 $n≤ 500$，每个窗口重扫 $k$ 格可以过，但相邻窗口的连续性高度重叠。 令 $f[i]$ 为以 $i$ 结尾的连续递增长度，则 $f[i]≥ k$ 当且仅当 $[i-k+1,i]$ 合法，能量为 $nums[i]$。一遍递推后按右端点输出。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3254.Find%20the%20Power%20of%20K-Size%20Subarrays%20I/README.md
namespace method1 {
class Solution {
public:
    vector<int> resultsArray(vector<int>& nums, int k) {
        int n = nums.size();
        int f[n];
        f[0] = 1;
        for (int i = 1; i < n; ++i) {
            f[i] = nums[i] == nums[i - 1] + 1 ? f[i - 1] + 1 : 1;
        }
        vector<int> ans;
        for (int i = k - 1; i < n; ++i) {
            ans.push_back(f[i] >= k ? nums[i] : -1);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
