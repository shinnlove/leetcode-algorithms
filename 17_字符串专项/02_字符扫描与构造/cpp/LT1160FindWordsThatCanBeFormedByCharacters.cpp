// LeetCode 1160 · 拼写单词 / Find Words That Can Be Formed by Characters · Easy
// 配套笔记  ../LT_1160_字符串专项_拼写单词.md
// 手算样例 1（参数列表 → 参考结果）  [["cat","bt","hat","tree"],"atach"] → 6
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #944
// https://leetcode.cn/problems/find-words-that-can-be-formed-by-characters/
// 计数、Hash Table
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1160.Find%20Words%20That%20Can%20Be%20Formed%20by%20Characters/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-words-that-can-be-formed-by-characters.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 单词能否由 $chars$ 拼出，取决于每种字母的用量不超过库存。对每个单词再扫描 $chars$ 会重复计数。先统计 $chars$ 的频次，再对每个词做频次比较：任一字母超出则不可用，否则把词长累加。字母表大小为常数，比较为线性。
// 时间复杂度 O(L)，空间复杂度 O(C)。其中 L 为题目中所有字符串的长度之和；而 C 为字符集的大小，本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1160.Find%20Words%20That%20Can%20Be%20Formed%20by%20Characters/README.md
namespace method1 {
class Solution {
public:
    int countCharacters(vector<string>& words, string chars) {
        int cnt[26]{};
        for (char& c : chars) {
            // cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
        }
        int ans = 0;
        for (auto& w : words) {
            int wc[26]{};
            bool ok = true;
            for (auto& c : w) {
                int i = c - 'a';
                if (++wc[i] > cnt[i]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                ans += w.size();
            }
        }
        return ans;
    }
};
}

// 解法 2 · Hash Table
// Since we only have lowercase letters, we can use a fixed-size array of 26 elements instead of a hash map. This is more cache-friendly and avoids hash function overhead. We decrement counts as we use characters and reset the array for each new word using a stored original copy.
// 时间: O(n + (m * k)) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-words-that-can-be-formed-by-characters.md
namespace method2 {
class Solution {
public:
    int countCharacters(vector<string>& words, string chars) {
        vector<int> count(26, 0);
        for (char c : chars) {
            // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[c - 'a']++;
        }

        vector<int> org = count;
        int res = 0;

        for (string& w : words) {
            bool good = true;
            for (char& c : w) {
                int i = c - 'a';
                // 2. count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[i]--;
                if (count[i] < 0) {
                    good = false;
                    break;
                }
            }
            if (good) {
                res += w.length();
            }
            for (int i = 0; i < 26; i++) {
                count[i] = org[i];
            }
        }
        return res;
    }
};
}

// 解法 3 · 字典统计
// 这个题说字母表的每个字符只能使用一次，可以想到我们统计每个字符出现的次数，然后也判断每个单词中的字符次数进行判断就好了。 1. 使用字典统计给出的字母表中每个字符出现的次数； 2. 使用字典统计词汇表中每个单词中的每个字符出现的次数； 3. 如果该单词中的每个字符出现的次数都小于字母表中对应字符出现的次数，那么说明可以使用字母表构成该单词。 C++代码如下：
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1100-1199/1160.%20Find%20Words%20That%20Can%20Be%20Formed%20by%20Characters%20%E6%8B%BC%E5%86%99%E5%8D%95%E8%AF%8D.md
namespace method3 {
class Solution {
public:
    int countCharacters(vector<string>& words, string chars) {
        unordered_map<char, int> chars_count;
        for (char c : chars) {
            chars_count[c] ++;
        }
        int res = 0;
        for (string& word : words) {
            unordered_map<char, int> word_count;
            for (char c: word) {
                word_count[c] ++;
            }
            bool can_form = true;
            for (auto& wc_iter : word_count) {
                if (chars_count[wc_iter.first] < wc_iter.second) {
                    can_form = false;
                    break;
                }
            }
            if (can_form) {
                res += word.size();
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
