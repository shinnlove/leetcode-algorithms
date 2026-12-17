// LeetCode 2287 · 重排字符形成目标字符串 / Rearrange Characters to Make Target String · Easy
// 配套笔记  ../LT_2287_字符串专项_重排字符形成目标字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["ilovecodingonleetcode","code"] → 2
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1963
// https://leetcode.cn/problems/rearrange-characters-to-make-target-string/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 用 $s$ 中的字母复制 $target$ 尽量多次，字母不能重复使用。 $|s|≤ 100$，瓶颈是 $target$ 中需求最多、相对供给最少的那个字母。 分别计数后，对 $target$ 的每种字母取 $⌊ cnt_1[c]/cnt_2[c] ⌋$ 的最小值。
// 时间复杂度 O(n + m)，空间复杂度 O(／\Sigma／)。其中 n 和 m 分别是字符串 s 和 target 的长度。而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
namespace method1 {
class Solution {
public:
    int rearrangeCharacters(string s, string target) {
        int cnt1[26]{};
        int cnt2[26]{};
        for (char& c : s) {
            // 1. cnt1 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt1[c - 'a'];
        }
        for (char& c : target) {
            // 2. cnt2 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[c - 'a'];
        }
        int ans = 100;
        for (int i = 0; i < 26; ++i) {
            if (cnt2[i]) {
                // 3. ans 是滚动维护的历史最小值。新候选 cnt1[i] / cnt2[i] 不能改进时保留原值。
                ans = min(ans, cnt1[i] / cnt2[i]);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
