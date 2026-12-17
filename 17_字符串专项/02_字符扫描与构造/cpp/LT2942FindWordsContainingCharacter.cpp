// LeetCode 2942 · 查找包含给定字符的单词 / Find Words Containing Character · Easy
// 配套笔记  ../LT_2942_字符串专项_查找包含给定字符的单词.md
// 手算样例 1（参数列表 → 参考结果）  [["leet","code"],"e"] → [0,1]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #888
// https://leetcode.cn/problems/find-words-containing-character/
// 遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历
// 返回含字符 $x$ 的单词下标。 $words$ 长度与串长均 $≤ 50$，对每个单词做一次成员判断即可。 列表推导按枚举顺序收集下标，无需额外索引结构。
// 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为字符串数组 words 中所有字符串的长度和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
namespace method1 {
class Solution {
public:
    vector<int> findWordsContaining(vector<string>& words, char x) {
        vector<int> ans;
        for (int i = 0; i < words.size(); ++i) {
            if (words[i].find(x) != string::npos) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
