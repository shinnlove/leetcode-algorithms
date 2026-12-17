// LeetCode 449 · 序列化和反序列化二叉搜索树 / Serialize and Deserialize BST · Medium
// 配套笔记  ../LT_0449_二叉树与多叉树_序列化和反序列化二叉搜索树.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,1,3]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1052
// https://leetcode.cn/problems/serialize-and-deserialize-bst/
// 先序遍历、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0449.Serialize%20and%20Deserialize%20BST/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/449.%20Serialize%20and%20Deserialize%20BST
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 先序遍历
// 普通二叉树序列化需要空结点占位。BST 的中序已知有序，先序遍历加上值域即可唯一还原，不必存空标记。 序列化只写先序值。反序列化维护区间 $[mi,mx]$：下一个值落在区间内才建结点，并分别对左子树 $(mi,x)$、右子树 $(x,mx)$ 递归。 先序保证下一个合法值一定是当前子树的根；越界则该子树为空，指针不前进。 题目给定的是二叉搜索树，我们知道二叉搜索树的中序遍历是有序的，而通过“先序遍历”和“中序遍历”可以唯一确定一棵二叉树，所以我们可以通过先序遍历的结果和中序遍历的结果来唯一确定一棵二叉搜索树。 在 `serialize` 方法中，我们使用先序遍历的方式将二叉搜索树序列化为空格分隔的字符串，然后在 `deserialize` 方法中，我们将字符串按空格分割为数组，然后使用递归的方式来构建二叉搜索树。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0449.Serialize%20and%20Deserialize%20BST/README.md
namespace method1 {
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Codec {
public:
    // Encodes a tree to a single string.
    string serialize(TreeNode* root) {
        if (!root) {
            return "";
        }
        string data = "";
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            data += to_string(root->val) + " ";
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->left);
            dfs(root->right);
        };
        dfs(root);
        data.pop_back();
        return data;
    }

    // Decodes your encoded data to tree.
    TreeNode* deserialize(string data) {
        if (data.empty()) {
            return nullptr;
        }
        vector<int> nums = split(data, ' ');
        int i = 0;
        function<TreeNode*(int, int)> dfs = [&](int mi, int mx) -> TreeNode* {
            if (i == nums.size() || nums[i] < mi || nums[i] > mx) {
                return nullptr;
            }
            int x = nums[i++];
            TreeNode* root = new TreeNode(x);
            root->left = dfs(mi, x);
            // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root->right = dfs(x, mx);
            return root;
        };
        return dfs(INT_MIN, INT_MAX);
    }

    vector<int> split(const string& s, char delim) {
        vector<int> tokens;
        stringstream ss(s);
        string token;
        while (getline(ss, token, delim)) {
            tokens.push_back(stoi(token));
        }
        return tokens;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec* ser = new Codec();
// Codec* deser = new Codec();
// string tree = ser->serialize(root);
// TreeNode* ans = deser->deserialize(tree);
// return ans;
}

// 解法 2 · BFS
// 时间 Constructor: O(1) serialize(root: TreeNode): O(n) deserialize(data: str): O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/449.%20Serialize%20and%20Deserialize%20BST
namespace method2 {
class Codec {
 public:
  // Encodes a tree to a single string.
  string serialize(TreeNode* root) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return "";
    string s;
    serialize(root, s);
    return s;
  }

  // Decodes your encoded data to tree.
  TreeNode* deserialize(string data) {
    if (data.empty())
      return nullptr;

    istringstream iss(data);
    queue<int> q;

    for (string s; iss >> s;)
      q.push(stoi(s));

    return deserialize(INT_MIN, INT_MAX, q);
  }

 private:
  void serialize(TreeNode* root, string& s) {
    if (root == nullptr)
      return;
    s += to_string(root->val) + " ";
    serialize(root->left, s);
    serialize(root->right, s);
  }

  TreeNode* deserialize(int mn, int mx, queue<int>& q) {
    if (q.empty())
      return nullptr;

    const int val = q.front();
    if (val < mn || val > mx)
      return nullptr;

    q.pop();
    TreeNode* root = new TreeNode(val);
    root->left = deserialize(mn, val, q);
    root->right = deserialize(val, mx, q);
    return root;
  }
};
}

using Codec = method1::Codec;
