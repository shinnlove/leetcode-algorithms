// LeetCode 1028 · 从先序遍历还原二叉树 / Recover a Tree From Preorder Traversal · Hard
// 配套笔记  ../LT_1028_二叉树与多叉树_从先序遍历还原二叉树.md
// 深度栈重建前序树：连续短横线数表示深度。弹栈到该深度后，栈顶是父节点，先填左子再填右子；多位数字完整读取，不能按单字符当节点值。
// 手算样例 1（参数列表 → 参考结果）  ["1-2--3--4-5--6--7"] → [1,2,5,3,4,6,7]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #765
// https://leetcode.cn/problems/recover-a-tree-from-preorder-traversal/
// 逐项迭代
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1028.%20Recover%20a%20Tree%20From%20Preorder%20Traversal
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1028.%20Recover%20a%20Tree%20From%20Preorder%20Traversal
namespace method1 {
class Solution {
 public:
  TreeNode* recoverFromPreorder(string traversal) {
    int i = 0;
    return recoverFromPreorder(traversal, 0, i);
  }

 private:
  TreeNode* recoverFromPreorder(const string& traversal, int depth, int& i) {
    int nDashes = 0;
    while (i + nDashes < traversal.length() && traversal[i + nDashes] == '-')
      ++nDashes;
    if (nDashes != depth)
      return nullptr;

    i += depth;
    const int start = i;
    while (i < traversal.length() && isdigit(traversal[i]))
      ++i;

    return new TreeNode(stoi(traversal.substr(start, i - start)),
                        recoverFromPreorder(traversal, depth + 1, i),
                        recoverFromPreorder(traversal, depth + 1, i));
  }
};
}

// 解法 2 · 显式栈实现
// 先按深度把序列拆成节点再递归挂左右孩子可以得到树， $n≤ 1000$ 可行，但要反复切分字符串。先序加上深度意味着：新节点的父结点是深度恰好比它小 $1$ 的最近节点，也就是当前栈中深度为 $d-1$ 的栈顶。 从左到右解析连续的 `-` 作为深度、数字作为权值；栈中节点深度等于其下标，新节点入栈前弹出所有深度不小于它的节点，再挂到新的栈顶左侧或右侧。 扫完后栈底即为根。实现里用栈大小表示深度，与序列中的短横线计数对齐。
// 逐节点栈解析为 O(n) 时间、O(n) 空间；若每次递归切分/搜索数组，偏斜输入可到 O(n²)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1028.Recover%20a%20Tree%20From%20Preorder%20Traversal/README.md
namespace method2 {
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
    TreeNode* recoverFromPreorder(string S) {
        stack<TreeNode*> st;
        int depth = 0;
        int num = 0;
        for (int i = 0; i < S.length(); ++i) {
            if (S[i] == '-') {
                depth++;
            } else {
                num = 10 * num + S[i] - '0';
            }
            if (i + 1 >= S.length() || (isdigit(S[i]) && S[i + 1] == '-')) {
                TreeNode* newNode = new TreeNode(num);
                // 边界自测  令 st.size() 恰好等于 depth，不会进入循环体。若改变比较符号，最小反例是什么？
                while (st.size() > depth) {
                    st.pop();
                }
                if (!st.empty()) {
                    if (st.top()->left == nullptr) {
                        st.top()->left = newNode;
                    } else {
                        st.top()->right = newNode;
                    }
                }
                st.push(newNode);
                depth = 0;
                num = 0;
            }
        }
        TreeNode* res;
        while (!st.empty()) {
            res = st.top();
            st.pop();
        }
        return res;
    }
};
}

using Solution = method1::Solution;
