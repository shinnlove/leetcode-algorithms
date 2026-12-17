// LeetCode 2256 · 最小平均差 / Minimum Average Difference · Medium
// 配套笔记  ../LT_2256_前后缀与差分_最小平均差.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,3,9,5,3]] → 3
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1433
// https://leetcode.cn/problems/minimum-average-difference/
// 遍历、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历
// 对每个分割点求左右两段整数平均值之差的绝对值，取最小者的最左下标。 $n ≤ 10^5$，每点重新求和不可行。左右和可以一边扫描一边维护。 先记下总和 $suf$，从左往右把 $x$ 加入 $pre$ 并从 $suf$ 减去。左段长度为 $i+1$，右段为空时平均视为 $0$。记下差值最小的下标。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
namespace method1 {
class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        using ll = long long;
        ll pre = 0;
        ll suf = accumulate(nums.begin(), nums.end(), 0LL);
        int ans = 0;
        ll mi = suf;
        for (int i = 0; i < n; ++i) {
            pre += nums[i];
            suf -= nums[i];
            ll a = pre / (i + 1);
            ll b = n - i - 1 == 0 ? 0 : suf / (n - i - 1);
            ll t = abs(a - b);
            // 边界自测  令 t 恰好等于 mi，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (t < mi) {
                ans = i;
                mi = t;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
namespace method2 {
class Solution {
 public:
  int minimumAverageDifference(vector<int>& nums) {
    const int n = nums.size();
    int ans = 0;
    // 给 minDiff 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int minDiff = INT_MAX;
    long prefix = 0;
    long suffix = accumulate(nums.begin(), nums.end(), 0L);

    for (int i = 0; i < nums.size(); ++i) {
      prefix += nums[i];
      suffix -= nums[i];
      const int prefixAvg = prefix / (i + 1);
      const int suffixAvg = (i == n - 1) ? 0 : suffix / (n - 1 - i);
      const int diff = abs(prefixAvg - suffixAvg);
      if (diff < minDiff) {
        ans = i;
        minDiff = diff;
      }
    }

    return ans;
  }
};
}

// 解法 3 · 逐项维护状态
// 设 $T$ 是整个 $nums$ 的元素和。设 $S_i$ 是前缀 $[0,i]$ 的元素和，那么后缀 $[i+1,n-1]$ 的元素和为 $T - S_i$。 我们要找的是使下式最小的下标 $i$： $$ ≤ft| ≤ft⌊\dfrac{S_i}{i+1}\right⌋ - ≤ft⌊\dfrac{T - S_i}{n-1-i}\right⌋ \right| $$ 如果有多个下标 $i$ 都能使上式最小，取其中下标小的。从左到右遍历数组即可。 特殊处理 $i=n-1$ 的情况，此时 $n-1-i = 0$，但分母不能为 $0$。此时绝对差为 $≤ft⌊\dfrac{T}{n}\right⌋$。
// 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/77/b/2256.md
namespace method3 {
class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        long long total = reduce(nums.begin(), nums.end(), 0LL);

        long long s = 0;
        // 1. 给 min_diff 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long min_diff = LLONG_MAX;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            // 2. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
            long long diff = abs(s / (i + 1) - (total - s) / (n - 1 - i));
            if (diff < min_diff) {
                min_diff = diff;
                ans = i;
            }
        }

        // 特殊处理 i = n-1 的情况
        long long diff = total / n;
        if (diff < min_diff) {
            ans = n - 1;
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
