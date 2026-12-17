// LeetCode 919 · 完全二叉树插入器 / Complete Binary Tree Inserter · Medium
// 配套笔记  ../LT_0919_数据结构设计_完全二叉树插入器.md
// 手算样例 1（参数列表 → 参考结果）  [["CBTInserter","insert","insert","get_root"],[[[1,2]],[3],[4],[]]] → [null,1,2,[1,2,3,4]]
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1283
// https://leetcode.cn/problems/complete-binary-tree-inserter/
// BFS、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 完全二叉树插入总是填最左空位。每次从根层序寻找空位，插入次数较多时会重复遍历已满的节点。层序把节点存进数组后，下标满足堆性质：新节点的父节点在 $(sz-1)//2$，插入与取根均为常数时间。
// 时间复杂度方面，初始化时需要 O(n) 的时间，插入节点和获取根节点的时间复杂度均为 O(1)。空间复杂度为 O(n)。其中 n 为树中节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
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
class CBTInserter {
public:
    CBTInserter(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        while (q.size()) {
            for (int i = q.size(); i; --i) {
                auto node = q.front();
                q.pop();
                tree.push_back(node);
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
        }
    }

    int insert(int val) {
        auto p = tree[(tree.size() - 1) / 2];
        auto node = new TreeNode(val);
        tree.push_back(node);
        if (!p->left) {
            p->left = node;
        } else {
            p->right = node;
        }
        return p->val;
    }

    TreeNode* get_root() {
        return tree[0];
    }

private:
    vector<TreeNode*> tree;
};

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter* obj = new CBTInserter(root);
 * int param_1 = obj->insert(val);
 * TreeNode* param_2 = obj->get_root();
 */
}

// 解法 2 · 逐项维护状态
// 时间 Constructor: O(n) insert(v: int) get_root(): O(1)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
namespace method2 {
class CBTInserter {
 public:
  CBTInserter(TreeNode* root) {
    tree.push_back(root);
    for (int i = 0; i < tree.size(); ++i) {
      TreeNode* node = tree[i];
      if (node->left)
        tree.push_back(node->left);
      if (node->right)
        tree.push_back(node->right);
    }
  }

  int insert(int v) {
    const int n = tree.size();
    tree.push_back(new TreeNode(v));
    auto& parent = tree[(n - 1) / 2];
    if (n % 2 == 1)
      parent->left = tree.back();
    else
      parent->right = tree.back();
    return parent->val;
  }

  TreeNode* get_root() {
    return tree[0];
  }

 private:
  vector<TreeNode*> tree;
};
}

using CBTInserter = method1::CBTInserter;
