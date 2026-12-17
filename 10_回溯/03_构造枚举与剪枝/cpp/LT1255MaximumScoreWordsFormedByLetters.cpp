// LeetCode 1255 · 得分最高的单词集合 / Maximum Score Words Formed by Letters · Hard
// 配套笔记  ../LT_1255_回溯_得分最高的单词集合.md
// 手算样例 3（参数列表 → 参考结果）  [["leetcode"],["l","e","t","c","o","d"],[0,0,1,1,1,0,0,0,0,0,0,1,0,0,1,0,0,0,0,1,0,0,0,0,0,0]] → 0
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1282
// https://leetcode.cn/problems/maximum-score-words-formed-by-letters/
// 二进制枚举、回溯、回溯 + Precomputation
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1255.Maximum%20Score%20Words%20Formed%20by%20Letters/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-words-formed-by-letters.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二进制枚举
// 单词至多 $14$ 个，子集 $2^{14}$ 可枚举。一组单词合法当且仅当所用字母不超过 $letters$ 的存量。 先统计字母表，再对每个非空掩码拼接被选单词并核对计数，合法则按 $score$ 计分取最大。二进制枚举穷尽选择，计数比较落实字母约束。
// 时间复杂度 O(2^n n × M)，空间复杂度 O(C)。其中 n 和 M 分别为单词集合中单词的个数和单词的最大长度；而 C 为字母表中字母的个数，本题中 C=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1255.Maximum%20Score%20Words%20Formed%20by%20Letters/README.md
namespace method1 {
class Solution {
public:
    int maxScoreWords(vector<string>& words, vector<char>& letters, vector<int>& score) {
        int cnt[26]{};
        for (char& c : letters) {
            cnt[c - 'a']++;
        }
        int n = words.size();
        int ans = 0;
        for (int i = 0; i < 1 << n; ++i) {
            int cur[26]{};
            for (int j = 0; j < n; ++j) {
                if (i >> j & 1) {
                    for (char& c : words[j]) {
                        cur[c - 'a']++;
                    }
                }
            }
            bool ok = true;
            int t = 0;
            for (int j = 0; j < 26; ++j) {
                if (cur[j] > cnt[j]) {
                    ok = false;
                    break;
                }
                t += cur[j] * score[j];
            }
            if (ok && ans < t) {
                ans = t;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 回溯
// We need to select a subset of words to maximize total score, where each word consumes letters from a shared pool. This is a classic subset selection problem. For each word, we decide whether to include it (if we have enough letters) or skip it. We explore all valid combinations using recursion and backtracking, restoring the letter counts after each recursive call.
// 时间: O(2 ^ n * (w + m) + N) 空间: O(n + w)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-words-formed-by-letters.md
namespace method2 {
class Solution {
public:
    vector<int> letterCnt = vector<int>(26, 0);
    vector<int> score;
    vector<string> words;

    int maxScoreWords(vector<string>& words, vector<char>& letters, vector<int>& score) {
        this->words = words;
        this->score = score;

        for (char c : letters) {
            letterCnt[c - 'a']++;
        }

        return backtrack(0);
    }

    bool canFormWord(string& word) {
        vector<int> wordCnt(26, 0);
        for (char c : word) {
            wordCnt[c - 'a']++;
            if (wordCnt[c - 'a'] > letterCnt[c - 'a']) {
                return false;
            }
        }
        return true;
    }

    int getScore(string& word) {
        int res = 0;
        for (char c : word) {
            res += score[c - 'a'];
        }
        return res;
    }

    int backtrack(int i) {
        if (i == words.size()) {
            return 0;
        }

        int res = backtrack(i + 1);  // skip
        if (canFormWord(words[i])) {  // include (when possible)
            for (char c : words[i]) {
                letterCnt[c - 'a']--;
            }
            res = max(res, getScore(words[i]) + backtrack(i + 1));
            for (char c : words[i]) {
                letterCnt[c - 'a']++;
            }
        }

        return res;
    }
};
}

// 解法 3 · 回溯 + Precomputation
// The basic backtracking approach recalculates letter frequencies and scores for each word during recursion. We can speed this up by precomputing the frequency array and score for each word upfront. This avoids redundant character-by-character processing and makes the validity check and score lookup constant time operations.
// 时间: O(m * 2 ^ n + N) 空间: O(n + w)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-words-formed-by-letters.md
namespace method3 {
class Solution {
public:
    vector<int> letterCnt = vector<int>(26, 0);
    vector<int> wordScores;
    vector<vector<int>> wordFreqs;
    int n;

    int maxScoreWords(vector<string>& words, vector<char>& letters, vector<int>& score) {
        fill(letterCnt.begin(), letterCnt.end(), 0);
        for (char c : letters) {
            letterCnt[c - 'a']++;
        }

        n = words.size();
        wordScores = vector<int>(n, 0);
        wordFreqs = vector<vector<int>>(n, vector<int>(26, 0));

        for (int i = 0; i < n; i++) {
            for (char c : words[i]) {
                int idx = c - 'a';
                wordFreqs[i][idx]++;
                wordScores[i] += score[idx];
            }
        }

        return backtrack(0, words);
    }

private:
    int backtrack(int i, vector<string>& words) {
        if (i == n) {
            return 0;
        }

        int res = backtrack(i + 1, words); // skip
        bool canInclude = true;

        for (int j = 0; j < 26; j++) {
            if (wordFreqs[i][j] > letterCnt[j]) {
                canInclude = false;
                break;
            }
        }

        if (canInclude) {  // include (when possible)
            for (int j = 0; j < 26; j++) {
                letterCnt[j] -= wordFreqs[i][j];
            }
            res = max(res, wordScores[i] + backtrack(i + 1, words));
            for (int j = 0; j < 26; j++) {
                letterCnt[j] += wordFreqs[i][j];
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
