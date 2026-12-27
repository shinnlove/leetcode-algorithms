// LeetCode 129 · 求根节点到叶节点数字之和 / Sum Root to Leaf Numbers · Medium
// 配套笔记  ../LT_0129_二叉树与多叉树_求根节点到叶节点数字之和.md
// 传递十进制路径值，叶子结算。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 25
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #182
// https://leetcode.cn/problems/sum-root-to-leaf-numbers/
// DFS、广度优先搜索、Morris Traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(root, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 进入节点前，s 表示到父节点的数字。追加当前位后，只有叶子才返回一个完整数字。
// 时间 O(n)，递归栈 O(h)，h 为树高。连续改数字的追问见本文件的 sumAfterUpdates。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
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
    int sumNumbers(TreeNode* root) {
        function<int(TreeNode*, int)> dfs = [&](TreeNode* root, int s) -> int {
            if (!root) return 0;
            s = s * 10 + root->val;
            if (!root->left && !root->right) return s;
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root->left, s) + dfs(root->right, s);
        };
        return dfs(root, 0);
    }
};
}

// 解法 2 · 广度优先搜索
// Instead of going deep first, we can process the tree level by level using a queue. Each entry in the queue stores both a node and the number accumulated along the path to reach that node. When we dequeue a leaf node, we add its accumulated number to the total. BFS ensures we visit all nodes while tracking each path's value independently.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
namespace method2 {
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
    int sumNumbers(TreeNode* root) {
        int res = 0;
        queue<pair<TreeNode*, int>> q;
        q.push({root, 0});
        while (!q.empty()) {
            auto [cur, num] = q.front();q.pop();
            num = num * 10 + cur->val;
            if (!cur->left && !cur->right) {
                // 本轮对 res 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                res += num;
                continue;
            }

            if (cur->left) q.push({cur->left, num});
            if (cur->right) q.push({cur->right, num});
        }

        return res;
    }
};
}

// 解法 3 · Morris Traversal
// Morris traversal allows us to traverse the tree without using extra space for a stack or recursion. It temporarily modifies the tree by creating links from predecessors back to their successors. The challenge here is tracking the accumulated number: when we return to a node via a temporary link, we need to "undo" the digits we added while going down the left subtree. We track the number of steps taken to reach the predecess…
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
namespace method3 {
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
    int sumNumbers(TreeNode* root) {
        int res = 0, num = 0;
        int power[10] = {1};
        for (int i = 1; i < 10; i++) {
            power[i] = power[i - 1] * 10;
        }

        TreeNode* cur = root;
        while (cur) {
            if (!cur->left) {
                num = num * 10 + cur->val;
                if (!cur->right) res += num;
                cur = cur->right;
            } else {
                TreeNode* prev = cur->left;
                int steps = 1;
                while (prev->right && prev->right != cur) {
                    prev = prev->right;
                    steps++;
                }

                if (!prev->right) {
                    prev->right = cur;
                    num = num * 10 + cur->val;
                    cur = cur->left;
                } else {
                    prev->right = nullptr;
                    if (!prev->left) res += num;
                    num /= power[steps];
                    cur = cur->right;
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;

// Follow-up · 节点 ID 唯一，更新累积生效，树形固定。每次输出保证在 int 范围内。
namespace followup {
struct DigitNode {
    int nodeId, digit;
    DigitNode *left = nullptr, *right = nullptr;
    DigitNode(int id, int d) : nodeId(id), digit(d) {}
};

vector<int> sumAfterUpdates(DigitNode* root, const vector<array<int, 2>>& updates) {
    unordered_map<int, DigitNode*> treeNodeMap;
    unordered_map<int, long long> weightMap;
    long long total = 0;
    function<long long(DigitNode*)> build = [&](DigitNode* node) -> long long {
        if (!node) return 0;
        bool leaf = !node->left && !node->right;
        long long w = leaf ? 1 : 10LL * (build(node->left) + build(node->right));
        treeNodeMap[node->nodeId] = node;
        weightMap[node->nodeId] = w;
        total += node->digit * w;
        return w;
    };

    build(root);
    vector<int> result;
    result.reserve(updates.size());
    for (auto [id, next] : updates) {
        DigitNode* node = treeNodeMap.at(id);
        total += (next - node->digit) * weightMap.at(id);
        node->digit = next;
        result.push_back(static_cast<int>(total));
    }
    return result;
}
}  // namespace followup
