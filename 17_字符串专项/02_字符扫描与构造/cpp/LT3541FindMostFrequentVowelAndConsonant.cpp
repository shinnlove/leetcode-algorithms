// LeetCode 3541 · 找到频率最高的元音和辅音 / Find Most Frequent Vowel and Consonant · Easy
// 配套笔记  ../LT_3541_字符串专项_找到频率最高的元音和辅音.md
// 手算样例 1（参数列表 → 参考结果）  ["successes"] → 6
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1062
// https://leetcode.cn/problems/find-most-frequent-vowel-and-consonant/
// 计数、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 所求为出现次数最多的元音频次与最多的辅音频次之和，与具体字母无关。一次计数后分组取最大即可。 空类的最大频次视为 $0$，相加即答案。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字母表的大小，这里是 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
namespace method1 {
class Solution {
public:
    int maxFreqSum(string s) {
        int cnt[26]{};
        for (char c : s) {
            // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
        }
        int a = 0, b = 0;
        for (int i = 0; i < 26; ++i) {
            char c = 'a' + i;
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                // 2. a 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                a = max(a, cnt[i]);
            } else {
                // 3. b 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                b = max(b, cnt[i]);
            }
        }
        return a + b;
    }
};
}

// 解法 2 · 位运算
// - 时间复杂度：$O(n)$ 或 $O(n + |\Sigma|)$，其中 $n$ 是 $s$ 的长度，$|\Sigma|=26$ 是字符集合的大小。 - 空间复杂度：$O(|\Sigma|)$。 根据 从集合论到位运算，我们可以把元音集合 $$ \{a,e,i,o,u\} $$ 视作数字 $$ 2^0 + 2^4 + 2^8 + 2^{14} + 2^{20} = 1065233 $$ 即十六进制的 $0x104111$。 可以用位运算快速判断字母是否在元音集合中。
// 时间 O(n+A)，频数数组或哈希计数 O(A)，A 为字符集大小。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
namespace method2 {
class Solution {
public:
    int maxFreqSum(string s) {
        const int VOWEL_MASK = 0x104111;
        int cnt[26]{};
        int max_cnt[2]{};
        for (char ch : s) {
            ch -= 'a';
            int bit = VOWEL_MASK >> ch & 1;
            // cnt 以 ch 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ch]++;
            max_cnt[bit] = max(max_cnt[bit], cnt[ch]);
        }
        return max_cnt[0] + max_cnt[1];
    }
};
}

// 解法 3 · 频数表
// 时间 O(n + 26)，空间 O(26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-most-frequent-vowel-and-consonant.cpp
namespace method3 {
// Time:  O(n + 26)
// Space: O(26)

// freq table
class Solution {
public:
    int maxFreqSum(string s) {
        unordered_set<char> VOWELS = {'a', 'e', 'i', 'o', 'u'};
        vector<int> cnt(26);
        for (const auto& x : s) {
            // 1. cnt 以 x - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x - 'a'];
        }
        int mx1 = 0, mx2 = 0;
        for (int i = 0; i < size(cnt); ++i) {
            if (VOWELS.count(i + 'a')) {
                // 2. mx1 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                mx1 = max(mx1, cnt[i]);
            } else {
                // 3. mx2 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                mx2 = max(mx2, cnt[i]);
            }
        }
        return mx1 + mx2;
    }
};
}

using Solution = method1::Solution;
