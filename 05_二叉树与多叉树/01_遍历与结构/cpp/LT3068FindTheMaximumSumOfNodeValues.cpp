// LeetCode 3068 · 最大节点价值之和 / Find the Maximum Sum of Node Values · Hard
// 配套笔记  ../LT_3068_二叉树与多叉树_最大节点价值之和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1],3,[[0,1],[0,2]]] → 6
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1430
// https://leetcode.cn/problems/find-the-maximum-sum-of-node-values/
// 动态规划、深度优先搜索、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3068.Find%20the%20Maximum%20Sum%20of%20Node%20Values/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 树上对一条路径的全部边异或 $k$，等价于只改变路径两端。任意操作后被改的结点个数必为偶数。 边集可以忽略，问题化为：选偶数个元素异或 $k$，使总和最大。 用 $f_0,f_1$ 表示已选偶数/奇数个时的最大和，对每个 $x$ 在「保持」与「异或 $k$」之间转移，最后取偶数状态。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3068.Find%20the%20Maximum%20Sum%20of%20Node%20Values/README.md
namespace method1 {
class Solution {
public:
    long long maximumValueSum(vector<int>& nums, int k, vector<vector<int>>& edges) {
        long long f0 = 0, f1 = -0x3f3f3f3f;
        for (int x : nums) {
            long long tmp = f0;
            f0 = max(f0 + x, f1 + (x ^ k));
            f1 = max(f1 + x, tmp + (x ^ k));
        }
        return f0;
    }
};
}

// 解法 2 · 深度优先搜索
// 以 dfs(0, -1, nums, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// A key insight is that applying XOR with `k` on an edge affects both endpoints. If we apply the operation on the same edge twice, the effects cancel out. This means we can effectively choose any pair of nodes to XOR (not just adjacent ones) by applying operations along the path between them. For each node, we have two choices: keep its original value or XOR it with `k`. However, since each operation affects two nodes simulta…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
namespace method2 {
class Solution {
    vector<vector<int>> adj;

public:
    long long maximumValueSum(vector<int>& nums, int k, vector<vector<int>>& edges) {
        int n = nums.size();
        adj.resize(n);
        for (const auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }

        return dfs(0, -1, nums, k)[0];
    }

private:
    vector<long long> dfs(int node, int parent, vector<int>& nums, int k) {
        vector<long long> res = { nums[node], nums[node] ^ k };
        for (int child : adj[node]) {
            if (child == parent) continue;

            vector<long long> cur = dfs(child, node, nums, k);
            vector<long long> tmp(2);
            tmp[0] = max(res[0] + cur[0], res[1] + cur[1]);
            tmp[1] = max(res[1] + cur[0], res[0] + cur[1]);
            res = tmp;
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 以 dfs(0, 0, nums, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Since we must XOR an even number of nodes, we can ignore the tree structure entirely and treat this as a selection problem. For each node, we decide whether to XOR it or not, while tracking whether we have selected an odd or even count so far. This naturally leads to a DP formulation where the state is the current index and the parity of nodes XORed.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-maximum-sum-of-node-values.md
namespace method3 {
class Solution {
    vector<vector<long long>> dp;

public:
    long long maximumValueSum(vector<int>& nums, int k, vector<vector<int>>& edges) {
        int n = nums.size();
        dp.assign(n + 1, vector<long long>(2, LLONG_MIN));
        dp[n][0] = 0;
        dp[n][1] = INT_MIN;

        return dfs(0, 0, nums, k);
    }

private:
    long long dfs(int i, int xorCnt, vector<int>& nums, int k) {
        if (dp[i][xorCnt] != LLONG_MIN) {
            return dp[i][xorCnt];
        }

        long long res = nums[i] + dfs(i + 1, xorCnt, nums, k);
        res = max(res, (nums[i] ^ k) + dfs(i + 1, xorCnt ^ 1, nums, k));
        return dp[i][xorCnt] = res;
    }
};
}

using Solution = method1::Solution;
