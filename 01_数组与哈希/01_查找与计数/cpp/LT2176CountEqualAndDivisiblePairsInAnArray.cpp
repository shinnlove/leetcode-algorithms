// LeetCode 2176 · 统计数组中相等且可以被整除的数对 / Count Equal and Divisible Pairs in an Array · Easy
// 配套笔记  ../LT_2176_数组与哈希_统计数组中相等且可以被整除的数对.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,2,2,2,1,3],2] → 4
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1332
// https://leetcode.cn/problems/count-equal-and-divisible-pairs-in-an-array/
// 枚举、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 统计 $i<j$、 $nums[i]=nums[j]$ 且 $i· j$ 能被 $k$ 整除的对数。 $n≤ 100$，二重枚举即可。 固定 $j$ 再扫前面的 $i$，同时检查值相等与乘积取模。 无需额外下标结构。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int countPairs(vector<int>& nums, int k) {
        int ans = 0;
        for (int j = 1; j < nums.size(); ++j) {
            for (int i = 0; i < j; ++i) {
                ans += nums[i] == nums[j] && (i * j % k) == 0;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n√{k})，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
namespace method2 {
class Solution {
 public:
  int countPairs(vector<int>& nums, int k) {
    int ans = 0;
    unordered_map<int, vector<int>> numToIndices;

    for (int i = 0; i < nums.size(); ++i)
      numToIndices[nums[i]].push_back(i);

    for (const auto& [_, indices] : numToIndices) {
      unordered_map<int, int> gcds;
      for (const int i : indices) {
        const int gcd_i = gcd(i, k);
        for (const auto& [gcd_j, count] : gcds)
          if (gcd_i * gcd_j % k == 0)
            // 本轮对 ans 的贡献是 count。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += count;
        ++gcds[gcd_i];
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
