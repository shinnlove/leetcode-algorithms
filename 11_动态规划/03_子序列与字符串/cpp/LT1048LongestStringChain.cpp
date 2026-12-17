// LeetCode 1048 · 最长字符串链 / Longest String Chain · Medium
// 配套笔记  ../LT_1048_动态规划_最长字符串链.md
// 手算样例 1（参数列表 → 参考结果）  [["a","b","ba","bca","bda","bdca"]] → 4
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #568
// https://leetcode.cn/problems/longest-string-chain/
// 动态规划、动态规划 + 哈希表、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-string-chain.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 词链要求每次只多一个字符， $n≤ 1000$、串长 $≤ 16$，可按长度排序后做序列 DP。以 $i$ 结尾的最长链，来自某个长度恰少 $1$ 且为前身的 $j$。 双指针判断 $a$ 能否通过插入一个字符得到 $b$。对每个 $i$ 枚举更短的 $j$，满足前身则用 $f[j]+1$ 更新 $f[i]$。 答案为 $f$ 的最大值。 我们先将 $words$ 按照字符串长度从小到大排序。定义 $f[i]$ 表示以 $words[i]$ 结尾的最长词链长度，初始时 $f[i] = 1$。 对于每个 $i$，我们枚举 $j \in [0, i)$。如果 $words[j]$ 是 $words[i]$ 的前身，则更新 $f[i] = max(f[i], f[j] + 1)$。判断前身时，两个字符串的长度需相差 $1$，且较短串可由较长串删除恰好一个字符得到。 答案为 $max(f)$。
// 时间复杂度 O(n^2L)，空间复杂度 O(n)。其中 n 是数组长度，而 L 是字符串的最大长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
namespace method1 {
class Solution {
public:
    int longestStrChain(vector<string>& words) {
        // 1. 直接重排 words 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(words, [](const string& a, const string& b) { return a.size() < b.size(); });
        int n = words.size();
        // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            for (int j = 0; j < i; ++j) {
                if (check(words[j], words[i])) {
                    // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], f[j] + 1);
                }
            }
            ans = max(ans, f[i]);
        }
        return ans;
    }

    bool check(const string& a, const string& b) {
        if (a.size() + 1 != b.size()) {
            return false;
        }
        int i = 0;
        for (char c : b) {
            if (i < a.size() && a[i] == c) {
                ++i;
            }
        }
        return i == a.size();
    }
};
}

// 解法 2 · 动态规划 + 哈希表
// 方法一对每个 $i$ 扫描全部更短单词，即使长度差不是 $1$。前身由删去 $w$ 的一个字符唯一确定，至多 $L$ 个候选，可用哈希表按单词取值。 仍按长度排序，对当前 $w$ 枚举删除一位得到的 $p$，用 $f[p]+1$ 更新 $f[w]$。时间降为 $O(n × L^2)$。 我们同样先将 $words$ 按长度排序。用哈希表 $f$ 记录每个单词对应的最长词链长度。 对于当前单词 $w$，枚举删除其中一个字符得到的前身 $p$。若 $p$ 已在哈希表中，则可以用 $f[p] + 1$ 更新 $f[w]$。 答案为所有 $f[w]$ 的最大值。
// 时间复杂度 O(n × L^2)，空间复杂度 O(n × L)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1048.Longest%20String%20Chain/README.md
namespace method2 {
class Solution {
public:
    int longestStrChain(vector<string>& words) {
        // 1. 直接重排 words 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(words, [](const string& a, const string& b) { return a.size() < b.size(); });
        unordered_map<string, int> f;
        int ans = 0;
        for (auto& w : words) {
            int x = 1;
            for (int i = 0; i < w.size(); ++i) {
                string pred = w.substr(0, i) + w.substr(i + 1);
                // 2. x 是滚动维护的历史最大值。新候选 f[pred] + 1 不能改进时保留原值。
                x = max(x, f[pred] + 1);
            }
            f[w] = x;
            // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, x);
        }
        return ans;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// A word chain is built by repeatedly adding one character to form the next word. If we think backwards, each word can potentially extend to multiple shorter words by removing one character at a time. We can model this as a graph where each word points to its predecessors (words formed by deleting one character). For each word, we try removing each character one at a time and check if that predecessor exists in our word list.…
// 时间: O(n * m ^ 2) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-string-chain.md
namespace method3 {
class Solution {
public:
    int longestStrChain(vector<string>& words) {
        sort(words.begin(), words.end(), [](const string& a, const string& b) {
            return b.length() < a.length();
        });

        unordered_map<string, int> wordIndex;
        for (int i = 0; i < words.size(); i++) {
            wordIndex[words[i]] = i;
        }

        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(words.size(), -1);
        int maxChain = 1;
        for (int i = 0; i < words.size(); i++) {
            // 2. maxChain 是滚动维护的历史最大值。新候选 dfs(i, words, wordIndex, dp) 不能改进时保留原值。
            maxChain = max(maxChain, dfs(i, words, wordIndex, dp));
        }
        return maxChain;
    }

private:
    int dfs(int i, vector<string>& words, unordered_map<string, int>& wordIndex, vector<int>& dp) {
        if (dp[i] != -1) {
            // 3. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[i];
        }

        int res = 1;
        string w = words[i];
        for (int j = 0; j < w.length(); j++) {
            string pred = w.substr(0, j) + w.substr(j + 1);
            if (wordIndex.find(pred) != wordIndex.end()) {
                res = max(res, 1 + dfs(wordIndex[pred], words, wordIndex, dp));
            }
        }
        dp[i] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
