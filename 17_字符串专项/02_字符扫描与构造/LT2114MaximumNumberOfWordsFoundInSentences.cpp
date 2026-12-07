// LeetCode 2114 · 句子中的最多单词数 / Maximum Number of Words Found in Sentences · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1026
// https://leetcode.cn/problems/maximum-number-of-words-found-in-sentences/
// 空格计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 空格计数
// 一句中的单词由空格分隔，单词数等于空格数加一。句子总长有限，逐句统计空格即可。 无需分词成列表，对每个句子调用计数后取最大值。 答案为 $1+max_s s.count(\text{' '})$。 我们遍历数组 `sentences`，对于每个句子，我们计算其中的空格数，那么单词数就是空格数加 $1$。最后返回最大的单词数即可。
// 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 是数组 sentences 中所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
namespace method1 {
class Solution {
public:
    int mostWordsFound(vector<string>& sentences) {
        int ans = 0;
        for (auto& s : sentences) {
            int cnt = 1 + count(s.begin(), s.end(), ' ');
            ans = max(ans, cnt);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `return max(result, static_cast<int>(count(cbegin(s), cend(s), ' ')))` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-words-found-in-sentences.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int mostWordsFound(vector<string>& sentences) {
        return 1 + accumulate(cbegin(sentences), cend(sentences), 0,
                              [](int result, const auto &s) {
                                  return max(result, static_cast<int>(count(cbegin(s), cend(s), ' ')));
                              });
    }
};
}

using Solution = method1::Solution;
