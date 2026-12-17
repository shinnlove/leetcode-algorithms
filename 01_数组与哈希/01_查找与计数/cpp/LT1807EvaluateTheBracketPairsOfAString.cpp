// LeetCode 1807 · 替换字符串中的括号内容 / Evaluate the Bracket Pairs of a String · Medium
// 配套笔记  ../LT_1807_数组与哈希_替换字符串中的括号内容.md
// 手算样例 1（参数列表 → 参考结果）  ["(name)is(age)yearsold",[["name","bob"],["age","two"]]] → "bobistwoyearsold"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1939
// https://leetcode.cn/problems/evaluate-the-bracket-pairs-of-a-string/
// 哈希表 + 模拟、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1807.Evaluate%20the%20Bracket%20Pairs%20of%20a%20String/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/234/c/1807.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 模拟
// 括号对中的键需要替换为知识库中的值，缺失则改为 `'?'`。若对每个括号都线性扫描 $knowledge$，在串长与词条数均达 $10^5$ 时会超时。 先把 $knowledge$ 建成哈希表，再从左到右扫描 $s$：遇 `'('` 找到匹配的 `')'`，用键查询表并写入答案；其余字符原样追加。每个字符访问常数次，替换在期望 $O(1)$ 内完成。
// 时间复杂度 O(n + m)，空间复杂度 O(L)。其中 n 和 m 分别为字符串 s 和列表 knowledge 的长度，而 L 为 knowledge 中所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1807.Evaluate%20the%20Bracket%20Pairs%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string evaluate(string s, vector<vector<string>>& knowledge) {
        unordered_map<string, string> d;
        for (auto& e : knowledge) {
            d[e[0]] = e[1];
        }
        string ans;
        for (int i = 0; i < s.size(); ++i) {
            if (s[i] == '(') {
                // 1. 在 s 中查找 "。用 find 查询可以避免下标访问在缺失时插入新键。
                int j = s.find(")", i + 1);
                auto t = s.substr(i + 1, j - i - 1);
                ans += d.count(t) ? d[t] : "?";
                i = j;
            } else {
                // 2. 本轮对 ans 的贡献是 s[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += s[i];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 由于题目保证 $s$ 没有嵌套括号对，所以只需找到每对匹配的左右括号，把括号内的子串替换成 $knowledge$ 中的对应 $value$。 为了快速找到子串在 $knowledge$ 中的对应 $value$，我们可以先把 $knowledge$ 转化成一个哈希表。 为了找到每对匹配的左右括号，我们可以： - 遇到左括号时，用一个变量 $left$ 记录该左括号的下标。 - 遇到右括号 $s[i]$ 时，子串 $[left+1,i-1]$ 即为要替换的子串。替换后，把 $left$ 置为 $-1$，这样我们可以判断一个字母是否在括号中。 - 如果不是左右括号且 $left < 0$，那么当前字母不在括号中，直接添加到答案末尾。
// 扫描字符串并用键表替换括号内容。期望时间 O(输入与输出的总字符数)，字典和结果缓冲线性空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/234/c/1807.md
namespace method2 {
class Solution {
public:
    string evaluate(string s, vector<vector<string>>& knowledge) {
        unordered_map<string, string> mp;
        for (auto& kv : knowledge) {
            mp[move(kv[0])] = move(kv[1]);
        }

        string ans;
        int left = -1;
        for (int i = 0; i < s.size(); i++) {
            if (s[i] == '(') {
                left = i; // 记录左括号的位置
            } else if (s[i] == ')') {
                // 替换左右括号之间的子串
                auto it = mp.find(s.substr(left + 1, i - left - 1));
                ans += it != mp.end() ? it->second : "?";
                left = -1;
            } else if (left < 0) { // ch 不在左右括号之间
                // 本轮对 ans 的贡献是 s[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += s[i];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
