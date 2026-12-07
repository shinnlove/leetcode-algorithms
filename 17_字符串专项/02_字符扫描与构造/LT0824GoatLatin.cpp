// LeetCode 824 · 山羊拉丁文 / Goat Latin · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1619
// https://leetcode.cn/problems/goat-latin/
// 逐项迭代、哈希集合
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/goat-latin.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return kVowels.find(c) != string_view::npos` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
namespace method1 {
class Solution {
 public:
  string toGoatLatin(string sentence) {
    string ans;
    istringstream iss(sentence);

    int i = 1;
    for (string word; iss >> word;) {
      if (i > 1)
        ans += ' ';
      if (isVowel(word[0]))
        ans += word;
      else
        ans += word.substr(1) + word[0];
      ans += "ma" + string(i++, 'a');
    }

    return ans;
  }

 private:
  bool isVowel(char c) {
    static constexpr string_view kVowels = "aeiouAEIOU";
    return kVowels.find(c) != string_view::npos;
  }
};
}

// 解法 2 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + w^2), n = w * l,，空间 O(l)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/goat-latin.cpp
namespace method2 {
// Time:  O(n + w^2), n = w * l,
//                    n is the length of S,
//                    w is the number of words,
//                    l is the average of word lengths
// Space: O(l)

class Solution {
public:
    string toGoatLatin(string S) {
        unordered_set<char> vowel{'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        string result, word;
        int count = 0;
        for (int i = 0; i < S.length(); ++i) {
            if (S[i] != ' ') {
                word.push_back(S[i]);
                if (i != S.length() - 1) {
                    continue;
                }
            }
            if (!vowel.count(word.front())) {
                word.push_back(word.front());
                word = word.substr(1);
            }
            word += "ma";
            word += string(++count, 'a');
            result += word;
            result += " ";
            word.clear();
        }
        result.pop_back();
        return result;
    }
};
}

using Solution = method1::Solution;
