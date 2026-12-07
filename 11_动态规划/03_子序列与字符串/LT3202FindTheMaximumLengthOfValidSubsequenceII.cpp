// LeetCode 3202 · 找出有效子序列的最大长度 II / Find the Maximum Length of Valid Subsequence II · Medium
// 11_动态规划 / 03_子序列与字符串 · 全局 #862
// https://leetcode.cn/problems/find-the-maximum-length-of-valid-subsequence-ii/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3202.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 本题将模数从 $2$ 推广到任意 $k≤ 10^3$，且 $n≤ 10^3$。枚举子序列仍不可行，但相邻和同余同样推出奇数位残量相同、偶数位残量相同，状态仍只需最后两项的残量。 $n× k≤ 10^6$，足以对每个数枚举目标和 $j\in[0,k)$，由 $y=(j-x+k)\bmod k$ 更新 $f[x][y]=f[y][x]+1$。与 $k=2$ 时同一套转移，只是表的边长改为 $k$。 根据题目描述，我们可以得知，对于子序列 $a_1, a_2, a_3, …, a_x$，如果满足 $(a_1 + a_2) \bmod k = (a_2 + a_3) \bmod k$。那么 $a_1 \bmod k = a_3 \bmod k$。也即是说，所有奇数项元素对 $k$ 取模的结果相同，所有偶数项元素对 $k$ 取模的结果相同。 我们可以使用动态规划的方法解决这个问题。
// 时间复杂度 O(nk)，空间复杂度 O(k^2)。其中 n 为数组 nums 的长度，而 k 为给定的正整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3202.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20II/README.md
namespace method1 {
class Solution {
public:
    int maximumLength(vector<int>& nums, int k) {
        int f[k][k];
        memset(f, 0, sizeof(f));
        int ans = 0;
        for (int x : nums) {
            x %= k;
            for (int j = 0; j < k; ++j) {
                int y = (j - x + k) % k;
                f[x][y] = f[y][x] + 1;
                ans = max(ans, f[x][y]);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
