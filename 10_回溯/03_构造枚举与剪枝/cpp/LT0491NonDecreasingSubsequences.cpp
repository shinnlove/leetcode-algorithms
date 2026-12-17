// LeetCode 491 · 非递减子序列 / Non-decreasing Subsequences · Medium
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1559
// https://leetcode.cn/problems/non-decreasing-subsequences/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 所有长度至少为 $2$ 的非严格递增子序列，且结果不能重复。数组未排序，不能先排序再选。 DFS 到下标 $u$：若 $nums[u]≥ last$ 则可选入；仅当 $nums[u]\ne last$ 才走「不选」分支。后者避免「跳过一个值再选相同值」与「选了再继续」重复。 $last$ 初值为足够小的哨兵，保证第一个数总能被选。长度大于 $1$ 才收录。
// 子序列最多 2ⁿ 个。枚举并复制每个结果，保守 O(n·2ⁿ) 时间，返回 O(n·2ⁿ)，搜索路径 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> findSubsequences(vector<int>& nums) {
        vector<vector<int>> ans;
        vector<int> t;
        dfs(0, -1000, t, nums, ans);
        return ans;
    }

    void dfs(int u, int last, vector<int>& t, vector<int>& nums, vector<vector<int>>& ans) {
        if (u == nums.size()) {
            if (t.size() > 1) ans.push_back(t);
            return;
        }
        if (nums[u] >= last) {
            t.push_back(nums[u]);
            dfs(u + 1, nums[u], t, nums, ans);
            t.pop_back();
        }
        if (nums[u] != last) dfs(u + 1, last, t, nums, ans);
    }
};
}

// 解法 2 · 深度优先搜索、哈希集合
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n · 2^n)，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/491.%20Increasing%20Subsequences
namespace method2 {
class Solution {
 public:
  vector<vector<int>> findSubsequences(vector<int>& nums) {
    vector<vector<int>> ans;
    dfs(nums, 0, {}, ans);
    return ans;
  }

 private:
  void dfs(const vector<int>& nums, int s, vector<int>&& path,
           vector<vector<int>>& ans) {
    if (path.size() > 1)
      ans.push_back(path);

    unordered_set<int> used;

    for (int i = s; i < nums.size(); ++i) {
      if (used.contains(nums[i]))
        continue;
      if (path.empty() || nums[i] >= path.back()) {
        used.insert(nums[i]);
        path.push_back(nums[i]);
        dfs(nums, i + 1, std::move(path), ans);
        path.pop_back();
      }
    }
  }
};
}

using Solution = method1::Solution;
