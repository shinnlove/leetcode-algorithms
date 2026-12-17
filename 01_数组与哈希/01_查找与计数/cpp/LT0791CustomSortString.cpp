// LeetCode 791 · 自定义字符串排序 / Custom Sort String · Medium
// 配套笔记  ../LT_0791_数组与哈希_自定义字符串排序.md
// 手算样例 1（参数列表 → 参考结果）  ["cba","abcd"] → "cbad"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #593
// https://leetcode.cn/problems/custom-sort-string/
// 自定义排序、字符计数、Frequency Count
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/custom-sort-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// $s$ 要按 $order$ 中的相对顺序重排，未出现的字符顺序任意。直接按 $order$ 下标当键排序即可。 不在 $order$ 中的键取 $0$，会聚在前面，仍满足「相对顺序」的要求。 一种比较直接的思路是，用哈希表或数组 $d$ 记录字符串 $order$ 中每个字符的位置，然后对字符串 $s$ 中每个字符按照其在 $d$ 中的位置进行排序。如果某个字符不在 $d$ 中，我们可以将其位置置为 $0$。
// 时间复杂度 O(m + n log n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 order 和 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
namespace method1 {
class Solution {
public:
    string customSortString(string order, string s) {
        int d[26] = {0};
        for (int i = 0; i < order.size(); ++i) d[order[i] - 'a'] = i;
        sort(s.begin(), s.end(), [&](auto a, auto b) { return d[a - 'a'] < d[b - 'a']; });
        return s;
    }
};
}

// 解法 2 · 字符计数
// 排序多了 $nlog n$。先计数，再按 $order$ 依次输出对应个数，剩余字符任意追加，线性即可。 我们还可以先统计 $s$ 中每个字符的出现次数，存储在 $cnt$ 数组中。 然后把字符串 $s$ 在 $order$ 中出现的字符按照 $order$ 中的顺序排序，添加到结果字符串中。最后把剩余的字符直接追加到结果字符串中。
// 时间复杂度 O(m+n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 order 和 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0791.Custom%20Sort%20String/README.md
namespace method2 {
class Solution {
public:
    string customSortString(string order, string s) {
        int cnt[26] = {0};
        // cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char& c : s) ++cnt[c - 'a'];
        string ans;
        for (char& c : order)
            while (cnt[c - 'a']-- > 0) ans += c;
        for (int i = 0; i < 26; ++i)
            if (cnt[i] > 0) ans += string(cnt[i], i + 'a');
        return ans;
    }
};
}

// 解法 3 · Frequency Count
// Instead of sorting, we can build the result string directly by counting character frequencies. Since we know the desired order of characters, we first iterate through `order` and append each character as many times as it appears in `s`. Then we handle any remaining characters not in `order` by iterating through the alphabet. This avoids the `O(n log n)` sorting overhead.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/custom-sort-string.md
namespace method3 {
class Solution {
public:
    string customSortString(string order, string s) {
        vector<int> count(26, 0);
        for (char c : s) {
            // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[c - 'a']++;
        }

        string res;
        for (char c : order) {
            int idx = c - 'a';
            while (count[idx] > 0) {
                // 2. 本轮对 res 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                res += c;
                count[idx]--;
            }
        }

        for (int idx = 0; idx < 26; ++idx) {
            char c = 'a' + idx;
            while (count[idx] > 0) {
                res += c;
                // 3. count 以 idx 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[idx]--;
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
