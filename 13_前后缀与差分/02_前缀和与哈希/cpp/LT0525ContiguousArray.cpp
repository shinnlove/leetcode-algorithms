// LeetCode 525 · 连续数组 / Contiguous Array · Medium
// 配套笔记  ../LT_0525_前后缀与差分_连续数组.md
// 把零映射为负一，等量问题转为和为零。
// 手算样例 1（参数列表 → 参考结果）  [[0,1]] → 2
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #204
// https://leetcode.cn/problems/contiguous-array/
// 前缀和 + 哈希表、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0525.Contiguous%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contiguous-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 哈希表
// 要最长的 $0$、 $1$ 个数相等的子数组。枚举两端再计数是 $O(n^2)$，在 $n ≤ 10^5$ 下过慢。 把 $0$ 看成 $-1$ 后，和为 $0$ 的子数组即 $0$、 $1$ 个数相等。前缀和相同的两个位置夹出一段平衡子数组。哈希表记下每个前缀和首次出现的下标，再次遇到时用间距更新答案。 $0$ 预置为 $-1$，以覆盖从开头出发的段。 根据题目描述，我们可以将数组中的 $0$ 视作 $-1$，这样当遇到 $0$ 时，前缀和 $s$ 就会减一，当遇到 $1$ 时，前缀和 $s$ 就会加一。因此，假设前缀和 $s$ 在下标 $j$ 和 $i$ 处的值相等，其中 $j < i$，那么从下标 $j + 1$ 到 $i$ 的子数组中 $0$ 和 $1$ 的数量就是相等的。 我们使用哈希表存储所有的前缀和以及它们第一次出现的下标，初始时，我们将 $0$ 的前缀和映射到 $-1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0525.Contiguous%20Array/README.md
namespace method1 {
class Solution {
public:
    int findMaxLength(vector<int>& nums) {
        unordered_map<int, int> d{{0, -1}};
        int ans = 0, s = 0;
        for (int i = 0; i < nums.size(); ++i) {
            s += nums[i] ? 1 : -1;
            if (d.contains(s)) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, i - d[s]);
            } else {
                d[s] = i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// The simplest approach is to check every possible subarray and count the number of zeros and ones in each. When we find a subarray where the count of zeros equals the count of ones, we have found a valid contiguous array. We keep track of the maximum length among all valid subarrays.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contiguous-array.md
namespace method2 {
class Solution {
public:
    int findMaxLength(vector<int>& nums) {
        int n = nums.size(), res = 0;

        for (int i = 0; i < n; i++) {
            int zeros = 0, ones = 0;
            for (int j = i; j < n; j++) {
                if (nums[j] == 1) {
                    ones++;
                } else {
                    zeros++;
                }
                if (ones == zeros && res < (j - i + 1)) {
                    res = j - i + 1;
                }
            }
        }

        return res;
    }
};
}

// 解法 3 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/525.%20Contiguous%20Array
namespace method3 {
class Solution {
 public:
  int findMaxLength(vector<int>& nums) {
    int ans = 0;
    int prefix = 0;
    unordered_map<int, int> prefixToIndex{{0, -1}};

    for (int i = 0; i < nums.size(); ++i) {
      prefix += nums[i] ? 1 : -1;
      if (const auto it = prefixToIndex.find(prefix);
          it != prefixToIndex.cend())
        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, i - it->second);
      else
        prefixToIndex[prefix] = i;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
