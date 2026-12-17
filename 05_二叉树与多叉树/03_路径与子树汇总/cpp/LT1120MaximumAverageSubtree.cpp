// LeetCode 1120 · 子树的最大平均值 / Maximum Average Subtree · Medium
// 配套笔记  ../LT_1120_二叉树与多叉树_子树的最大平均值.md
// 手算样例 1（参数列表 → 参考结果）  [[5,6,1]] → 6.0
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1711
// https://leetcode.cn/problems/maximum-average-subtree/
// 递归、Postorder Traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1120.Maximum%20Average%20Subtree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-average-subtree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 子树平均值依赖该子树的结点之和与结点数，二者都需自底向上汇总。若对每个结点再扫一遍子树，总时间达平方级。 一次后序 DFS 返回 $(\text{和}, \text{个数})$，当前结点的平均值即可当场更新全局答案，再把二者交给父结点。整棵树只遍历一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1120.Maximum%20Average%20Subtree/README.md
namespace method1 {
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    double maximumAverageSubtree(TreeNode* root) {
        double ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pair<int, int> {
            if (!root) {
                return {0, 0};
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto [ls, ln] = dfs(root->left);
            auto [rs, rn] = dfs(root->right);
            int s = root->val + ls + rs;
            int n = 1 + ln + rn;
            // 2. ans 是滚动维护的历史最大值。新候选 s * 1.0 / n 不能改进时保留原值。
            ans = max(ans, s * 1.0 / n);
            return {s, n};
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · Postorder Traversal
// To find the subtree with the maximum average, we need to know each subtree's sum and node count. A key observation is that a subtree's values depend entirely on its children's values. This makes postorder traversal the natural choice: we process children first, then use their results to compute the parent's values. For each node, we track three things: the number of nodes in its subtree, the sum of values in its subtree, an…
// 时间: O(N) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-average-subtree.md
namespace method2 {
class Solution {
public:
    double maximumAverageSubtree(TreeNode* root) {
        return maxAverage(root).maxAverage;
    }

private:
    struct State {
        // count of nodes in the subtree
        int nodeCount;

        // sum of values in the subtree
        int valueSum;

        // max average found in the subtree
        double maxAverage;
    };

    State maxAverage(TreeNode* root) {
        if (!root) return {0, 0, 0};

        // postorder traversal, solve for both child nodes first.
        State left = maxAverage(root->left);
        State right = maxAverage(root->right);

        // now find nodeCount, valueSum and maxAverage for current node `root`
        int nodeCount = left.nodeCount + right.nodeCount + 1;
        int sum = left.valueSum + right.valueSum + root->val;
        double maxAverage = max(
                (1.0 * (sum)) / nodeCount, // average for current node
                max(right.maxAverage, left.maxAverage) // max average from child nodes
        );

        return {nodeCount, sum, maxAverage};
    }
};
}

// 解法 3 · 深度优先搜索
// 1. 给每个节点定义一个`pair<int, int>`，第一个位置表示以该节点为根的子树值的和，第二个位置表示子树的节点数； 2. 自顶向上的累加每个节点的这两个数值； 3. 子树平均数是和/节点，使用一个全局变量来存储； 3. 使用字典做记忆化搜索，用来加速 C++代码如下：
// 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1100-1199/1120.%20Maximum%20Average%20Subtree%20%E5%AD%90%E6%A0%91%E7%9A%84%E6%9C%80%E5%A4%A7%E5%B9%B3%E5%9D%87%E5%80%BC.md
namespace method3 {
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    double maximumAverageSubtree(TreeNode* root) {
        double res = -1;
        dfs(root, res);
        return res;
    }
    pair<int, int> dfs(TreeNode* root, double& min_avg) {
        if (!root) return {0, 0};
        if (m_.count(root)) return m_[root];
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        pair<int, int> left = dfs(root->left, min_avg);
        pair<int, int> right = dfs(root->right, min_avg);
        pair<int, int> cur;
        cur.first += left.first + right.first + root->val;
        cur.second += left.second + right.second + 1;
        // 2. min_avg 是滚动维护的历史最大值。新候选 (double)cur.first / cur.second 不能改进时保留原值。
        min_avg = max(min_avg, (double)cur.first / cur.second);
        m_[root] = cur;
        return cur;
    }
private:
    // 节点 : 子树的和，子树的节点数
    unordered_map<TreeNode*, pair<int, int>> m_;
};
}

using Solution = method1::Solution;
