// LeetCode 3016 · 输入单词需要的最少按键次数 II / Minimum Number of Pushes to Type Word II · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1143
// https://leetcode.cn/problems/minimum-number-of-pushes-to-type-word-ii/
// 贪心 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序
// 与 I 不同，字母可重复且 $n ≤ 10^5$。同一字母必须放在同一键上，代价等于其频次乘以该键上的按压档位。 高频字母应占用更靠前的档位。先统计 $26$ 个频次，从大到小排序后，第 $i$ 个字母的档位为 $⌊ i/8 ⌋ + 1$。 排序后按这一公式加权求和即可。
// 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 word 的长度，而 \Sigma 是字符串 word 中出现的字母集合。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
namespace method1 {
class Solution {
public:
    int minimumPushes(string word) {
        vector<int> cnt(26);
        for (char& c : word) {
            ++cnt[c - 'a'];
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(cnt.rbegin(), cnt.rend());
        int ans = 0;
        for (int i = 0; i < 26; ++i) {
            ans += (i / 8 + 1) * cnt[i];
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
