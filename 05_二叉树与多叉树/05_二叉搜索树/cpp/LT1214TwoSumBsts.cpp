// LeetCode 1214 · 查找两棵二叉搜索树之和 / Two Sum BSTs · Medium
// 配套笔记  ../LT_1214_二叉树与多叉树_查找两棵二叉搜索树之和.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,4],[1,0,3],5] → true
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1624
// https://leetcode.cn/problems/two-sum-bsts/
// 中序遍历 + 双指针、二分查找、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1214.Two%20Sum%20BSTs/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-bsts.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序遍历 + 双指针
// 在一棵 BST 中查找 $target-x$ 需 $O(n log n)$ 次检索，节点数达 $5000$ 可以接受，但要处理两棵树的配对。中序遍历得到两个有序数组后，问题化为有序数组的两数之和。 两指针分居 $nums[0]$ 左端与 $nums[1]$ 右端：和偏小则左指针右移，和偏大则右指针左移。BST 的中序保证有序，双指针保证线性配对。
// 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两棵树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1214.Two%20Sum%20BSTs/README.md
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
    bool twoSumBSTs(TreeNode* root1, TreeNode* root2, int target) {
        vector<int> nums[2];
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int i) {
            if (!root) {
                return;
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->left, i);
            nums[i].push_back(root->val);
            // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->right, i);
        };
        dfs(root1, 0);
        dfs(root2, 1);
        int i = 0, j = nums[1].size() - 1;
        while (i < nums[0].size() && j >= 0) {
            int x = nums[0][i] + nums[1][j];
            if (x == target) {
                return true;
            }
            if (x < target) {
                ++i;
            } else {
                --j;
            }
        }
        return false;
    }
};
}

// 解法 2 · 二分查找
// Since the second tree is a BST, we can leverage its sorted structure. For each node in the first tree, we compute the complement (`target - node.val`) and use binary search to check if that complement exists in the second tree.
// 时间: O(m · log n) 空间: O(log m + log n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-bsts.md
namespace method2 {
class Solution {
public:
    bool binarySearch(TreeNode* root2, int target2) {
        // 1. 处理 root2 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root2 == nullptr) {
            return false;
        }
        if (root2->val == target2) {
            return true;
        } else if (root2->val > target2) {
            return binarySearch(root2->left, target2);
        } else {
            return binarySearch(root2->right, target2);
        }
    }

    bool dfs(TreeNode* root1, TreeNode* root2, int target) {
        // 2. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root1 == nullptr) {
            return false;
        }
        if (binarySearch(root2, target - root1->val)) {
            return true;
        }
        // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        return dfs(root1->left, root2, target) || dfs(root1->right, root2, target);
    }

    bool twoSumBSTs(TreeNode* root1, TreeNode* root2, int target) {
        return dfs(root1, root2, target);
    }
};
}

// 解法 3 · 哈希集合
// We can trade space for time by storing all values from one tree in a hash set. Then for each value in the other tree, we check if the complement exists in the set in O(1) time.
// 时间: O(m + n) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-bsts.md
namespace method3 {
class Solution {
public:
    void dfs(TreeNode* currNode, unordered_set<int>& nodeSet) {
        // 1. 处理 currNode 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (currNode == nullptr) {
            return;
        }
        // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(currNode->left, nodeSet);
        nodeSet.insert(currNode->val);
        // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(currNode->right, nodeSet);
    }

    bool twoSumBSTs(TreeNode* root1, TreeNode* root2, int target) {
        unordered_set<int> nodeSet1, nodeSet2;
        dfs(root1, nodeSet1);
        dfs(root2, nodeSet2);

        for (int value1 : nodeSet1) {
            if (nodeSet2.count(target - value1)) {
                return true;
            }
        }

        return false;
    }
};
}

using Solution = method1::Solution;
