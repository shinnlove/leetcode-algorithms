// LeetCode 3201 · 找出有效子序列的最大长度 I / Find the Maximum Length of Valid Subsequence I · Medium
// 配套笔记  ../LT_3201_动态规划_找出有效子序列的最大长度_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 4
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #766
// https://leetcode.cn/problems/find-the-maximum-length-of-valid-subsequence-i/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3201.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 子序列的合法条件只约束相邻两项之和对 $k$ 取模相等。本题 $k=2$，而 $n≤ 2× 10^5$，若枚举子序列或对每个位置再扫一遍前驱，则无法在时限内完成。 由 $(a+b)\equiv(b+c)\pmod 2$ 可得 $a\equiv c\pmod 2$，即奇数位残量相同、偶数位残量相同。合法序列的形态因此被最后两项的残量对 $(x,y)$ 完全刻画。为此维护 $f[x][y]$：以残量 $x$ 结尾、倒数第二项残量为 $y$ 的最长长度。扫到 $x$ 时枚举目标和 $j$，由 $y=(j-x)\bmod 2$ 从 $f[y][x]$ 转移，一次线性扫描即可。 我们令 $k = 2$。 根据题目描述，我们可以得知，对于子序列 $a_1, a_2, a_3, …, a_x$，如果满足 $(a_1 + a_2) \bmod k = (a_2 + a_3) \bmod k$。那么 $a_1 \bmod k = a_3 \bmod k$。
// 时间复杂度 O(nk)，空间复杂度 O(k^2)。其中 n 为数组 nums 的长度，而 k=2。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3201.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20I/README.md
namespace method1 {
class Solution {
public:
    int maximumLength(vector<int>& nums) {
        int k = 2;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[k][k];
        memset(f, 0, sizeof(f));
        int ans = 0;
        for (int x : nums) {
            x %= k;
            for (int j = 0; j < k; ++j) {
                int y = (j - x + k) % k;
                f[x][y] = f[y][x] + 1;
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, f[x][y]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举
// 时间 O(n * k)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-maximum-length-of-valid-subsequence-i.cpp
namespace method2 {
class Solution {
public:
    int maximumLength(vector<int>& nums) {
        int result = 1;
        for (int i = 0; i + 1 < size(nums); ++i) {
            if (nums[i] % 2 != nums[i + 1] % 2) {
                ++result;
            }
        }
        return max({
            accumulate(cbegin(nums), cend(nums), 0, [](const auto& total, const auto& x) {
                return total + (x % 2 == 0 ? 1 : 0);
            }), accumulate(cbegin(nums), cend(nums), 0, [](const auto& total, const auto& x) {
                return total + (x % 2 == 1 ? 1 : 0);
            }), result});
    }
};
}

using Solution = method1::Solution;
