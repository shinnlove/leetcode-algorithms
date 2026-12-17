// LeetCode 76 · 最小覆盖子串 / Minimum Window Substring · Hard
// 配套笔记  ../LT_0076_滑动窗口_最小覆盖子串.md
// 维护需求覆盖，满足后尽量缩小。
// 手算样例 1（参数列表 → 参考结果）  ["ADOBECODEBANC","ABC"] → "BANC"
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #51
// https://leetcode.cn/problems/minimum-window-substring/
// 计数 + 双指针、滑动窗口、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0076.Minimum%20Window%20Substring/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 双指针
// 若枚举 $s$ 的所有子串再检查是否覆盖 $t$，窗口有 $O(m^2)$ 个， $m ≤ 10^5$ 无法通过。进阶要求 $O(m+n)$。 覆盖一旦成立，左端多余字符可以移出窗口；尚未覆盖则只能继续右扩。因此维护 $t$ 的字符配额 $need$、窗口计数 $window$，并用 $cnt$ 记录已经凑齐的必要出现次数，判断覆盖只需常数时间。右指针扫描 $s$，窗口合法时尽量收缩左端并记录最短区间。 我们用一个哈希表或数组 $need$ 统计字符串 $t$ 中每个字符出现的次数，用另一个哈希表或数组 $window$ 统计滑动窗口中每个字符出现的次数。另外，定义两个指针 $l$ 和 $r$ 分别指向窗口的左右边界，变量 $cnt$ 表示窗口中已经包含了 $t$ 中的多少个字符，变量 $k$ 和 $mi$ 分别表示最小覆盖子串的起始位置和长度。
// 时间复杂度 O(m + n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 s 和 t 的长度；而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 128。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0076.Minimum%20Window%20Substring/README.md
namespace method1 {
class Solution {
public:
    string minWindow(string s, string t) {
        vector<int> need(128, 0);
        vector<int> window(128, 0);
        for (char c : t) {
            // 1. need 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++need[c];
        }

        int m = s.length(), n = t.length();
        int k = -1, mi = m + 1, cnt = 0;

        for (int l = 0, r = 0; r < m; ++r) {
            char c = s[r];
            if (++window[c] <= need[c]) {
                ++cnt;
            }

            while (cnt == n) {
                // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                if (r - l + 1 < mi) {
                    mi = r - l + 1;
                    k = l;
                }

                c = s[l];
                if (window[c] <= need[c]) {
                    --cnt;
                }
                // 3. window 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --window[c];
                ++l;
            }
        }

        return k < 0 ? "" : s.substr(k, mi);
    }
};
}

// 解法 2 · 滑动窗口
// We want the smallest window in `s` that contains all characters of `t` (with the right counts). Instead of checking all substrings, we use a sliding window: - Expand the window by moving the right pointer `r` and adding characters into a `window` map. - Once the window has all required characters (i.e., it "covers" `t`), we try to shrink it from the left with pointer `l` to make it as small as possible while still valid.
// 时间: O(n + m) 空间: O(k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
namespace method2 {
class Solution {
public:
    string minWindow(string s, string t) {
        if (t.empty()) return "";

        unordered_map<char, int> countT, window;
        for (char c : t) {
            // 1. countT 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            countT[c]++;
        }

        int have = 0, need = countT.size();
        pair<int, int> res = {-1, -1};
        // 2. 给 resLen 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int resLen = INT_MAX;
        int l = 0;

        for (int r = 0; r < s.length(); r++) {
            char c = s[r];
            // 3. window 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            window[c]++;

            if (countT.count(c) && window[c] == countT[c]) {
                have++;
            }

            while (have == need) {
                if ((r - l + 1) < resLen) {
                    resLen = r - l + 1;
                    res = {l, r};
                }

                window[s[l]]--;
                if (countT.count(s[l]) && window[s[l]] < countT[s[l]]) {
                    have--;
                }
                l++;
            }
        }

        return resLen == INT_MAX ? "" : s.substr(res.first, resLen);
    }
};
}

// 解法 3 · 枚举所有候选
// We want the smallest substring of `s` that contains all characters of `t` (with the right counts). The brute-force way is to try every possible substring of `s` and check whether it covers all the characters in `t`. For each starting index, we expand the end index and keep a frequency map for the current substring. Whenever the substring has all required characters, we see if it's the smallest one so far. This is simple to …
// 时间: O(m + n ^ 2 * u) 空间: O(k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
namespace method3 {
class Solution {
public:
    string minWindow(string s, string t) {
        if (t.empty()) return "";

        unordered_map<char, int> countT;
        for (char c : t) {
            // 1. countT 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            countT[c]++;
        }

        pair<int, int> res = {-1, -1};
        // 2. 给 resLen 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int resLen = INT_MAX;

        for (int i = 0; i < s.length(); i++) {
            unordered_map<char, int> countS;
            for (int j = i; j < s.length(); j++) {
                // 3. countS 以 s[j] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                countS[s[j]]++;

                bool flag = true;
                for (auto &[c, cnt] : countT) {
                    if (countS[c] < cnt) {
                        flag = false;
                        break;
                    }
                }

                if (flag && (j - i + 1) < resLen) {
                    resLen = j - i + 1;
                    res = {i, j};
                }
            }
        }

        return resLen == INT_MAX ? "" : s.substr(res.first, resLen);
    }
};
}

using Solution = method1::Solution;
