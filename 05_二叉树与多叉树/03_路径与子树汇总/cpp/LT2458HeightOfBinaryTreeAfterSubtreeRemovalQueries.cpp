// LeetCode 2458 · 移除子树后的二叉树高度 / Height of Binary Tree After Subtree Removal Queries · Hard
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1280
// https://leetcode.cn/problems/height-of-binary-tree-after-subtree-removal-queries/
// 两次 DFS、DFS、记忆化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次 DFS
// 每次删除一个非根子树后问树高， $n ≤ 10^5$、 $q ≤ 10^4$，不能每次重算。删去 $x$ 后的高度，是根到其他叶子的最长链，等于「经过 $x$ 的兄弟侧」与「祖先上其他分叉」的较大者。 第一次 DFS 记下每棵子树高度 $d$。第二次带着「删除当前点后的高度 $rest$」下行：进入左子时， $rest$ 与「当前深度 $+$ 右子高度」取大；右子对称。结果写入 $res[val]$。
// 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是树的节点数和查询数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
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
    vector<int> treeQueries(TreeNode* root, vector<int>& queries) {
        unordered_map<TreeNode*, int> d;
        function<int(TreeNode*)> f = [&](TreeNode* root) -> int {
            if (!root) return 0;
            int l = f(root->left), r = f(root->right);
            d[root] = 1 + max(l, r);
            return d[root];
        };
        f(root);
        vector<int> res(d.size() + 1);
        function<void(TreeNode*, int, int)> dfs = [&](TreeNode* root, int depth, int rest) {
            if (!root) return;
            ++depth;
            res[root->val] = rest;
            dfs(root->left, depth, max(rest, depth + d[root->right]));
            dfs(root->right, depth, max(rest, depth + d[root->left]));
        };
        dfs(root, -1, 0);
        vector<int> ans;
        for (int v : queries) ans.emplace_back(res[v]);
        return ans;
    }
};
}

// 解法 2 · DFS、记忆化
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
namespace method2 {
class Solution {
 public:
  vector<int> treeQueries(TreeNode* root, vector<int>& queries) {
    vector<int> ans;

    dfs(root, 0, 0);

    for (const int query : queries)
      ans.push_back(valToMaxHeight[query]);

    return ans;
  }

 private:
  // valToMaxHeight[val] := the maximum height without the node with `val`
  unordered_map<int, int> valToMaxHeight;
  // valToHeight[val] := the height of the node with `val`
  unordered_map<int, int> valToHeight;

  int height(TreeNode* root) {
    if (root == nullptr)
      return 0;
    if (const auto it = valToHeight.find(root->val); it != valToHeight.cend())
      return it->second;
    return valToHeight[root->val] =
               (1 + max(height(root->left), height(root->right)));
  }

  // maxHeight := the maximum height without the current node `root`
  void dfs(TreeNode* root, int depth, int maxHeight) {
    if (root == nullptr)
      return;
    valToMaxHeight[root->val] = maxHeight;
    dfs(root->left, depth + 1, max(maxHeight, depth + height(root->right)));
    dfs(root->right, depth + 1, max(maxHeight, depth + height(root->left)));
  }
};
}

// 解法 3 · 显式栈深搜
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/height-of-binary-tree-after-subtree-removal-queries.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// iterative dfs
class Solution {
public:
    vector<int> treeQueries(TreeNode* root, vector<int>& queries) {
        unordered_map<int, pair<int, int>> top;
        unordered_map<int, int> depth, height;
        const auto& iter_dfs = [&]() {
            vector<tuple<int, TreeNode *, int>> stk = {{1, root, 0}};
            while (!empty(stk)) {
                const auto [step, curr, d] = stk.back(); stk.pop_back();
                if (step == 1) {
                    if (!curr) {
                        continue;
                    }
                    stk.emplace_back(2, curr, d);
                    stk.emplace_back(1, curr->right, d + 1);
                    stk.emplace_back(1, curr->left, d + 1);
                } else if (step == 2) {
                    const int h = 1 + max(curr->left ? height[curr->left->val] : 0,
                                          curr->right ? height[curr->right->val] : 0);
                    if (h > top[d].first) {
                        top[d].second = top[d].first;
                        top[d].first = h;
                    } else if (h > top[d].second) {
                        top[d].second = h;
                    }
                    depth[curr->val] = d;
                    height[curr->val] = h;
                }
            }
        };

        iter_dfs();
        vector<int> result;
        for (const auto& q: queries) {
            result.emplace_back((depth[q] - 1) + (height[q] != top[depth[q]].first ? top[depth[q]].first : top[depth[q]].second));
        }
        return result;
    }
};
}

using Solution = method1::Solution;
