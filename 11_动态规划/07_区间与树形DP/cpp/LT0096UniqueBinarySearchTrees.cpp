// LeetCode 96 · 不同的二叉搜索树 / Unique Binary Search Trees · Medium
// 配套笔记  ../LT_0096_动态规划_不同的二叉搜索树.md
// 枚举根的左右子树规模，用卡特兰式计数。
// 手算样例 1（参数列表 → 参考结果）  [3] → 5
// 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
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
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(n + 1);
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                f[i] += f[j] * f[i - j - 1];
            }
        }
        // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n];
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// 推演 dp[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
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
            // 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[n];
        }

        int res = 0;
        for (int i = 1; i <= n; i++) {
            res += numTrees(i - 1) * numTrees(n - i);
        }

        dp[n] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
