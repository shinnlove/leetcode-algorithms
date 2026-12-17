// LeetCode 1081 · 不同字符的最小子序列 / Smallest Subsequence of Distinct Characters · Medium
// 配套笔记  ../LT_1081_栈与队列_不同字符的最小子序列.md
// 与去重字母同一贪心栈模型。
// 手算样例 1（参数列表 → 参考结果）  ["bcabc"] → "abc"
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #354
// https://leetcode.cn/problems/smallest-subsequence-of-distinct-characters/
// 栈、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1081.Smallest%20Subsequence%20of%20Distinct%20Characters/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1081.%20Smallest%20Subsequence%20of%20Distinct%20Characters
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 要在保持相对顺序的前提下让每种字符各出现一次且字典序最小。 $n≤ 1000$，可用单调栈：后面还会再出现的较大栈顶可以弹出。 记下每个字符最后出现下标。从左扫描，已在栈中则跳过；否则弹出栈顶中「比当前大且后面还有」的字符，再压入当前字符。 用集合记录栈内字符，避免重复入栈。栈中顺序即为答案。 我们用一个数组 $last$ 记录字符串 $s$ 每个字符最后一次出现的位置，用栈来保存结果字符串，用一个数组 $vis$ 或者一个整型变量 $mask$ 记录当前字符是否在栈中。 遍历字符串 $s$，对于每个字符 $c$，如果 $c$ 不在栈中，我们就需要判断栈顶元素是否大于 $c$，如果大于 $c$，且栈顶元素在后面还会出现，我们就将栈顶元素弹出，将 $c$ 压入栈中。 最后将栈中元素拼接成字符串作为结果返回。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1081.Smallest%20Subsequence%20of%20Distinct%20Characters/README.md
namespace method1 {
class Solution {
public:
    string smallestSubsequence(string s) {
        int n = s.size();
        int last[26] = {0};
        for (int i = 0; i < n; ++i) {
            last[s[i] - 'a'] = i;
        }
        string ans;
        int mask = 0;
        for (int i = 0; i < n; ++i) {
            char c = s[i];
            if ((mask >> (c - 'a')) & 1) {
                continue;
            }
            while (!ans.empty() && ans.back() > c && last[ans.back() - 'a'] > i) {
                mask ^= 1 << (ans.back() - 'a');
                ans.pop_back();
            }
            ans.push_back(c);
            mask |= 1 << (c - 'a');
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1081.%20Smallest%20Subsequence%20of%20Distinct%20Characters
namespace method2 {
class Solution {
 public:
  string smallestSubsequence(string text) {
    string ans;
    vector<int> count(128);
    vector<bool> used(128);

    for (const char c : text)
      ++count[c];

    for (const char c : text) {
      --count[c];
      if (used[c])
        continue;
      while (!ans.empty() && ans.back() > c && count[ans.back()] > 0) {
        used[ans.back()] = false;
        ans.pop_back();
      }
      used[c] = true;
      ans.push_back(c);
    }

    return ans;
  }
};
}

// 解法 3 · 哈希计数、哈希集合、栈
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-subsequence-of-distinct-characters.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    string smallestSubsequence(string text) {
        const int k = 26;
        vector<int> count(k);
        for (const auto& c : text) {
            ++count[c - 'a'];
        }

        vector<bool> lookup(k);
        string stk;
        for (const auto& c : text) {
            if (!lookup[c - 'a']) {
                while (!stk.empty() && stk.back() > c &&
                       count[stk.back() - 'a']) {
                    lookup[stk.back() - 'a'] = false;
                    stk.pop_back();
                }
                stk.push_back(c);
                lookup[c - 'a'] = true;
            }
            --count[c - 'a'];
        }
        return stk; 
    }
};
}

using Solution = method1::Solution;
