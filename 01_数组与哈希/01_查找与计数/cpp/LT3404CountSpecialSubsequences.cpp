// LeetCode 3404 · 统计特殊子序列的数目 / Count Special Subsequences · Medium
// 配套笔记  ../LT_3404_数组与哈希_统计特殊子序列的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,3,6,1]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1903
// https://leetcode.cn/problems/count-special-subsequences/
// 题解实现、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希计数与位运算
// 特殊子序列要求下标满足间隔条件，且 $a/b=c/d$。直接四重枚举在 $n≤ 1000$ 时为 $O(n^4)$，不可行；即使枚举两对端点也需避免重复的比例判断。 比例相等等价于约分后的有序对相同。若先固定右侧对 $(c,d)$ 的约分结果，再查左侧对 $(a,b)$，则每次查询为 $O(1)$。 为此先统计所有合法 $(r,s)$ 的约分键 $(⌊ d/g⌋,⌊ c/g⌋)$。随后按 $q$ 从左向右扫描：用已有计数回答以 $q$ 为第二元的询问，再把将要越过的 $(c,d)$ 从计数中删去，保证 $p<q<r<s$ 的间隔。
// 按间隔顺序累计比例。枚举 O(n²) 对，若用 gcd 约分另乘 O(log M)，M 为最大输入值。散列表最多 O(n²) 项。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
namespace method1 {
class Solution {
public:
    long long numberOfSubsequences(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, int> cnt;

        for (int r = 4; r < n - 2; ++r) {
            int c = nums[r];
            for (int s = r + 2; s < n; ++s) {
                int d = nums[s];
                int g = gcd(c, d);
                cnt[((d / g) << 12) | (c / g)]++;
            }
        }

        long long ans = 0;
        for (int q = 2; q < n - 4; ++q) {
            int b = nums[q];
            for (int p = 0; p < q - 1; ++p) {
                int a = nums[p];
                int g = gcd(a, b);
                ans += cnt[((a / g) << 12) | (b / g)];
            }
            int c = nums[q + 2];
            for (int s = q + 4; s < n; ++s) {
                int d = nums[s];
                int g = gcd(c, d);
                cnt[((d / g) << 12) | (c / g)]--;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(n^2 · max(nums))，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
namespace method2 {
class Solution {
 public:
  long long numberOfSubsequences(vector<int>& nums) {
    const int n = nums.size();
    const int mx = ranges::max(nums);
    long ans = 0;
    vector<vector<int>> count(mx + 1, vector<int>(mx + 1));

    // nums[p] * nums[r] == nums[q] * nums[s]
    // nums[p] / nums[q] == nums[s] / nums[r]
    for (int r = 4; r <= n - 1 - 2; ++r) {
      const int q = r - 2;
      for (int p = 0; p <= q - 2; ++p) {
        const int g = gcd(nums[p], nums[q]);
        // count 以 nums[p] / g][nums[q] / g 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        ++count[nums[p] / g][nums[q] / g];
      }
      for (int s = r + 2; s < n; ++s) {
        const int g = gcd(nums[s], nums[r]);
        ans += count[nums[s] / g][nums[r] / g];
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
