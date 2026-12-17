// LeetCode 609 · 在系统中查找重复文件 / Find Duplicate File in System · Medium
// 配套笔记  ../LT_0609_数组与哈希_在系统中查找重复文件.md
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #966
// https://leetcode.cn/problems/find-duplicate-file-in-system/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0609.Find%20Duplicate%20File%20in%20System/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 重复由文件内容相等定义，路径格式把目录和「文件名(内容)」挤在同一字符串里。两两比较内容在路径数较大时代价过高。 按空格拆目录与文件，再按括号切开文件名与内容，以内容为键收集路径。长度大于 $1$ 的桶即重复组。 我们创建一个哈希表 $d$，其中键是文件内容，值是具有相同内容的文件路径列表。 接下来，我们遍历 $paths$，对于每个路径，我们将其分割成目录路径和文件信息。对于每个文件信息，我们提取出文件名和文件内容，并将文件路径添加到哈希表 $d$ 中对应文件内容的列表中。 最后，我们返回哈希表 $d$ 中所有具有多个文件路径的值。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 paths 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0609.Find%20Duplicate%20File%20in%20System/README.md
namespace method1 {
class Solution {
public:
    vector<vector<string>> findDuplicate(vector<string>& paths) {
        unordered_map<string, vector<string>> d;
        for (auto& p : paths) {
            auto ps = split(p, ' ');
            for (int i = 1; i < ps.size(); ++i) {
                int j = ps[i].find('(');
                auto content = ps[i].substr(j + 1, ps[i].size() - j - 2);
                auto name = ps[0] + '/' + ps[i].substr(0, j);
                d[content].push_back(name);
            }
        }
        vector<vector<string>> ans;
        for (auto& [_, e] : d) {
            if (e.size() > 1) {
                ans.push_back(e);
            }
        }
        return ans;
    }

    vector<string> split(string& s, char c) {
        vector<string> res;
        stringstream ss(s);
        string t;
        while (getline(ss, t, c)) {
            res.push_back(t);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
