// LeetCode 276 · 栅栏涂色 / Paint Fence · Medium
// 11_动态规划 / 01_线性递推 · 全局 #1436
// https://leetcode.cn/problems/paint-fence/
// 动态规划、动态规划（空间优化）、自顶向下 动态规划 (递归 + 记忆化)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 至多连续两根同色，第 $i$ 根要么与前一根不同色，要么相同但前两根必须不同。 令 $f[i]$ 为末两根不同色的方案， $g[i]$ 为末两根同色： $f[i]=(f[i-1]+g[i-1])(k-1)$， $g[i]=f[i-1]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是栅栏的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
namespace method1 {
class Solution {
public:
    int numWays(int n, int k) {
        vector<int> f(n);
        vector<int> g(n);
        f[0] = k;
        for (int i = 1; i < n; ++i) {
            f[i] = (f[i - 1] + g[i - 1]) * (k - 1);
            g[i] = f[i - 1];
        }
        return f[n - 1] + g[n - 1];
    }
};
}

// 解法 2 · 动态规划（空间优化）
// $f[i],g[i]$ 只依赖前一项，滚动两个变量即可把空间降为常数。
// 我们发现 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量 f 和 g 分别记录 f[i - 1] 和 g[i - 1] 的值，从而将空间复杂度优化到 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
namespace method2 {
class Solution {
public:
    int numWays(int n, int k) {
        int f = k, g = 0;
        for (int i = 1; i < n; ++i) {
            int ff = (f + g) * (k - 1);
            g = f;
            f = ff;
        }
        return f + g;
    }
};
}

// 解法 3 · 自顶向下 动态规划 (递归 + 记忆化)
// The constraint is that no more than two consecutive posts can have the same color. For each post, we can either paint it a different color from the previous post, or paint it the same color (but only if the two previous posts are different). This leads to a recurrence: `totalWays(i) = (k - 1) * (totalWays(i - 1) + totalWays(i - 2))`. The first term handles painting post `i` differently from post `i - 1` (k - 1 choices). The…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
namespace method3 {
class Solution {
private:
    unordered_map<int, int> memo;

    int totalWays(int i, int k) {
        if (i == 1) return k;

        if (i == 2) return k * k;

        // Check if we have already calculated totalWays(i)
        if (memo.find(i) != memo.end()) {
            return memo[i];
        }

        // Use the recurrence relation to calculate totalWays(i)
        memo[i] = (k - 1) * (totalWays(i - 1, k) + totalWays(i - 2, k));
        return memo[i];
    }

public:
    int numWays(int n, int k) {
        return totalWays(n, k);
    }
};
}

using Solution = method1::Solution;
