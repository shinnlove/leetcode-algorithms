// LeetCode 3872 · 替换最多一个元素后的最长等差子数组 / Longest Arithmetic Sequence After Changing At Most One Element · Medium
// 配套笔记  ../LT_3872_前后缀与差分_替换最多一个元素后的最长等差子数组.md
// 手算样例 1（参数列表 → 参考结果）  [[9,7,5,10,1]] → 5
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1757
// https://leetcode.cn/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
// 前后缀分解 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前后缀分解 + 枚举
// 至多改一个元素后，求最长连续等差子数组。 $n ≤ 10^5$，枚举修改位置再扩展过慢。 不修改时的最长等差由相邻差相等的游程给出。修改 $i$ 可延长左侧游程、右侧游程，或把两侧接到同一公差。 预处理以 $i$ 结尾、以 $i$ 开头的等差长度 $f,g$，再枚举修改点按三种方式更新。 连接两侧时要求 $nums[i+1]-nums[i-1]$ 为偶数，且公差与左右游程一致才把额外长度加上。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
namespace method1 {
class Solution {
public:
    int longestArithmetic(vector<int>& nums) {
        int n = nums.size();
        vector<int> d(n);
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        vector<int> f(n, 2), g(n, 2);
        f[0] = 1;
        g[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                f[i] = f[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                g[i] = g[i + 1] + 1;
            }
        }

        int ans = 3;
        for (int i = 0; i < n; i++) {
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, max(f[i], g[i]));
            if (i > 0) {
                ans = max(ans, f[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = max(ans, g[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    diff /= 2;
                    int k = 3;
                    if (i > 1 && diff == d[i - 1]) {
                        k += f[i - 1] - 1;
                    }
                    if (i < n - 2 && diff == d[i + 2]) {
                        k += g[i + 1] - 1;
                    }
                    ans = max(ans, k);
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
