// LeetCode 2559 · 统计范围内的元音字符串数 / Count Vowel Strings in Ranges · Medium
// 配套笔记  ../LT_2559_二分查找_统计范围内的元音字符串数.md
// 手算样例 1（参数列表 → 参考结果）  [["aba","bcb","ece","aa","e"],[[0,2],[1,4],[1,1]]] → [2,3,0]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1208
// https://leetcode.cn/problems/count-vowel-strings-in-ranges/
// 预处理 + 二分查找、前缀和、前缀和 + Bitmask
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 二分查找
// 若干区间查询：有多少单词首尾都是元音。每次现场判断区间内每个单词， $q$ 与 $n$ 达 $10^5$ 时过慢。 预处理出所有满足条件的下标，有序存放。一次查询变成“有多少下标落在 $[l,r]$”，两次二分之差即可。
// 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
namespace method1 {
class Solution {
public:
    vector<int> vowelStrings(vector<string>& words, vector<vector<int>>& queries) {
        unordered_set<char> vowels = {'a', 'e', 'i', 'o', 'u'};
        vector<int> nums;
        for (int i = 0; i < words.size(); ++i) {
            char a = words[i][0], b = words[i].back();
            if (vowels.count(a) && vowels.count(b)) {
                nums.push_back(i);
            }
        }
        vector<int> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int cnt = upper_bound(nums.begin(), nums.end(), r) - lower_bound(nums.begin(), nums.end(), l);
            ans.push_back(cnt);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 方法一每次查询仍需对数开销。把是否为元音串写成 $0/1$ 前缀和后，区间计数就是 $s[r+1]-s[l]$，单次 $O(1)$。
// 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
namespace method2 {
class Solution {
public:
    vector<int> vowelStrings(vector<string>& words, vector<vector<int>>& queries) {
        unordered_set<char> vowels = {'a', 'e', 'i', 'o', 'u'};
        int n = words.size();
        int s[n + 1];
        s[0] = 0;
        for (int i = 0; i < n; ++i) {
            char a = words[i][0], b = words[i].back();
            s[i + 1] = s[i] + (vowels.count(a) && vowels.count(b));
        }
        vector<int> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            ans.push_back(s[r + 1] - s[l]);
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和 + Bitmask
// Instead of using a hash set to check vowels, we can use a bitmask. Since there are only 5 vowels and 26 letters, we can represent which characters are vowels using a single integer where bit `i` is set if the character at position `i` (`'a' + i`) is a vowel. Checking if a character is a vowel becomes a simple bitwise AND operation.
// 时间: O(n + m) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
namespace method3 {
class Solution {
public:
    vector<int> vowelStrings(vector<string>& words, vector<vector<int>>& queries) {
        int vowels = 0;
        for (char c : string("aeiou")) {
            vowels |= (1 << (c - 'a'));
        }

        int n = words.size();
        vector<int> prefix(n + 1);
        for (int i = 0; i < n; i++) {
            int f = words[i][0] - 'a';
            int l = words[i].back() - 'a';
            int isVowel = ((1 << f) & vowels) && ((1 << l) & vowels);
            prefix[i + 1] = prefix[i] + isVowel;
        }

        vector<int> res;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            res.push_back(prefix[r + 1] - prefix[l]);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
