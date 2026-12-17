// LeetCode 3442 · 奇偶频次间的最大差值 I / Maximum Difference Between Even and Odd Frequency I · Easy
// 配套笔记  ../LT_3442_字符串专项_奇偶频次间的最大差值_I.md
// 手算样例 1（参数列表 → 参考结果）  ["aaaaabbc"] → 3
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1110
// https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-i/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 只要最大奇数频次减去最小偶数频次。字符串只含小写字母，计数一次即可。 无需枚举子串，题面针对整串的频次。 用计数器扫一遍，奇数频次取最大，偶数频次取最小，作差返回。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符集，本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
namespace method1 {
class Solution {
public:
    int maxDifference(string s) {
        int cnt[26]{};
        for (char c : s) {
            // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
        }
        int a = 0, b = 1 << 30;
        for (int v : cnt) {
            if (v % 2 == 1) {
                // 2. a 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                a = max(a, v);
            } else if (v > 0) {
                // 3. b 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                b = min(b, v);
            }
        }
        return a - b;
    }
};
}

// 解法 2 · 计数 (优化)
// Instead of checking all pairs, we can observe that to maximize `odd - even`, we should pick the largest odd frequency and the smallest even frequency. This gives us the optimal answer in a single pass through the frequency counts.
// 时间: O(n) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-difference-between-even-and-odd-frequency-i.md
namespace method2 {
class Solution {
public:
    int maxDifference(string s) {
        vector<int> count(26, 0);
        for (char c : s) {
            // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[c - 'a']++;
        }

        int oddMax = 0, evenMin = s.length();
        for (int c : count) {
            if (c & 1) {
                // 2. oddMax 是滚动维护的历史最大值。新候选 c 不能改进时保留原值。
                oddMax = max(oddMax, c);
            } else if (c > 0) {
                // 3. evenMin 是滚动维护的历史最小值。新候选 c 不能改进时保留原值。
                evenMin = min(evenMin, c);
            }
        }

        return oddMax - evenMin;
    }
};
}

using Solution = method1::Solution;
