// LeetCode 1696 · 跳跃游戏 VI / Jump Game VI · Medium
// 配套笔记  ../LT_1696_栈与队列_跳跃游戏_VI.md
// 手算样例 1（参数列表 → 参考结果）  [[1,-1,-2,4,-7,3],2] → 7
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1405
// https://leetcode.cn/problems/jump-game-vi/
// 动态规划 + 单调队列优化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 单调队列优化
// 从 $i$ 可跳到 $(i,i+k]$，得分累加落地值，求到终点的最大得分。朴素 $f[i]=nums[i]+max_{i-k ≤ j < i} f[j]$ 是 $O(nk)$， $n$ 达 $10^5$。 窗口最大值用单调递减队列存下标： $f[q[0]]$ 即最优前驱，队尾弹出不优的 $f$，队首丢掉滑出窗口的下标。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
namespace method1 {
class Solution {
public:
    int maxResult(vector<int>& nums, int k) {
        int n = nums.size();
        int f[n];
        f[0] = 0;
        deque<int> q = {0};
        for (int i = 0; i < n; ++i) {
            if (i - q.front() > k) {
                q.pop_front();
            }
            f[i] = nums[i] + f[q.front()];
            // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!q.empty() && f[i] >= f[q.back()]) {
                q.pop_back();
            }
            q.push_back(i);
        }
        return f[n - 1];
    }
};
}

// 解法 2 · 广度优先搜索、动态规划
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1696.%20Jump%20Game%20VI
namespace method2 {
class Solution {
 public:
  int maxResult(vector<int>& nums, int k) {
    // Stores dp[i] within the bounds.
    deque<int> maxQ{0};
    // dp[i] := the maximum score to consider nums[0..i]
    vector<int> dp(nums.size());
    dp[0] = nums[0];

    for (int i = 1; i < nums.size(); ++i) {
      // Pop the index if it's out-of-bounds.
      if (maxQ.front() + k < i)
        maxQ.pop_front();
      dp[i] = dp[maxQ.front()] + nums[i];
      // Pop indices that won't be chosen in the future.
      while (!maxQ.empty() && dp[maxQ.back()] <= dp[i])
        maxQ.pop_back();
      maxQ.push_back(i);
    }

    return dp.back();
  }
};
}

using Solution = method1::Solution;
