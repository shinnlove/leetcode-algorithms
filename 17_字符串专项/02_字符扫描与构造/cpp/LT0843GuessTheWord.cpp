// LeetCode 843 · 猜猜这个单词 / Guess the Word · Hard
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #695
// https://leetcode.cn/problems/guess-the-word/
// 逐项迭代
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/843.%20Guess%20the%20Word
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 先向 Master 猜一个候选词。若反馈为 k，则保留与猜测在相同位置恰好匹配 k 个字符的词；反馈为单词长度即可结束。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/843.%20Guess%20the%20Word
namespace method1 {
/**
 * // This is the Master's API interface.
 * // You should not implement it, or speculate about its implementation
 * class Master {
 *  public:
 *   int guess(string word);
 * };
 */
class Solution {
 public:
  void findSecretWord(vector<string>& words, Master& master) {
    srand(time(nullptr));

    for (int i = 0; i < 10; ++i) {
      const string& guessedWord = words[rand() % words.size()];
      const int matches = master.guess(guessedWord);
      if (matches == 6)
        break;
      vector<string> updated;
      for (const string& word : words)
        if (getMatches(guessedWord, word) == matches)
          updated.push_back(word);
      words = std::move(updated);
    }
  }

 private:
  int getMatches(const string& s1, const string& s2) {
    int matches = 0;
    for (int i = 0; i < s1.length(); ++i)
      if (s1[i] == s2[i])
        ++matches;
    return matches;
  }
};
}

using Solution = method1::Solution;
