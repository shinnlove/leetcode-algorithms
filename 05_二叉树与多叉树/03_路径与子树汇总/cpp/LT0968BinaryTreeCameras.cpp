// LeetCode 968 · 监控二叉树 / Binary Tree Cameras · Hard
// 配套笔记  ../LT_0968_二叉树与多叉树_监控二叉树.md
// 摄像头覆盖用后序状态区分未覆盖、有摄像头、已覆盖。
// 手算样例 1（参数列表 → 参考结果）  [[0,0,null,0,0]] → 1
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #396
// https://leetcode.cn/problems/binary-tree-cameras/
// 动态规划（树形 DP）、显式栈上的树形 DP
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划（树形 DP）
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 摄像头覆盖自身、父与子，求最少个数。每个结点的最优依赖于子树状态，需区分“本结点有摄像头 / 被子覆盖 / 未被覆盖”。树形 DP 自底向上返回三种最小值，根不能处于未被覆盖状态。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 接下来，我们设计一个函数 $dfs(root)$，它将返回一个长度为 3 的数组，表示以 $root$ 为根的子树中，三种状态下的最小摄像头数量。那么答案就是 $min(dfs(root)[0], dfs(root)[1])$。 函数 $dfs(root)$ 的计算过程如下： 如果 $root$ 为空，则返回 $[inf, 0, 0]$，其中 $inf$ 表示一个很大的数，它用于表示不可能的情况。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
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
struct Status {
    int a, b, c;
};

class Solution {
public:
    int minCameraCover(TreeNode* root) {
        auto [a, b, _] = dfs(root);
        return min(a, b);
    }

    Status dfs(TreeNode* root) {
        if (!root) {
            return {1 << 29, 0, 0};
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        auto [la, lb, lc] = dfs(root->left);
        auto [ra, rb, rc] = dfs(root->right);
        int a = 1 + min({la, lb, lc}) + min({ra, rb, rc});
        int b = min({la + ra, la + rb, lb + ra});
        int c = lb + rb;
        return {a, b, c};
    };
};
}

// 解法 2 · 显式栈上的树形 DP
// 摄像头覆盖自身、父结点与子结点，最少个数取决于每个结点怎么放置。自底向上区分三种状态：本结点有摄像头、被子结点覆盖、未被覆盖。在较短的树上，递归返回这三种最小值，根不能停在未被覆盖的状态。 结点个数可达 $1000$。左链使这次后序遍历按结点个数递归，调用栈会溢出。 每个结点的三种状态只由左右子树的三种状态决定，所以必须先处理孩子，再处理父亲。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子，退出时按原来的三个式子写入该结点的状态。根的答案取前两个状态的较小值。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 空结点对应 $(inf, 0, 0)$，其中 $inf$ 是一个很大的数，表示不可能的情况。 我们用显式栈对二叉树做后序遍历。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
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
    int minCameraCover(TreeNode* root) {
        if (!root) {
            return 0;
        }
        const int inf = 1 << 29;
        unordered_map<TreeNode*, array<int, 3>> sub;
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.emplace_back(node, 1);
                if (node->right) {
                    stk.emplace_back(node->right, 0);
                }
                if (node->left) {
                    stk.emplace_back(node->left, 0);
                }
                continue;
            }
            array<int, 3> l = node->left ? sub[node->left] : array<int, 3>{inf, 0, 0};
            array<int, 3> r = node->right ? sub[node->right] : array<int, 3>{inf, 0, 0};
            int a = 1 + min({l[0], l[1], l[2]}) + min({r[0], r[1], r[2]});
            int b = min({l[0] + r[0], l[0] + r[1], l[1] + r[0]});
            int c = l[1] + r[1];
            sub[node] = {a, b, c};
        }
        auto ans = sub[root];
        return min(ans[0], ans[1]);
    }
};
}

// 解法 3 · 深度优先搜索
// 以 dfs(root, &result) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-cameras.cpp
namespace method3 {
// Time:  O(n)
// Space: O(h)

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
    int minCameraCover(TreeNode* root) {
        int result = 0;
        if (dfs(root, &result) == UNCOVERED) {
            ++result;
        }
        return result;
    }

private:
    int dfs(TreeNode* root, int *result) {
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        int left = root->left ? dfs(root->left, result) : COVERED;
        int right = root->right ? dfs(root->right, result) : COVERED;
        if (left == UNCOVERED || right == UNCOVERED) {
            ++(*result);
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return UNCOVERED;
    }
    
    enum NODE {
        UNCOVERED, COVERED, CAMERA
    };
};
}

using Solution = method1::Solution;
