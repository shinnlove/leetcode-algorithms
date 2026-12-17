// LeetCode 1297 · 子串的最大出现次数 / Maximum Number of Occurrences of a Substring · Medium
// 配套笔记  ../LT_1297_滑动窗口_子串的最大出现次数.md
// 手算样例 1（参数列表 → 参考结果）  ["aababcaab",2,3,4] → 2
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1084
// https://leetcode.cn/problems/maximum-number-of-occurrences-of-a-substring/
// 哈希表 + 枚举、滑动窗口 + 字符串哈希
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 满足字母种类与长度约束的子串中，出现次数最大者。更长的合法串若出现 $t$ 次，其长度为 $minSize$ 的前缀也至少出现 $t$ 次，故只需统计长度为 $minSize$ 且字母种类不超过 $maxLetters$ 的子串。 $n ≤ 10^5$、 $minSize ≤ 26$，枚举所有该长窗口并用集合判种类，哈希表计数取最大。
// 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为字符串 s 的长度以及 minSize 的大小。本题中 m 不超过 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
namespace method1 {
class Solution {
public:
    int maxFreq(string s, int maxLetters, int minSize, int maxSize) {
        int ans = 0;
        unordered_map<string, int> cnt;
        for (int i = 0; i < s.size() - minSize + 1; ++i) {
            string t = s.substr(i, minSize);
            unordered_set<char> ss(t.begin(), t.end());
            if (ss.size() <= maxLetters) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, ++cnt[t]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 滑动窗口 + 字符串哈希
// 方法一以字符串为键，每窗口 $O(minSize)$ 建串。滑动窗口维护种类数，字符串哈希使子串键变成 $O(1)$ 整数，总时间线性。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
namespace method2 {
class Hashing {
public:
    vector<long long> p, h;
    long long mod;

    Hashing(const string& word)
        : Hashing(word, 13331, 998244353) {}

    Hashing(const string& word, long long base, long long mod)
        : mod(mod) {
        int n = word.size();
        p.assign(n + 1, 1);
        h.assign(n + 1, 0);
        for (int i = 1; i <= n; i++) {
            p[i] = p[i - 1] * base % mod;
            h[i] = (h[i - 1] * base + word[i - 1]) % mod;
        }
    }

    long long query(int l, int r) {
        // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
};

class Solution {
public:
    int maxFreq(string s, int maxLetters, int minSize, int maxSize) {
        int n = s.size();
        Hashing hashing(s);
        vector<int> freq(256, 0);
        int k = 0;
        int ans = 0;
        unordered_map<long long, int> cnt;

        for (int i = 1; i <= n; i++) {
            if (++freq[s[i - 1]] == 1) {
                k++;
            }

            if (i >= minSize) {
                if (k <= maxLetters) {
                    long long x = hashing.query(i - minSize + 1, i);
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, ++cnt[x]);
                }
                int j = i - minSize;
                if (--freq[s[j]] == 0) {
                    k--;
                }
            }
        }

        return ans;
    }
};
}

// 解法 3 · 哈希计数
// 与首解相比，省去哈希集合。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1297.%20Maximum%20Number%20of%20Occurrences%20of%20a%20Substring
namespace method3 {
class Solution {
 public:
  int maxFreq(string s, int maxLetters, int minSize, int maxSize) {
    // Greedily consider strings with `minSize`, so ignore `maxSize`.
    int ans = 0;
    int letters = 0;
    vector<int> count(26);
    unordered_map<string, int> substringCount;

    for (int l = 0, r = 0; r < s.length(); ++r) {
      if (++count[s[r] - 'a'] == 1)
        ++letters;
      // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      while (letters > maxLetters || r - l + 1 > minSize)
        if (--count[s[l++] - 'a'] == 0)
          --letters;
      if (r - l + 1 == minSize)
        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, ++substringCount[s.substr(l, minSize)]);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
