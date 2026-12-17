// LeetCode 2615 · 等值距离和 / Sum of Distances · Medium
// 配套笔记  ../LT_2615_前后缀与差分_等值距离和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,1,1,2]] → [5,0,3,4,0]
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1055
// https://leetcode.cn/problems/sum-of-distances/
// 哈希表 + 前缀和、相同元素分组+前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2615.Sum%20of%20Distances/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/340/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 对每个下标求它与所有同值下标的距离和。若对每个位置扫描全体同值下标， $n ≤ 10^5$ 时最坏平方。 同一值的下标已有序。相邻两项距离变化时，左侧贡献按左侧个数增加，右侧贡献按右侧个数减少，可用两个累加器线性扫过该组。 先按值收集下标列表，再对每组做这次前缀转移。 我们先用哈希表 $d$ 记录数组 $nums$ 中每个元素对应的下标列表，即 $d[x]$ 表示数组 $nums$ 中所有值为 $x$ 的下标列表。 对于哈希表 $d$ 中的每个值列表 $idx$，我们可以计算出 $idx$ 中每个下标 $i$ 对应的 $arr[i]$ 的值。对于第一个下标 $idx[0]$，右边所有下标距离 $idx[0]$ 的和 $right=\sum_{i=0}^{m-1} - idx[0] × m$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2615.Sum%20of%20Distances/README.md
namespace method1 {
class Solution {
public:
    vector<long long> distance(vector<int>& nums) {
        int n = nums.size();
        vector<long long> ans(n);
        unordered_map<int, vector<int>> d;
        for (int i = 0; i < n; ++i) {
            d[nums[i]].push_back(i);
        }
        for (auto& [_, idx] : d) {
            int m = idx.size();
            long long left = 0;
            long long right = -1LL * m * idx[0];
            for (int i : idx) {
                right += i;
            }
            for (int i = 0; i < m; ++i) {
                ans[idx[i]] = left + right;
                if (i + 1 < m) {
                    left += (idx[i + 1] - idx[i]) * 1LL * (i + 1);
                    right -= (idx[i + 1] - idx[i]) * 1LL * (m - i - 1);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 相同元素分组+前缀和
// 见【周赛 340】。 按照相同元素分组后再计算。 这里的思路和 2602. 使数组元素全部相等的最少操作次数（题解）是一样的。由于目标位置就是数组中的下标，无需二分。
// 按值将下标分组，分别计算前后贡献。期望 O(n) 时间及 O(n) 辅助空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/340/b/README.md
namespace method2 {
class Solution {
public:
    vector<long long> distance(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, vector<int>> groups;
        for (int i = 0; i < n; ++i)
            groups[nums[i]].push_back(i); // 相同元素分到同一组，记录下标

        vector<long long> ans(n);
        long long s[n + 1];
        s[0] = 0;
        for (auto& [_, a]: groups) {
            int m = a.size();
            for (int i = 0; i < m; ++i)
                s[i + 1] = s[i] + a[i]; // 前缀和
            for (int i = 0; i < m; ++i) {
                long long target = a[i];
                long long left = target * i - s[i]; // 蓝色面积
                long long right = s[m] - s[i] - target * (m - i); // 绿色面积
                ans[target] = left + right;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2615.%20Sum%20of%20Distances
namespace method3 {
class Solution {
 public:
  vector<long long> distance(vector<int>& nums) {
    vector<long long> ans(nums.size());
    unordered_map<int, vector<int>> numToIndices;

    for (int i = 0; i < nums.size(); ++i)
      numToIndices[nums[i]].push_back(i);

    for (const auto& [_, indices] : numToIndices) {
      const int n = indices.size();
      if (n == 1)
        continue;
      long sumSoFar = accumulate(indices.begin(), indices.end(), 0L);
      int prevIndex = 0;
      for (int i = 0; i < n; ++i) {
        sumSoFar += (i - 1) * (indices[i] - prevIndex);
        sumSoFar -= (n - 1 - i) * (indices[i] - prevIndex);
        ans[indices[i]] = sumSoFar;
        prevIndex = indices[i];
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
