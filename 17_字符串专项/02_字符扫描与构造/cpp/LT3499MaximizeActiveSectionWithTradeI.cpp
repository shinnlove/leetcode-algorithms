// LeetCode 3499 · 操作后最大活跃区段数 I / Maximize Active Section with Trade I · Medium
// 配套笔记  ../LT_3499_字符串专项_操作后最大活跃区段数_I.md
// 手算样例 1（参数列表 → 参考结果）  ["01"] → 1
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #631
// https://leetcode.cn/problems/maximize-active-section-with-trade-i/
// 贪心 + 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3499.Maximize%20Active%20Section%20with%20Trade%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3499.%20Maximize%20Active%20Section%20with%20Trade%20I
#include <bits/stdc++.h>
#include <ranges>
using namespace std;

// 解法 1 · 贪心 + 双指针
// 一次交易把一段 $1$ 两侧的 $0$ 段一起翻成 $1$，收益是这两段 $0$ 的长度之和，再加原本所有 $1$。 $n≤ 10^5$，按段扫描。 不相邻的两段 $0$ 无法被同一次交易合并，因此只需相邻的 $0$ 段对。 双指针切出 runs： $1$ 的长度直接累加；相邻两段 $0$ 用 $pre+cur$ 更新 $mx$。答案为 $1$ 的总数加 $mx$。 题目实际上等价于求字符串 $s$ 中，字符 `'1'` 的数量，再加上相邻两个连续的字符 `'0'` 串中 `'0'` 的最大数量。 因此，我们可以使用双指针来遍历字符串 $s$，用一个变量 $mx$ 来记录相邻两个连续的字符 `'0'` 串中 `'0'` 的最大数量。我们还需要一个变量 $pre$ 来记录上一个连续的字符 `'0'` 串的数量。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3499.Maximize%20Active%20Section%20with%20Trade%20I/README.md
namespace method1 {
class Solution {
public:
    int maxActiveSectionsAfterTrade(std::string s) {
        int n = s.length();
        int ans = 0, i = 0;
        int pre = INT_MIN, mx = 0;

        while (i < n) {
            int j = i + 1;
            while (j < n && s[j] == s[i]) {
                j++;
            }
            int cur = j - i;
            if (s[i] == '1') {
                ans += cur;
            } else {
                // mx 是滚动维护的历史最大值。新候选 pre + cur 不能改进时保留原值。
                mx = std::max(mx, pre + cur);
                pre = cur;
            }
            i = j;
        }

        ans += mx;
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3499.%20Maximize%20Active%20Section%20with%20Trade%20I
namespace method2 {

class Solution {
 public:
  int maxActiveSectionsAfterTrade(string s) {
    vector<int> zeroGroupLengths;
    int maxZeroMerge = 0;

    for (int i = 0; i < s.length(); ++i)
      if (s[i] == '0') {
        if (i > 0 && s[i - 1] == '0')
          ++zeroGroupLengths.back();
        else
          zeroGroupLengths.push_back(1);
      }

    for (const auto& [a, b] : zeroGroupLengths | views::pairwise)
      // maxZeroMerge 是滚动维护的历史最大值。新候选 a + b 不能改进时保留原值。
      maxZeroMerge = max(maxZeroMerge, a + b);

    return ranges::count(s, '1') + maxZeroMerge;
  }
};
}

using Solution = method1::Solution;
