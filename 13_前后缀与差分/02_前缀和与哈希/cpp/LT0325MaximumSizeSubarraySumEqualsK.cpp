// LeetCode 325 · 和等于 k 的最长子数组长度 / Maximum Size Subarray Sum Equals k · Medium
// 配套笔记  ../LT_0325_前后缀与差分_和等于_k_的最长子数组长度.md
// 手算样例 1（参数列表 → 参考结果）  [[1,-1,5,-2,3],3] → 4
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #585
// https://leetcode.cn/problems/maximum-size-subarray-sum-equals-k/
// 哈希表 + 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0325.Maximum%20Size%20Subarray%20Sum%20Equals%20k/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 最长子数组和为 $k$。枚举左右端点为 $O(n^2)$。子数组和写成前缀差 $s_i-s_j=k$，即查找最早的 $s_j=s_i-k$。 哈希表记下每个前缀和首次出现的下标（含 $0\mapsto -1$）。扫到 $s$ 时若 $s-k$ 已出现，用 $i-j$ 更新最长；仅在 $s$ 未见过时写入，以保留最左端点。 我们可以用一个哈希表 $d$ 记录数组 $nums$ 中每个前缀和第一次出现的下标，初始时 $d[0] = -1$。另外定义一个变量 $s$ 记录前缀和。 接下来，遍历数组 $nums$，对于当前遍历到的数字 $nums[i]$，我们更新前缀和 $s = s + nums[i]$，如果 $s-k$ 在哈希表 $d$ 中存在，不妨记 $j = d[s - k]$，那么以 $nums[i]$ 结尾的符合条件的子数组的长度为 $i - j$，我们使用一个变量 $ans$ 来维护最长的符合条件的子数组的长度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0325.Maximum%20Size%20Subarray%20Sum%20Equals%20k/README.md
namespace method1 {
class Solution {
public:
    int maxSubArrayLen(vector<int>& nums, int k) {
        unordered_map<long long, int> d{{0, -1}};
        int ans = 0;
        long long s = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
            if (d.count(s - k)) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, i - d[s - k]);
            }
            if (!d.count(s)) {
                d[s] = i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/325.%20Maximum%20Size%20Subarray%20Sum%20Equals%20k
namespace method2 {
class Solution {
 public:
  int maxSubArrayLen(vector<int>& nums, int k) {
    int ans = 0;
    int prefix = 0;
    unordered_map<int, int> prefixToIndex{{0, -1}};

    for (int i = 0; i < nums.size(); ++i) {
      prefix += nums[i];
      const int target = prefix - k;
      if (const auto it = prefixToIndex.find(target);
          it != prefixToIndex.cend())
        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, i - it->second);
      if (!prefixToIndex.contains(prefix))
        prefixToIndex[prefix] = i;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
