// LeetCode 1673 · 找出最具竞争力的子序列 / Find the Most Competitive Subsequence · Medium
// 配套笔记  ../LT_1673_贪心_找出最具竞争力的子序列.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,2,6],2] → [2,6]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1567
// https://leetcode.cn/problems/find-the-most-competitive-subsequence/
// 栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 长度为 $k$ 的最有竞争力子序列即字典序最小的长度为 $k$ 的子序列。 $n$ 达 $10^5$，用单调栈：栈顶更大且后面还够凑满 $k$ 个就弹出。 栈长不足 $k$ 时压入当前值，扫完栈中即答案。
// 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    vector<int> mostCompetitive(vector<int>& nums, int k) {
        vector<int> stk;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            while (stk.size() && stk.back() > nums[i] && stk.size() + n - i > k) {
                stk.pop_back();
            }
            // 边界自测  令 stk.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (stk.size() < k) {
                stk.push_back(nums[i]);
            }
        }
        return stk;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
namespace method2 {
class Solution {
 public:
  vector<int> mostCompetitive(vector<int>& nums, int k) {
    vector<int> ans;

    for (int i = 0; i < nums.size(); ++i) {
      // If |ans| - 1 + |nums[i..n)| >= k, then it means we still have enough
      // numbers, and we can safely pop an element from ans.
      while (!ans.empty() && ans.back() > nums[i] &&
             ans.size() - 1 + nums.size() - i >= k)
        ans.pop_back();
      // 边界自测  令 ans.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (ans.size() < k)
        ans.push_back(nums[i]);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
