// LeetCode 1859 · 将句子排序 / Sorting the Sentence · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1486
// https://leetcode.cn/problems/sorting-the-sentence/
// 字符串分割、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符串分割
// 打乱后的单词末尾带有原位置编号，需要还原句子。编号范围与单词数一致，一次放置即可。 按空格切开后，用末位数字减一作为下标写入数组，去掉数字再按序拼接。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
namespace method1 {
class Solution {
public:
    string sortSentence(string s) {
        istringstream iss(s);
        string w;
        vector<string> ws;
        while (iss >> w) {
            ws.push_back(w);
        }
        vector<string> ss(ws.size());
        for (auto& w : ws) {
            ss[w.back() - '1'] = w.substr(0, w.size() - 1);
        }
        string ans;
        for (auto& w : ss) {
            ans += w + " ";
        }
        ans.pop_back();
        return ans;
    }
};
}

// 解法 2 · 排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
namespace method2 {
class Solution {
 public:
  string sortSentence(string s) {
    vector<string> words;
    istringstream iss(s);
    string word;

    while (iss >> word)
      words.push_back(word);

    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(words, ranges::less(),
                 [](const string& word) { return word.back(); });

    string ans = trim(words[0]);

    for (int i = 1; i < words.size(); ++i)
      ans += " " + trim(words[i]);

    return ans;
  }

 private:
  string trim(const string& s) {
    return s.substr(0, s.length() - 1);
  }
};
}

using Solution = method1::Solution;
