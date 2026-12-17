// LeetCode 2654 · 使数组所有元素变成 1 的最少操作次数 / Minimum Number of Operations to Make All Array Elements Equal to 1 · Medium
// 配套笔记  ../LT_2654_数学与数论_使数组所有元素变成_1_的最少操作次数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,6,3,4]] → 4
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1491
// https://leetcode.cn/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2654.Minimum%20Number%20of%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%201/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 一次操作用相邻 gcd 覆盖其中一个数。若已有 $1$，其余位置各需一次覆盖，共 $n-cnt$。否则须先在某处制造 $1$。 gcd 具有区间递降性质，最短能得到 $1$ 的子数组长度 $mi$ 即制造 $1$ 的最少步数 $mi-1$，再把这个 $1$ 扩到其余 $n-1$ 个位置。 $n ≤ 50$，枚举区间累计 gcd 即可；若全局 gcd 大于 $1$ 则无解。
// 时间复杂度 O(n(n + log M))，空间复杂度 O(log M)。其中 n 和 M 分别是数组 nums 的长度以及数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2654.Minimum%20Number%20of%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%201/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums) {
        int n = nums.size();
        int cnt = 0;
        for (int x : nums) {
            if (x == 1) {
                ++cnt;
            }
        }
        if (cnt) {
            return n - cnt;
        }
        int mi = n + 1;
        for (int i = 0; i < n; ++i) {
            int g = 0;
            for (int j = i; j < n; ++j) {
                g = gcd(g, nums[j]);
                if (g == 1) {
                    // mi 是滚动维护的历史最小值。新候选 j - i + 1 不能改进时保留原值。
                    mi = min(mi, j - i + 1);
                }
            }
        }
        return mi > n ? -1 : n - 1 + mi - 1;
    }
};
}

using Solution = method1::Solution;
