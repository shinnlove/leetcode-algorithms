// LeetCode 249 · 移位字符串分组 / Group Shifted Strings · Medium
// 配套笔记  ../LT_0249_数组与哈希_移位字符串分组.md
// 哈希表：同一移位组的字符串，相邻字母差值序列相同。把每个串平移到以 a 开头，即可作为分组键。   哈希表按该规范串归类，最后输出各组。
// 手算样例 2（参数列表 → 参考结果）  [["a"]] → [["a"]]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #739
// https://leetcode.cn/problems/group-shifted-strings/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0249.Group%20Shifted%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 同一移位组的字符串，相邻字母差值序列相同。把每个串平移到以 $a$ 开头，即可作为分组键。 哈希表按该规范串归类，最后输出各组。 我们用一个哈希表 $g$ 来存储每个字符串移位后且首位为 '`a`' 的字符串。即 $g[t]$ 表示所有字符串移位后字符串为 $t$ 的字符串集合。 我们遍历每个字符串，对于每个字符串，我们计算其移位后的字符串 $t$，然后将其加入到 $g[t]$ 中。 最后，我们将 $g$ 中的所有值取出来，即为答案。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0249.Group%20Shifted%20Strings/README.md
namespace method1 {
class Solution {
public:
    vector<vector<string>> groupStrings(vector<string>& strings) {
        unordered_map<string, vector<string>> g;
        for (auto& s : strings) {
            string t;
            int diff = s[0] - 'a';
            for (int i = 0; i < s.size(); ++i) {
                char c = s[i] - diff;
                if (c < 'a') {
                    c += 26;
                }
                t.push_back(c);
            }
            g[t].emplace_back(s);
        }
        vector<vector<string>> ans;
        for (auto& p : g) {
            ans.emplace_back(move(p.second));
        }
        return ans;
    }
};
}

// 解法 2 · Hashing
// Two strings belong to the same shifting sequence if the relative differences between consecutive characters are identical. For example, "abc" and "xyz" both have differences of `+1` between each pair of adjacent letters. By computing these differences for each string and using them as a hash key, we can group all strings that share the same shifting pattern together. The key insight is that we normalize differences using mo…
// 时间: O(N · K) 空间: O(N · K)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/group-shifted-strings.md
namespace method2 {
class Solution {
public:
    string getHash(string &s) {
        string hashKey;
        for (int i = 1; i < s.length(); i++) {
            hashKey += (s[i] - s[i - 1] + 26) % 26 + 'a';
        }

        return hashKey;
    }

    vector<vector<string>> groupStrings(vector<string>& strings) {
        unordered_map<string, vector<string>> mapHashToList;

        // Create a hash_value (hashKey) for each string and append the string
        // to the list of hash values i.e. mapHashToList["cd"] = ["acf", "gil", "xzc"]
        for (string str : strings) {
            string hashKey = getHash(str);
            mapHashToList[hashKey].push_back(str);
        }

        // Iterate over the map, and add the values to groups
        vector<vector<string>> groups;
        for (auto it : mapHashToList) {
            groups.push_back(it.second);
        }

        // Return a list of all of the grouped strings
        return groups;
    }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/group-shifted-strings.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<vector<string>> groupStrings(vector<string>& strings) {
        unordered_map<string, multiset<string>> groups;
        for (const auto& str : strings) {  // Grouping.
            groups[hashStr(str)].insert(str);
        }
        
        vector<vector<string>> result;
        for (const auto& kvp : groups) {
            vector<string> group;
            for (auto& str : kvp.second) {  // Sorted in a group.
                group.emplace_back(move(str));
            }
            result.emplace_back(move(group));
        }
        
        return result;
    }
    
    string hashStr(string str) {
        const char base = str[0];
        for (auto& c : str) {
            c = 'a' + ((c - base) >= 0 ? c - base : c - base + 26);
        }
        return str;
    }
};
}

using Solution = method1::Solution;
