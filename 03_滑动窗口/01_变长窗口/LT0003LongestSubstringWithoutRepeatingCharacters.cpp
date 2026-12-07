// LeetCode 3 · 无重复字符的最长子串 / Longest Substring Without Repeating Characters · Medium
// 03_滑动窗口 / 01_变长窗口 · 全局 #10
// https://leetcode.cn/problems/longest-substring-without-repeating-characters/
// 记录字符上次位置并跳转左边界、滑动窗口逐个移除重复字符、枚举起点，用集合检查扩展
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3.%20Longest%20Substring%20Without%20Repeating%20Characters
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0003.Longest%20Substring%20Without%20Repeating%20Characters/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-without-duplicates.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记录字符上次位置并跳转左边界
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(128) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3.%20Longest%20Substring%20Without%20Repeating%20Characters
namespace method1 {
class Solution {
 public:
  int lengthOfLongestSubstring(string s) {
    int ans = 0;
    vector<int> count(128);

    for (int l = 0, r = 0; r < s.length(); ++r) {
      ++count[s[r]];
      while (count[s[r]] > 1)
        --count[s[l++]];
      ans = max(ans, r - l + 1);
    }

    return ans;
  }
};
}

// 解法 2 · 滑动窗口逐个移除重复字符
// 若枚举所有子串再判断是否含有重复字符，时间复杂度至少为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 子串之间大量重叠：一旦区间 $[l, r]$ 已经不含重复字符，右端再纳入字符 $c$ 时，只需处理 $c$ 是否在窗口内再次出现，而不必重新扫描整段。若出现重复，合法解不可能再包含左侧多出来的那个 $c$，应当右移 $l$。用计数表维护 $cnt[c]$，大于 $1$ 时收缩左端，直到 $c$ 只出现一次；此时当前窗口就是以 $r$ 结尾的最长无重复子串。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 \Sigma 表示字符集，这里 \Sigma 的大小为 128。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0003.Longest%20Substring%20Without%20Repeating%20Characters/README.md
namespace method2 {
class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        int cnt[128]{};
        int ans = 0, n = s.size();
        for (int l = 0, r = 0; r < n; ++r) {
            ++cnt[s[r]];
            while (cnt[s[r]] > 1) {
                --cnt[s[l++]];
            }
            ans = max(ans, r - l + 1);
        }
        return ans;
    }
};
}

// 解法 3 · 枚举起点，用集合检查扩展
// The brute-force idea is to try starting a substring at every index and keep extending it until we see a repeated character. For each starting point, we use a set to track the characters we’ve seen so far. As soon as a duplicate appears, that substring can’t grow anymore, so we stop and record its length. By doing this for every index, we are guaranteed to find the longest valid substring, though the approach is slow.
// 时间: O(n * m) 空间: O(m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-without-duplicates.md
namespace method3 {
class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        int res = 0;
        for (int i = 0; i < s.size(); i++) {
            unordered_set<char> charSet;
            for (int j = i; j < s.size(); j++) {
                if (charSet.find(s[j]) != charSet.end()) {
                    break;
                }
                charSet.insert(s[j]);
            }
            res = max(res, (int)charSet.size());
        }
        return res;
    }
};
}

using Solution = method1::Solution;
