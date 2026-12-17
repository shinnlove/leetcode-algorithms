// LeetCode 1261 · 在受污染的二叉树中查找元素 / Find Elements in a Contaminated Binary Tree · Medium
// 配套笔记  ../LT_1261_数据结构设计_在受污染的二叉树中查找元素.md
// 手算样例 1（参数列表 → 参考结果）  [["FindElements","find","find"],[[[-1,null,-1]],[1],[2]]] → [null,false,true]
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1329
// https://leetcode.cn/problems/find-elements-in-a-contaminated-binary-tree/
// DFS + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1261.Find%20Elements%20in%20a%20Contaminated%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 哈希表
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 被污染后值全是 $-1$，但父子仍满足 $left=2x+1$、 $right=2x+2$，根为 $0$。查找可达 $10^4$ 次，不宜每次从根重算路径。 构造时 DFS 恢复每个节点的值并放入哈希集合； $find$ 只查询集合。一次遍历换来常数查找。
// 时间复杂度方面，初始化时需要遍历二叉树，时间复杂度为 O(n)，查找时只需要判断哈希表中是否存在目标值，时间复杂度为 O(1)。空间复杂度 O(n)。其中 n 为二叉树节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1261.Find%20Elements%20in%20a%20Contaminated%20Binary%20Tree/README.md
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
class FindElements {
public:
    FindElements(TreeNode* root) {
        root->val = 0;
        dfs(root);
    }

    bool find(int target) {
        return s.contains(target);
    }

private:
    unordered_set<int> s;

    void dfs(TreeNode* root) {
        s.insert(root->val);
        if (root->left) {
            root->left->val = root->val * 2 + 1;
            dfs(root->left);
        }
        if (root->right) {
            root->right->val = root->val * 2 + 2;
            dfs(root->right);
        }
    };
};

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements* obj = new FindElements(root);
 * bool param_1 = obj->find(target);
 */
}

using FindElements = method1::FindElements;
