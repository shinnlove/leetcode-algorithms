// LeetCode 96 · 不同的二叉搜索树 / Unique Binary Search Trees · Medium
// 11_动态规划 / 07_区间与树形DP · 全局 #322
// https://leetcode.cn/problems/unique-binary-search-trees/
// 动态规划、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0096.Unique%20Binary%20Search%20Trees/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 上一题要列出所有树，这一题只要个数。结构相同：选定根后，左右子树的形态数相乘，再对根求和。不同之处在于「树的形态」可以换成「节点个数」——任意 $i$ 个连续整数能构成的 BST 数量相同。 令 $f[i]$ 为 $i$ 个节点的方案数，空树 $f[0] = 1$，按节点数从小到大递推，避免对同一规模重复搜索。 我们定义 $f[i]$ 表示 $[1, i]$ 能产生的二叉搜索树的个数，初始时 $f[0] = 1$，答案为 $f[n]$。 我们可以枚举节点数 $i$，那么左子树节点数 $j \in [0, i - 1]$，右子树节点数 $k = i - j - 1$，左子树节点数和右子树节点数的组合数为 $f[j] × f[k]$，因此 $f[i] = \sum_{j = 0}^{i - 1} f[j] × f[i - j - 1]$。 最后返回 $f[n]$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0096.Unique%20Binary%20Search%20Trees/README.md
namespace method1 {
class Solution {
public:
    int numTrees(int n) {
        vector<int> f(n + 1);
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                f[i] += f[j] * f[i - j - 1];
            }
        }
        return f[n];
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// The recursive solution recalculates the same values multiple times. For instance, `numTrees(3)` might be computed several times when calculating `numTrees(5)`. We can use memoization to cache results and avoid redundant work.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees.md
namespace method2 {
class Solution {
private:
    unordered_map<int, int> dp;

public:
    int numTrees(int n) {
        if (n <= 1) {
            return 1;
        }
        if (dp.find(n) != dp.end()) {
            return dp[n];
        }

        int res = 0;
        for (int i = 1; i <= n; i++) {
            res += numTrees(i - 1) * numTrees(n - i);
        }

        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[n] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
