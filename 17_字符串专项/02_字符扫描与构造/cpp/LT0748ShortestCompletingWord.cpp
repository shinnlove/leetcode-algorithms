// LeetCode 748 · 最短补全词 / Shortest Completing Word · Easy
// 配套笔记  ../LT_0748_字符串专项_最短补全词.md
// 手算样例 1（参数列表 → 参考结果）  ["1s3 PSt",["step","steps","stripe","stepple"]] → "steps"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1976
// https://leetcode.cn/problems/shortest-completing-word/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 单词需覆盖车牌中的字母（忽略大小写与非字母），并在满足条件者中取最短、先出现的。词数 $1000$、词长短，计数比较即可。 先统计车牌字母频次，再扫单词：更长或同样长的跳过（以保留更早的最短词），再用计数判断是否覆盖。 字母表大小为 $26$，单次判断线性于词长。
// 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是数组 words 的长度，而 \Sigma 是字符集，这里字符集为所有小写字母，因此 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
namespace method1 {
class Solution {
public:
    string shortestCompletingWord(string licensePlate, vector<string>& words) {
        int cnt[26]{};
        for (char& c : licensePlate) {
            if (isalpha(c)) {
                // 1. cnt 以 tolower(c) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[tolower(c) - 'a'];
            }
        }
        string ans;
        for (auto& w : words) {
            if (ans.size() && ans.size() <= w.size()) {
                continue;
            }
            int t[26]{};
            for (char& c : w) {
                // 2. t 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++t[c - 'a'];
            }
            bool ok = true;
            for (int i = 0; i < 26; ++i) {
                if (cnt[i] > t[i]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                ans = w;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-completing-word.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    string shortestCompletingWord(string licensePlate, vector<string>& words) {
        string result;
        const auto& counter = counts(licensePlate);
        for (const auto& word : words) {
            if ((result.empty() || word.length() < result.length()) &&
               contains(counter, word)) {
                result = word;
            }
        }
        return result;
    }
    
private:
    bool contains(const vector<int>& counter1, const string& w2) const {
        const auto& counter2 = counts(w2);
        for (int i = 0; i < counter2.size(); ++i) {
            if (counter1[i] > counter2[i]) {
                return false;
            }
        }
        return true;
    }
    
    vector<int> counts(const string& s) const {
        vector<int> count(26);
        for (const auto& c : s) {
            if (isalpha(c)) {
                // count 以 tolower(c) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[tolower(c) - 'a'];
            }
        }
        return count;
    }
};
}

using Solution = method1::Solution;
