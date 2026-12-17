// LeetCode 3090 · 每个字符最多出现两次的最长子字符串 / Maximum Length Substring With Two Occurrences · Easy
// 配套笔记  ../LT_3090_滑动窗口_每个字符最多出现两次的最长子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["bcbbbcba"] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #577
// https://leetcode.cn/problems/maximum-length-substring-with-two-occurrences/
// 双指针、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3090.Maximum%20Length%20Substring%20With%20Two%20Occurrences/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3090.%20Maximum%20Length%20Substring%20With%20Two%20Occurrences
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 子串中每个字符至多出现两次。 $n ≤ 100$，枚举子串可行，但约束是典型的滑动窗口。 右端纳入字符后，若某计数超过 $2$，左端必须右移直到该计数回到 $2$。窗口合法时更新最大长度。 哈希计数配合双指针一遍扫描。 我们用两个指针 $l$ 和 $r$ 来维护一个滑动窗口，用一个数组 $cnt$ 来记录窗口中每个字符的出现次数。 每一次，我们将指针 $r$ 对应的字符 $c$ 加入窗口，然后判断 $cnt[c]$ 是否大于 $2$，如果大于 $2$，则将指针 $l$ 循环右移，直到 $cnt[c]$ 小于等于 $2$。此时，我们更新答案 $ans = max(ans, r - l + 1)$。 最终，我们返回答案 $ans$。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 \Sigma 为字符集，本题中 \Sigma = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3090.Maximum%20Length%20Substring%20With%20Two%20Occurrences/README.md
namespace method1 {
class Solution {
public:
    int maximumLengthSubstring(string s) {
        int ans = 0;
        int cnt[26]{};
        for (int l = 0, r = 0; r < s.size(); ++r) {
            int idx = s[r] - 'a';
            // 1. cnt 以 idx 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[idx];
            while (cnt[idx] > 2) {
                // 2. cnt 以 s[l++] - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --cnt[s[l++] - 'a'];
            }
            // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans = max(ans, r - l + 1);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3090.%20Maximum%20Length%20Substring%20With%20Two%20Occurrences
namespace method2 {
class Solution {
 public:
  int maximumLengthSubstring(string s) {
    int ans = 0;
    vector<int> count(26);

    for (int l = 0, r = 0; r < s.length(); ++r) {
      // 1. count 以 s[r] - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[s[r] - 'a'];
      while (count[s[r] - 'a'] > 2)
        // 2. count 以 s[l++] - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        --count[s[l++] - 'a'];
      ans = max(ans, r - l + 1);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
