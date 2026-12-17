// LeetCode 1218 · 最长定差子序列 / Longest Arithmetic Subsequence of Given Difference · Medium
// 配套笔记  ../LT_1218_动态规划_最长定差子序列.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],1] → 4
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #931
// https://leetcode.cn/problems/longest-arithmetic-subsequence-of-given-difference/
// 动态规划、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[x] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 子序列需保持原相对顺序且公差固定为 $difference$。 $n ≤ 10^5$，枚举子集不可行。以 $x$ 结尾的最长长度只依赖以 $x-difference$ 结尾的长度，且该前驱若存在必已在此前出现。 从左到右扫描，令 $f[x]=f[x-difference]+1$。哈希表按值索引前驱，一遍得到所有结尾处的最长长度，取最大即可。 我们可以使用哈希表 $f$ 来存储以 $x$ 结尾的最长等差子序列的长度。 遍历数组 $arr$，对于每个元素 $x$，我们更新 $f[x]$ 为 $f[x - difference] + 1$。 遍历结束后，我们返回 $f$ 中的最大值作为答案返回即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
namespace method1 {
class Solution {
public:
    int longestSubsequence(vector<int>& arr, int difference) {
        unordered_map<int, int> f;
        int ans = 0;
        for (int x : arr) {
            f[x] = f[x - difference] + 1;
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f[x]);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
namespace method2 {
class Solution {
 public:
  int longestSubsequence(vector<int>& arr, int difference) {
    int ans = 0;
    unordered_map<int, int> lengthAt;

    for (const int a : arr) {
      if (const auto it = lengthAt.find(a - difference); it != lengthAt.cend())
        lengthAt[a] = it->second + 1;
      else
        lengthAt[a] = 1;
      // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, lengthAt[a]);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
