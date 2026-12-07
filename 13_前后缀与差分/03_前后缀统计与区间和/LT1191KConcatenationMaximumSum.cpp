// LeetCode 1191 · K 次串联后最大子数组之和 / K-Concatenation Maximum Sum · Medium
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1690
// https://leetcode.cn/problems/k-concatenation-maximum-sum/
// 前缀和 + 分类讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 分类讨论
// 数组重复 $k$ 次后的最大子段和，子段至多跨过整段重复。先在单份上做 Kadane 得 $mxSub$，并记录最大前缀、最小前缀（从而得最大后缀）。 $k=1$ 时即为 $mxSub$；否则还可取「前缀+后缀」，若总和为正还可再加中间 $k-2$ 个整段。 $k$ 可达 $10^5$，不能真正拼接。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
namespace method1 {
class Solution {
public:
    int kConcatenationMaxSum(vector<int>& arr, int k) {
        long s = 0, mxPre = 0, miPre = 0, mxSub = 0;
        for (int x : arr) {
            s += x;
            mxPre = max(mxPre, s);
            miPre = min(miPre, s);
            mxSub = max(mxSub, s - miPre);
        }
        long ans = mxSub;
        const int mod = 1e9 + 7;
        if (k == 1) {
            return ans % mod;
        }
        long mxSuf = s - miPre;
        ans = max(ans, mxPre + mxSuf);
        if (s > 0) {
            ans = max(ans, mxPre + (k - 2) * s + mxSuf);
        }
        return ans % mod;
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1191.%20K-Concatenation%20Maximum%20Sum
namespace method2 {
class Solution {
 public:
  int kConcatenationMaxSum(vector<int>& arr, int k) {
    constexpr int kMod = 1'000'000'007;
    const int sz = arr.size() * (k == 1 ? 1 : 2);
    const int sum = accumulate(arr.begin(), arr.end(), 0);
    // The concatenated array will be [arr1, arr2, ..., arrk].
    // If sum(arr) > 0 and k > 2, then arr2, ..., arr(k - 1) should be included.
    // Equivalently, maxSubarraySum is from arr1 and arrk.
    return (sum > 0 && k > 2
                ? kadane(arr, sz) + static_cast<long>(sum) * (k - 2)
                : kadane(arr, sz)) %
           kMod;
  }

 private:
  int kadane(const vector<int>& arr, int sz) {
    int ans = 0;
    int sum = 0;
    for (int i = 0; i < sz; ++i) {
      const int a = arr[i % arr.size()];
      sum = max(a, sum + a);
      ans = max(ans, sum);
    }
    return ans;
  }
};
}

using Solution = method1::Solution;
