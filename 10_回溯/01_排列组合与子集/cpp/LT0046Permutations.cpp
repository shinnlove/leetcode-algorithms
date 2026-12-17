// LeetCode 46 · 全排列 / Permutations · Medium
// 配套笔记  ../LT_0046_回溯_全排列.md
// 排列需要逐层选择未使用元素。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
// 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
// 10_回溯 / 01_排列组合与子集 · 全局 #55
// https://leetcode.cn/problems/permutations/
// DFS（回溯）、递归、Iteration
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0046.Permutations/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS（回溯）
// 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// $n ≤ 6$，排列共 $n!$ 个，规模允许全部枚举。调用语言自带的全排列，或写死若干层循环，都可以生成结果；但 $n$ 不固定，循环层数无法预先写死。 每个位置须选一个尚未使用的数，重复使用会破坏排列，因此需要标记。生成过程是「按位置填数」，自然对应深度优先搜索。 为此用布尔数组标记已选下标，按位置递归填写：未使用则放入当前位并继续，返回后撤销标记。 $n$ 很小，时间 $O(nn!)$ 与输出规模相符。 我们设计一个函数 $dfs(i)$ 表示已经填完了前 $i$ 个位置，现在需要填第 $i+1$ 个位置。枚举所有可能的数，如果这个数没有被填过，就填入这个数，然后继续填下一个位置，直到填完所有的位置。 相似题目： - 47. 全排列 II
// 时间复杂度 O(nn!)。其中 n 是数组的长度。一共有 n! 个排列，每个排列需要 O(n) 的时间来构造。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0046.Permutations/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> permute(vector<int>& nums) {
        int n = nums.size();
        vector<vector<int>> ans;
        vector<int> t(n);
        vector<bool> vis(n);
        auto dfs = [&](this auto&& dfs, int i) -> void {
            if (i == n) {
                ans.emplace_back(t);
                return;
            }
            for (int j = 0; j < n; ++j) {
                if (!vis[j]) {
                    // 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = true;
                    t[i] = nums[j];
                    dfs(i + 1);
                    vis[j] = false;
                }
            }
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 2 · 递归
// The idea is to generate permutations by building them from smaller permutations. - If the list is empty → the only permutation is `[]`. - Otherwise: 1. Take the first number of the list. 2. Recursively get all permutations of the remaining numbers. 3. For each smaller permutation, insert the first number into every possible position. - Example: If smaller permutation = `[2,3]` and new number = `1`, we create: `[1,2,3]`, `[2…
// 时间: O(n! * n ^ 2) 空间: O(n! * n) for the output list.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> permute(vector<int>& nums) {
        if (nums.empty()) {
            return {{}};
        }

        vector<int> tmp = vector<int>(nums.begin() + 1, nums.end());
        vector<vector<int>> perms = permute(tmp);
        vector<vector<int>> res;
        for (const auto& p : perms) {
            for (int i = 0; i <= p.size(); i++) {
                vector<int> p_copy = p;
                p_copy.insert(p_copy.begin() + i, nums[0]);
                res.push_back(p_copy);
            }
        }
        return res;
    }
};
}

// 解法 3 · 位运算
// We build permutations step-by-step using iteration instead of recursion. Start with one empty permutation: `[]`. For each number in `nums`, we take all existing permutations and insert the new number into every possible position. Example building process for `[1,2,3]`: - Start: `[]` - Insert `1` → `[1]` - Insert `2` into every position of `[1]` → `[2,1]`, `[1,2]` - Insert `3` into every position of each permutation: - For `…
// 时间: O(n! * n ^ 2) 空间: O(n! * n) for the output list.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> permute(vector<int>& nums) {
        vector<vector<int>> perms = {{}};
        for (int num : nums) {
            vector<vector<int>> new_perms;
            for (const auto& p : perms) {
                for (int i = 0; i <= p.size(); i++) {
                    vector<int> p_copy = p;
                    p_copy.insert(p_copy.begin() + i, num);
                    new_perms.push_back(p_copy);
                }
            }
            perms = new_perms;
        }
        return perms;
    }
};
}

using Solution = method1::Solution;
