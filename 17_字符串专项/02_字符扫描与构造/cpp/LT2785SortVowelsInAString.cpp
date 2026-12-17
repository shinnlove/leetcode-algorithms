// LeetCode 2785 · 将字符串中的元音字母排序 / Sort Vowels in a String · Medium
// 配套笔记  ../LT_2785_字符串专项_将字符串中的元音字母排序.md
// 手算样例 1（参数列表 → 参考结果）  ["lEetcOde"] → "lEOtcede"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1205
// https://leetcode.cn/problems/sort-vowels-in-a-string/
// 排序、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 只对元音按 ASCII 排序，辅音位置不动。把整串排序会打乱辅音。 抽出全部元音排序，再按原串从左到右把元音位依次写回。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string sortVowels(string s) {
        string vs;
        for (auto c : s) {
            char d = tolower(c);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                vs.push_back(c);
            }
        }
        // 直接重排 vs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(vs);
        for (int i = 0, j = 0; i < s.size(); ++i) {
            char d = tolower(s[i]);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                s[i] = vs[j++];
            }
        }
        return s;
    }
};
}

// 解法 2 · 哈希计数
// - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $s$ 的长度。 - 空间复杂度：$O(n)$。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
namespace method2 {
class Solution {
public:
    string sortVowels(string s) {
        const int VOWEL_MASK = 0x208222;
        int cnt['u' + 1]{};
        for (char ch : s) {
            if (VOWEL_MASK >> (ch & 31) & 1) {
                // 1. cnt 以 ch 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[ch]++;
            }
        }

        char j = 'A';
        for (char& ch : s) {
            if ((VOWEL_MASK >> (ch & 31) & 1) == 0) {
                continue;
            }
            // 找下一个出现次数大于 0 的元音字母
            while (cnt[j] == 0) {
                j = j == 'Z' ? 'a' : j + 1;
            }
            ch = j;
            // 2. cnt 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[j]--;
        }
        return s;
    }
};
}

// 解法 3 · 计数排序
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-vowels-in-a-string.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

// counting sort
class Solution {
public:
    string sortVowels(string s) {
        const auto& inplace_counting_sort = [](vector<int> *nums, bool is_reverse) {
            if (empty(*nums)) {
                return;
            }
            const int max_num = *max_element(cbegin(*nums), cend(*nums));
            vector<int> count(max_num + 1);
            for (const auto& num : *nums) {
                // 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[num];
            }
            for (int i = 1; i < size(count); ++i) {
                count[i] += count[i - 1];
            }
            for (int i = size(*nums) - 1; i >= 0; --i) {  // inplace but unstable sort
                while ((*nums)[i] >= 0) {
                    // 2. count 以 (*nums)[i] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    --count[(*nums)[i]];
                    const int j = count[(*nums)[i]];
                    tie((*nums)[i], (*nums)[j]) = pair((*nums)[j], ~(*nums)[i]);
                }
            }
            for (auto& num : *nums) {
                num = ~num;  // restore values
            }
            if (is_reverse) {  // unstable sort
                reverse(begin(*nums), end(*nums));
            }
        };
    
        static const string VOWELS = "AEIOUaeiou";
        unordered_map<char, int> LOOKUP;
        for (int i = 0; i < size(VOWELS); ++i) {
            LOOKUP[VOWELS[i]] = i;
        }
        vector<int> vowels;
        for (const auto& x : s) {
            if (LOOKUP.count(x)) {
                vowels.push_back(LOOKUP[x]);
            }
        }
        inplace_counting_sort(&vowels, true);
        string result;
        for (const auto& x : s) {
            if (LOOKUP.count(x)) {
                result.push_back(VOWELS[vowels.back()]);
                vowels.pop_back();
            } else {
                result.push_back(x);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
