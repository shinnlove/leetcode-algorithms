// LeetCode 2268 · 最少按键次数 / Minimum Number of Keypresses · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1719
// https://leetcode.cn/problems/minimum-number-of-keypresses/
// 计数 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 贪心
// 九个按键，每个最多映射三个字母，按键次数等于该字母在映射中的位置。 $|s| ≤ 10^5$，应让出现次数多的字母占用靠前的键位。 统计频率后从大到小排列：前 $9$ 个字母各按 $1$ 次，接下来 $9$ 个按 $2$ 次，以此类推。第 $i$ 个频率乘当前层数 $k$，每放满 $9$ 个就把 $k$ 加一。
// 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符串 s 中出现的字符集合，本题中 \Sigma 是小写字母集合，因此 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
namespace method1 {
class Solution {
public:
    int minimumKeypresses(string s) {
        int cnt[26]{};
        for (char& c : s) {
            ++cnt[c - 'a'];
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(cnt), end(cnt), greater<int>());
        int ans = 0, k = 1;
        for (int i = 1; i <= 26; ++i) {
            ans += k * cnt[i - 1];
            if (i % 9 == 0) {
                ++k;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
