// LeetCode 3014 · 输入单词需要的最少按键次数 I / Minimum Number of Pushes to Type Word I · Easy
// 配套笔记  ../LT_3014_贪心_输入单词需要的最少按键次数_I.md
// 手算样例 1（参数列表 → 参考结果）  ["abcde"] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #830
// https://leetcode.cn/problems/minimum-number-of-pushes-to-type-word-i/
// 贪心、排序、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3014.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3014.%20Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 字母互不相同且长度不超过 $26$，八个按键上只能按出现顺序分配。每种字母按一次、两次……的代价随该键已放字母数递增。 因各字母只出现一次，最优是把它们尽量均匀地摊到 $8$ 个键上，即先填满每一轮的 $8$ 个「第 $k$ 次」位置。 按轮次累加 $k × 8$，最后一轮用余数即可，不必真正分配字母。 我们注意到，字符串 $word$ 中的所有字母都是不同的，因此，我们贪心地将字母均匀地分配到 $8$ 个按键上，即可使得按键次数最少。
// 时间复杂度 O(n / 8)，空间复杂度 O(1)。其中 n 是字符串 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3014.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20I/README.md
namespace method1 {
class Solution {
public:
    int minimumPushes(string word) {
        int n = word.size();
        int ans = 0, k = 1;
        for (int i = 0; i < n / 8; ++i) {
            ans += k * 8;
            ++k;
        }
        ans += k * (n % 8);
        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数
// 时间 O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3014.%20Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20I
namespace method2 {
class Solution {
 public:
  int minimumPushes(string word) {
    int ans = 0;
    vector<int> count(26);

    for (const char c : word)
      // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[c - 'a'];

    ranges::sort(count, greater<>());

    for (int i = 0; i < 26; ++i)
      ans += count[i] * (i / 8 + 1);

    return ans;
  }
};
}

using Solution = method1::Solution;
