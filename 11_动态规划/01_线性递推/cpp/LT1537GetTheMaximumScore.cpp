// LeetCode 1537 · 最大得分 / Get the Maximum Score · Hard
// 配套笔记  ../LT_1537_动态规划_最大得分.md
// 手算样例 1（参数列表 → 参考结果）  [[2,4,5,8,10],[4,6,8,9]] → 30
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1412
// https://leetcode.cn/problems/get-the-maximum-score/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1537.Get%20the%20Maximum%20Score/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态递推
// 两条递增数组可在相同数值处切换，得分是路径上数值之和（公共值只计一次）。 $n≤ 10^5$，枚举所有切换方案不可行。 公共值把路径切成若干段，两段之间只能走完其中一条。用双指针同步推进：较小的一侧累加到自己的路径和；相等时两边都加上该值并取至此较大的路径和作为新的共同起点。扫完后取两条路径和的较大者。
// 两条读指针单调前进。时间 O(n+m)，辅助 O(1)，n、m 是两路输入规模。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1537.Get%20the%20Maximum%20Score/README.md
namespace method1 {
class Solution {
public:
    int maxSum(vector<int>& nums1, vector<int>& nums2) {
        const int mod = 1e9 + 7;
        int m = nums1.size(), n = nums2.size();
        int i = 0, j = 0;
        long long f = 0, g = 0;
        while (i < m || j < n) {
            if (i == m) {
                g += nums2[j++];
            } else if (j == n) {
                f += nums1[i++];
            } else if (nums1[i] < nums2[j]) {
                f += nums1[i++];
            } else if (nums1[i] > nums2[j]) {
                g += nums2[j++];
            } else {
                f = g = max(f, g) + nums1[i];
                i++;
                j++;
            }
        }
        return max(f, g) % mod;
    }
};
}

using Solution = method1::Solution;
