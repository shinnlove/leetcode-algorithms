// LeetCode 508 · 出现次数最多的子树元素和 / Most Frequent Subtree Sum · Medium
// 配套笔记  ../LT_0508_二叉树与多叉树_出现次数最多的子树元素和.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,-3]] → [2,-3,4]
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1580
// https://leetcode.cn/problems/most-frequent-subtree-sum/
// 哈希表 + DFS、哈希表 + 显式栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + DFS
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 子树和 = 左子树和 + 右子树和 + 根值，必须先得到两棵子树的和。若对每个节点再扫一遍子树，会重复累加。 后序 DFS 在回溯时算出当前子树和，并用哈希表统计每个和出现的次数。全部节点处理完后，取出现次数最大的那些和。一次遍历同时完成求和与计数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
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
    vector<int> findFrequentTreeSum(TreeNode* root) {
        unordered_map<int, int> cnt;
        int mx = 0;
        function<int(TreeNode*)> dfs = [&](TreeNode* root) -> int {
            if (!root) {
                return 0;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            int s = root->val + dfs(root->left) + dfs(root->right);
            mx = max(mx, ++cnt[s]);
            return s;
        };
        dfs(root);
        vector<int> ans;
        for (const auto& [k, v] : cnt) {
            if (v == mx) {
                ans.push_back(k);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希表 + 显式栈
// 子树和等于左子树和、右子树和与根值之和，必须先得到两棵子树的和。若对每个结点再扫一遍子树，会重复累加。后序递归在回溯时计算当前和，在较短的树上是对的。 结点个数可达 $10^4$。左链使这次后序按结点个数递归，调用栈会溢出。 每个结点的和只由左右子树的和决定，所以必须先处理孩子，再处理父亲。出现次数可以边走边记在哈希表里。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子；退出时用左右子树和算出当前和，写入哈希表。全部结点处理完后，取出出现次数最大的那些和。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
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
    vector<int> findFrequentTreeSum(TreeNode* root) {
        unordered_map<int, int> cnt;
        unordered_map<TreeNode*, int> sub;
        int mx = 0;
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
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
            int l = node->left ? sub[node->left] : 0;
            int r = node->right ? sub[node->right] : 0;
            int s = node->val + l + r;
            // mx 是滚动维护的历史最大值。新候选 ++cnt[s] 不能改进时保留原值。
            mx = max(mx, ++cnt[s]);
            sub[node] = s;
        }
        vector<int> ans;
        for (const auto& [k, v] : cnt) {
            if (v == mx) {
                ans.push_back(k);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 深度优先搜索、哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/508.%20Most%20Frequent%20Subtree%20Sum
namespace method3 {
class Solution {
 public:
  vector<int> findFrequentTreeSum(TreeNode* root) {
    vector<int> ans;
    unordered_map<int, int> count;
    int maxCount = 0;

    sumDownFrom(root, count);

    for (const auto& [_, freq] : count)
      // 1. maxCount 是滚动维护的历史最大值。新候选 freq 不能改进时保留原值。
      maxCount = max(maxCount, freq);

    for (const auto& [sum, freq] : count)
      if (freq == maxCount)
        ans.push_back(sum);

    return ans;
  }

 private:
  int sumDownFrom(TreeNode* root, unordered_map<int, int>& count) {
    // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return 0;

    const int sum = root->val + sumDownFrom(root->left, count) +
                    sumDownFrom(root->right, count);
    ++count[sum];
    return sum;
  }
};
}

using Solution = method1::Solution;
