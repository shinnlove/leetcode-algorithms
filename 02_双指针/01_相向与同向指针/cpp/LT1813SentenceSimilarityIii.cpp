// LeetCode 1813 · 句子相似性 III / Sentence Similarity III · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #1379
// https://leetcode.cn/problems/sentence-similarity-iii/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1813.Sentence%20Similarity%20III/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1813.%20Sentence%20Similarity%20III
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 较短句须能通过在某一处插入一段连续单词变成较长句，即较短句是较长句的一个「前缀加后缀」拼接。若枚举插入位置并逐词比较，单词数虽不大，但逻辑易与「可在多处插入」混淆。 将两句按空格拆成词数组并保证第一句不短于第二句。从左对齐统计公共前缀，从右对齐统计公共后缀；若二者长度之和覆盖较短句的全部单词，则中间缺口至多一段，恰为一次插入。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为两个句子的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1813.Sentence%20Similarity%20III/README.md
namespace method1 {
class Solution {
public:
    bool areSentencesSimilar(string sentence1, string sentence2) {
        auto words1 = split(sentence1, ' ');
        auto words2 = split(sentence2, ' ');
        if (words1.size() < words2.size()) {
            swap(words1, words2);
        }
        int m = words1.size(), n = words2.size();
        int i = 0, j = 0;
        while (i < n && words1[i] == words2[i]) {
            ++i;
        }
        while (j < n && words1[m - 1 - j] == words2[n - 1 - j]) {
            ++j;
        }
        return i + j >= n;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};
}

// 解法 2 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return words` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1813.%20Sentence%20Similarity%20III
namespace method2 {
class Solution {
 public:
  bool areSentencesSimilar(string sentence1, string sentence2) {
    if (sentence1.length() == sentence2.length())
      return sentence1 == sentence2;

    vector<string> words1 = split(sentence1);
    vector<string> words2 = split(sentence2);
    const int m = words1.size();
    const int n = words2.size();
    if (m > n)
      return areSentencesSimilar(sentence2, sentence1);

    int i = 0;  // words1's index
    while (i < m && words1[i] == words2[i])
      ++i;
    while (i < m && words1[i] == words2[i + n - m])
      ++i;

    return i == m;
  }

 private:
  vector<string> split(const string& sentence) {
    vector<string> words;
    istringstream iss(sentence);

    for (string s; iss >> s;)
      words.push_back(s);

    return words;
  }
};
}

using Solution = method1::Solution;
