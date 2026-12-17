// LeetCode 663 · 均匀树划分 / Equal Tree Partition · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1708
// https://leetcode.cn/problems/equal-tree-partition/
// 题解实现、DFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0663.Equal%20Tree%20Partition/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/663.%20Equal%20Tree%20Partition
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 收集子树和并查找总和的一半
// 删一条边使两棵子树节点和相等。枚举每条边再分别求和是平方级。 一次后序得到整树和 $s$；若 $s$ 为奇数则不可能。记下除根以外的所有子树和，存在 $s/2$ 即说明可在该子树处切开。
// 保存各子树和并检查总和一半。时间与辅助空间 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0663.Equal%20Tree%20Partition/README.md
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
    vector<int> seen;

    bool checkEqualTree(TreeNode* root) {
        int s = sum(root);
        if (s % 2 != 0) return false;
        seen.pop_back();
        return count(seen.begin(), seen.end(), s / 2);
    }

    int sum(TreeNode* root) {
        if (!root) return 0;
        int l = sum(root->left), r = sum(root->right);
        int s = l + r + root->val;
        seen.push_back(s);
        return s;
    }
};
}

// 解法 2 · DFS、哈希集合
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/663.%20Equal%20Tree%20Partition
namespace method2 {
class Solution {
 public:
  bool checkEqualTree(TreeNode* root) {
    if (root == nullptr)
      return false;

    unordered_set<int> seen;
    const int sum = root->val + dfs(root->left, seen) + dfs(root->right, seen);
    return sum % 2 == 0 && seen.contains(sum / 2);
  }

 private:
  int dfs(TreeNode* root, unordered_set<int>& seen) {
    if (root == nullptr)
      return 0;

    const int sum = root->val + dfs(root->left, seen) + dfs(root->right, seen);
    seen.insert(sum);
    return sum;
  }
};
}

// 解法 3 · 递归
// 这个题就是分割二叉树，使得分割完之后两部分和相等。那么，所有节点总的和必须是偶数。我们可以求出总和total，判断total/2是否是其中的一个子树，如果是的话就可以分割出来。 使用递归的做法，计算出每个子树的所有节点之和。这样也就知道了整个树的所有节点之和total，此total必须是偶数。然后找half = total / 2是否是某个`子树`的和。 为了防止重复计算子树的和，使用了字典保存以每个节点为根的子树的和。这样已经计算的节点可以直接查表得到其子树和。 C++代码如下：
// 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/663.%20Equal%20Tree%20Partition%20%E5%9D%87%E5%8C%80%E6%A0%91%E5%88%92%E5%88%86.md
namespace method3 {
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
    bool checkEqualTree(TreeNode* root) {
        int total = getSum(root);
        if (total & 1)
            return false;
        int half = total / 2;
        return subEqual(root->left, half) || subEqual(root->right, half);
    }
    bool subEqual(TreeNode* root, int target) {
        if (!root) return false;
        if (getSum(root) == target)
            return true;
        return subEqual(root->left, target) || subEqual(root->right, target);
    }
    int getSum(TreeNode* root) {
        if (!root) return 0;
        if (m.count(root))
            return m[root];
        int res = root->val + getSum(root->left) + getSum(root->right);
        m[root] = res;
        return res;
    }
private:
    unordered_map<TreeNode*, int> m;
};
}

using Solution = method1::Solution;
