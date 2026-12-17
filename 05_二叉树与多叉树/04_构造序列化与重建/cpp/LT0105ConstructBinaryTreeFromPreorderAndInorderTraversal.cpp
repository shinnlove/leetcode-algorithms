// LeetCode 105 · 从前序与中序遍历序列构造二叉树 / Construct Binary Tree from Preorder and Inorder Traversal · Medium
// 配套笔记  ../LT_0105_二叉树与多叉树_从前序与中序遍历序列构造二叉树.md
// 前序定根，中序定左右子树范围。
// 手算样例 1（参数列表 → 参考结果）  [[3,9,20,15,7],[9,3,15,20,7]] → [3,9,20,null,null,15,7]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #73
// https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
// 中序位置表分段重建、前序入栈，中序游标控制弹栈、双游标递归，以祖先值作中序停止标记
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0105.Construct%20Binary%20Tree%20from%20Preorder%20and%20Inorder%20Traversal/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序位置表分段重建
// 以 dfs(i + 1, j, k - j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 前序给出根的出现顺序，中序给出每个根左右子树的分界。每次在中序里线性扫描根的位置，总时间可达 $O(n^2)$； $n ≤ 3000$ 偏紧。 题目保证节点值互不相同，因此中序位置可以预处理进哈希表，查找变为 $O(1)$。前序区间的首元素是根，中序中该值左侧是左子树、右侧是右子树，长度确定后再递归构造两段。 前序序列的第一个节点 $preorder[0]$ 为根节点，我们在中序序列中找到根节点的位置 $k$，可以将中序序列划分为左子树 $inorder[0..k]$ 、右子树 $inorder[k+1..]$。 通过左右子树的区间，可以计算出左、右子树节点的个数，假设为 $a$ 和 $b$。然后在前序节点中，从根节点往后的 $a$ 个节点为左子树，再往后的 $b$ 个节点为右子树。 因此，我们设计一个函数 $dfs(i, j, n)$，其中 $i$ 和 $j$ 分别表示前序序列和中序序列的起始位置，而 $n$ 表示节点个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0105.Construct%20Binary%20Tree%20from%20Preorder%20and%20Inorder%20Traversal/README.md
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
    TreeNode* buildTree(vector<int>& preorder, vector<int>& inorder) {
        int n = preorder.size();
        unordered_map<int, int> d;
        for (int i = 0; i < n; ++i) {
            d[inorder[i]] = i;
        }
        function<TreeNode*(int, int, int)> dfs = [&](int i, int j, int n) -> TreeNode* {
            if (n <= 0) {
                return nullptr;
            }
            int v = preorder[i];
            int k = d[v];
            TreeNode* l = dfs(i + 1, j, k - j);
            TreeNode* r = dfs(i + 1 + k - j, k + 1, n - 1 - (k - j));
            return new TreeNode(v, l, r);
        };
        return dfs(0, 0, n);
    }
};
}

// 解法 2 · 前序入栈，中序游标控制弹栈
// 若栈顶还不是当前中序值，下一个前序元素是其左孩子。连续弹出已经在中序中出现的祖先后，新节点接在最后弹出节点的右侧。
// 时间 O(n)，栈 O(h)。
// 本版依据题面独立实现
namespace method2 {
class Solution {
public:
    TreeNode* buildTree(vector<int>& pre,vector<int>& in){
        if(pre.empty())return nullptr;auto* root=new TreeNode(pre[0]);vector<TreeNode*>s{root};int at=0;
        for(int i=1;i<pre.size();i++){auto*u=s.back();auto*c=new TreeNode(pre[i]);
            if(u->val!=in[at])u->left=c;else{while(!s.empty()&&s.back()->val==in[at]){u=s.back();s.pop_back();at++;}u->right=c;}
            s.push_back(c);}return root;
    }
};
}

// 解法 3 · 双游标递归，以祖先值作中序停止标记
// 前序游标供给新根，中序游标遇到该子树的停止值便返回。完成左子树后消费当前根的中序位置，再沿用上一层的停止值进入右侧。依赖题面节点值唯一。
// 时间 O(n)，额外 O(h) 调用栈，省去位置哈希表。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    int p=0,t=0;
    TreeNode* build(vector<int>&pre,vector<int>&in,long long stop){
        if(p==pre.size() || (t<in.size()&&in[t]==stop))return nullptr;
        int v=pre[p++];auto*u=new TreeNode(v);u->left=build(pre,in,v);t++;u->right=build(pre,in,stop);return u;
    }
    TreeNode* buildTree(vector<int>& pre,vector<int>& in){p=t=0;return build(pre,in,LLONG_MIN);}
};
}

using Solution = method1::Solution;
