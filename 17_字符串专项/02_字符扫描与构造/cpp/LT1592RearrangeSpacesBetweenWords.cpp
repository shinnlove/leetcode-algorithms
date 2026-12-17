// LeetCode 1592 · 重新排列单词间的空格 / Rearrange Spaces Between Words · Easy
// 配套笔记  ../LT_1592_字符串专项_重新排列单词间的空格.md
// 手算样例 1（参数列表 → 参考结果）  ["  this   is  a sentence "] → "this   is   a   sentence"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1985
// https://leetcode.cn/problems/rearrange-spaces-between-words/
// 字符串模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符串模拟
// 把原串里的空格尽量均分到单词之间，多出的空格放在末尾。单词数与空格数都可由一次扫描得到，无需复杂结构。 统计空格并用 $split$ 取出单词。仅一个单词时全部空格跟在后面；否则 $divmod$ 得到间隔空格与余数，用间隔拼接单词后再追加余数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示字符串 text 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
namespace method1 {
class Solution {
public:
    string reorderSpaces(string text) {
        int spaces = ranges::count(text, ' ');
        auto words = split(text);

        if (words.size() == 1) {
            return words[0] + string(spaces, ' ');
        }

        int cnt = spaces / (words.size() - 1);
        int mod = spaces % (words.size() - 1);

        string result = join(words, string(cnt, ' '));
        result += string(mod, ' ');

        return result;
    }

private:
    vector<string> split(const string& text) {
        vector<string> words;
        istringstream stream(text);
        string word;
        while (stream >> word) {
            words.push_back(word);
        }
        return words;
    }

    string join(const vector<string>& words, const string& separator) {
        ostringstream result;
        for (size_t i = 0; i < words.size(); ++i) {
            result << words[i];
            if (i < words.size() - 1) {
                result << separator;
            }
        }
        return result.str();
    }
};
}

using Solution = method1::Solution;
