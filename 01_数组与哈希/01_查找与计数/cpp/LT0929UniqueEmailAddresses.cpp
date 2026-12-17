// LeetCode 929 · 独特的电子邮件地址 / Unique Email Addresses · Easy
// 配套笔记  ../LT_0929_数组与哈希_独特的电子邮件地址.md
// 手算样例 2（参数列表 → 参考结果）  [["a@leetcode.com","b@leetcode.com","c@leetcode.com"]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1244
// https://leetcode.cn/problems/unique-email-addresses/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 规则只作用于 `@` 左侧：忽略 `.`，并丢掉第一个 `+` 及其后内容。规范化后相同的地址应只计一次。对每个邮箱按规则改写本地名，再与域名拼回，放入集合，集合大小即为答案。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有电子邮件地址的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
namespace method1 {
class Solution {
public:
    int numUniqueEmails(vector<string>& emails) {
        unordered_set<string> s;
        for (const string& email : emails) {
            // 在 email 中查找 '@'。用 find 查询可以避免下标访问在缺失时插入新键。
            size_t atPos = email.find('@');
            string local = email.substr(0, atPos);
            string domain = email.substr(atPos + 1);
            string t;
            for (char c : local) {
                if (c == '.') {
                    continue;
                }
                if (c == '+') {
                    break;
                }
                t.push_back(c);
            }
            s.insert(t + "@" + domain);
        }
        return s.size();
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n * l)，空间 O(n * l)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/unique-email-addresses.cpp
namespace method2 {
// Time:  O(n * l)
// Space: O(n * l)

class Solution {
public:
    int numUniqueEmails(vector<string>& emails) {
        unordered_set<string> result;
        for (const auto& email : emails) {
            result.emplace(convert(email));
        }   
        return result.size();
    }

private:
    string convert(const string& email) {
        // 1. 在 email 中查找 '@'。用 find 查询可以避免下标访问在缺失时插入新键。
        const auto& at_it = email.find('@');
        const auto& domain = email.substr(at_it);
        auto name = email.substr(0, at_it);
        // 2. 在 name 中查找 '+'。用 find 查询可以避免下标访问在缺失时插入新键。
        name = name.substr(0, name.find('+'));
        name.erase(remove(name.begin(), name.end(), '.'), name.end());
        auto new_email = move(name);
        new_email += domain;
        return new_email;
    }
};
}

using Solution = method1::Solution;
