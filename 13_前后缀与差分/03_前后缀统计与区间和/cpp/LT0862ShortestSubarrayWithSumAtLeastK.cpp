// LeetCode 862 · 和至少为 K 的最短子数组 / Shortest Subarray with Sum at Least K · Hard
// 配套笔记  ../LT_0862_前后缀与差分_和至少为_K_的最短子数组.md
// 存在负数时普通滑窗失效，前缀和配单调队列。
// 手算样例 1（参数列表 → 参考结果）  [[1],1] → 1
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #432
// https://leetcode.cn/problems/shortest-subarray-with-sum-at-least-k/
// 前缀和 + 单调队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0862.Shortest%20Subarray%20with%20Sum%20at%20Least%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 单调队列
// 最短子数组和至少为 $k$。含负数时滑动窗口的单调性被破坏， $n≤ 10^5$ 不能平方枚举。前缀和 $s$ 上即求最小的 $j-i$ 满足 $s[j]-s[i]≥ k$。 维护 $s$ 下标的单调递增队列：队头已能组成 $≥ k$ 则弹出并更新长度；队尾不小于当前前缀和则丢掉，因为更短且前缀和更大的起点更优。 题目要求找到一个最短的子数组，使得子数组的和大于等于 $k$。不难想到，可以使用前缀和快速计算子数组的和。 我们用一个长度为 $n+1$ 的数组 $s[i]$ 表示数组 $nums$ 前 $i$ 个元素的和。另外，我们需要维护一个严格单调递增的队列 $q$，队列中存储的是前缀和数组 $s[i]$ 的下标。注意，这里的单调递增是指下标对应的前缀和的大小，而不是下标的大小。 为什么存的是下标呢？这是为了方便计算子数组的长度。那为什么队列严格单调递增？我们可以用反证法来说明。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0862.Shortest%20Subarray%20with%20Sum%20at%20Least%20K/README.md
namespace method1 {
class Solution {
public:
    int shortestSubarray(vector<int>& nums, int k) {
        int n = nums.size();
        vector<long> s(n + 1);
        for (int i = 0; i < n; ++i) s[i + 1] = s[i] + nums[i];
        deque<int> q;
        int ans = n + 1;
        for (int i = 0; i <= n; ++i) {
            while (!q.empty() && s[i] - s[q.front()] >= k) {
                // ans 是滚动维护的历史最小值。新候选 i - q.front() 不能改进时保留原值。
                ans = min(ans, i - q.front());
                q.pop_front();
            }
            while (!q.empty() && s[q.back()] >= s[i]) q.pop_back();
            q.push_back(i);
        }
        return ans > n ? -1 : ans;
    }
};
}

// 解法 2 · 广度优先搜索、前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/862.%20Shortest%20Subarray%20with%20Sum%20at%20Least%20K
namespace method2 {
class Solution {
 public:
  int shortestSubarray(vector<int>& nums, int k) {
    const int n = nums.size();
    int ans = n + 1;
    deque<int> dq;
    vector<long> prefix{0};

    for (int i = 0; i < n; ++i)
      prefix.push_back(prefix.back() + nums[i]);

    for (int i = 0; i < n + 1; ++i) {
      while (!dq.empty() && prefix[i] - prefix[dq.front()] >= k)
        // ans 是滚动维护的历史最小值。新候选 i - dq.front()), dq.pop_front( 不能改进时保留原值。
        ans = min(ans, i - dq.front()), dq.pop_front();
      while (!dq.empty() && prefix[i] <= prefix[dq.back()])
        dq.pop_back();
      dq.push_back(i);
    }

    return ans <= n ? ans : -1;
  }
};
}

using Solution = method1::Solution;
