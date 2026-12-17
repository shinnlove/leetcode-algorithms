// LeetCode 823 · 带因子的二叉树 / Binary Trees With Factors · Medium
// 配套笔记  ../LT_0823_动态规划_带因子的二叉树.md
// 手算样例 1（参数列表 → 参考结果）  [[2,4]] → 3
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1560
// https://leetcode.cn/problems/binary-trees-with-factors/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 以数组中的数为结点、且孩子之积等于父结点，统计可构成的带标号二叉树。数组长度 $≤ 1000$，值互不相同，应按值从小到大构造，以便孩子先于父亲算完。 令 $f[i]$ 为以 $arr[i]$ 为根的方案数，枚举左孩子 $b$，若 $a/b$ 也在数组中则累加 $f[b]· f[c]$。每个结点至少有一种单结点树，最后对 $f$ 求和取模。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
namespace method1 {
class Solution {
public:
    int numFactoredBinaryTrees(vector<int>& arr) {
        const int mod = 1e9 + 7;
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        unordered_map<int, int> idx;
        int n = arr.size();
        for (int i = 0; i < n; ++i) {
            idx[arr[i]] = i;
        }
        vector<long> f(n, 1);
        for (int i = 0; i < n; ++i) {
            int a = arr[i];
            for (int j = 0; j < i; ++j) {
                int b = arr[j];
                if (a % b == 0) {
                    int c = a / b;
                    if (idx.count(c)) {
                        int k = idx[c];
                        f[i] = (f[i] + 1l * f[j] * f[k]) % mod;
                    }
                }
            }
        }
        long ans = 0;
        for (long v : f) {
            ans = (ans + v) % mod;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划、排序
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/823.%20Binary%20Trees%20With%20Factors
namespace method2 {
class Solution {
 public:
  int numFactoredBinaryTrees(vector<int>& arr) {
    constexpr int kMod = 1'000'000'007;
    const int n = arr.size();
    // dp[i] := the number of binary trees with arr[i] as the root
    vector<long> dp(n, 1);
    unordered_map<int, int> numToIndex;

    // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(arr);

    for (int i = 0; i < n; ++i)
      numToIndex[arr[i]] = i;

    for (int i = 0; i < n; ++i)  // arr[i] is the root
      for (int j = 0; j < i; ++j)
        if (arr[i] % arr[j] == 0) {  // arr[j] is the left subtree
          const int right = arr[i] / arr[j];
          if (const auto it = numToIndex.find(right); it != numToIndex.cend()) {
            dp[i] += dp[j] * dp[it->second];
            dp[i] %= kMod;
          }
        }

    return accumulate(dp.begin(), dp.end(), 0L) % kMod;
  }
};
}

using Solution = method1::Solution;
