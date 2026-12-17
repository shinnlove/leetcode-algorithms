// LeetCode 1773 · 统计匹配检索规则的物品数量 / Count Items Matching a Rule · Easy
// 配套笔记  ../LT_1773_字符串专项_统计匹配检索规则的物品数量.md
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1317
// https://leetcode.cn/problems/count-items-matching-a-rule/
// 计数模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数模拟
// 规则键只有 $type/color/name$ 三种，对应物品三元组的三个下标。扫一遍计数匹配即可。 用键的首字母映射到 $0/1/2$，统计 $v[i]=ruleValue$ 的个数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 items 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
namespace method1 {
class Solution {
public:
    int countMatches(vector<vector<string>>& items, string ruleKey, string ruleValue) {
        int i = ruleKey[0] == 't' ? 0 : (ruleKey[0] == 'c' ? 1 : 2);
        return count_if(items.begin(), items.end(), [&](auto& v) { return v[i] == ruleValue; });
    }
};
}

// 解法 2 · 散列表实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-items-matching-a-rule.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int countMatches(vector<vector<string>>& items, string ruleKey, string ruleValue) {
        static const unordered_map<string, int> rule = {{"type", 0}, {"color", 1}, {"name", 2}};
        int result = 0;
        for (const auto& item : items) {
            if (item[rule.at(ruleKey)] == ruleValue) {
                ++result;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
