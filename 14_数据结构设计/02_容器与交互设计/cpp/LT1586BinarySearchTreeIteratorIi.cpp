// LeetCode 1586 · 二叉搜索树迭代器 II / Binary Search Tree Iterator II · Medium
// 配套笔记  ../LT_1586_数据结构设计_二叉搜索树迭代器_II.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1617
// https://leetcode.cn/problems/binary-search-tree-iterator-ii/
// 中序遍历 + 数组、显式栈中序遍历 + 数组、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序遍历 + 数组
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。 中序遍历把 BST 展成有序数组，用下标 $i$ 表示当前位置。前进、后退都是 $i\pm 1$，判空即比较边界。初始化线性，之后每次操作常数时间。
// 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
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
class BSTIterator {
public:
    BSTIterator(TreeNode* root) {
        dfs(root);
        n = nums.size();
    }

    bool hasNext() {
        return i < n - 1;
    }

    int next() {
        return nums[++i];
    }

    bool hasPrev() {
        return i > 0;
    }

    int prev() {
        return nums[--i];
    }

private:
    vector<int> nums;
    int i = -1;
    int n;

    void dfs(TreeNode* root) {
        if (!root) {
            return;
        }
        dfs(root->left);
        nums.push_back(root->val);
        dfs(root->right);
    }
};

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator* obj = new BSTIterator(root);
 * bool param_1 = obj->hasNext();
 * int param_2 = obj->next();
 * bool param_3 = obj->hasPrev();
 * int param_4 = obj->prev();
 */
}

// 解法 2 · 显式栈中序遍历 + 数组
// 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。先把整棵树展成有序数组，再用下标移动，在较短的树上是对的。 结点个数可达 $10^5$。左链使这次中序按结点个数递归，调用栈会溢出。 二叉搜索树的中序次序就是结点值的非降序。每个结点先走完左子树，再记下自己，再走右子树，不需要返回值。 因此用显式栈做中序遍历，把结点值写入 $nums$。指针 $i$ 初值为 $-1$。 $next$ 和 $prev$ 分别把 $i$ 加一或减一后返回 $nums[i]$，是否还能移动则比较 $i$ 与数组边界。
// 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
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
class BSTIterator {
public:
    BSTIterator(TreeNode* root) {
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            if (state == 0) {
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            nums.push_back(node->val);
            stk.emplace_back(node->right, 0);
        }
        n = nums.size();
    }

    bool hasNext() {
        return i < n - 1;
    }

    int next() {
        return nums[++i];
    }

    bool hasPrev() {
        return i > 0;
    }

    int prev() {
        return nums[--i];
    }

private:
    vector<int> nums;
    int i = -1;
    int n = 0;
};

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator* obj = new BSTIterator(root);
 * bool param_1 = obj->hasNext();
 * int param_2 = obj->next();
 * bool param_3 = obj->hasPrev();
 * int param_4 = obj->prev();
 */
}

// 解法 3 · 栈与位运算
// 时间 Constructor: O(h) hasNext(): O(1) next(): O(h) hasPrev(): O(1) prev(): O(h)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
namespace method3 {
class BSTIterator {
 public:
  BSTIterator(TreeNode* root) {
    pushLeftsUntilNull(root);
  }

  bool hasNext() {
    return !nexts.empty();
  }

  int next() {
    auto [root, fromNext] = nexts.top();
    nexts.pop();
    if (fromNext)
      pushLeftsUntilNull(root->right);
    prevsAndCurr.push(root);
    return root->val;
  }

  bool hasPrev() {
    return prevsAndCurr.size() > 1;
  }

  int prev() {
    nexts.push({prevsAndCurr.top(), /*fromNext=*/false});
    prevsAndCurr.pop();
    return prevsAndCurr.top()->val;
  }

 private:
  stack<TreeNode*> prevsAndCurr;
  stack<pair<TreeNode*, /*fromNext=*/bool>> nexts;

  void pushLeftsUntilNull(TreeNode* root) {
    while (root != nullptr) {
      nexts.push({root, /*fromtNext=*/true});
      root = root->left;
    }
  }
};
}

using BSTIterator = method1::BSTIterator;
