// LeetCode 3527 · 找到最常见的回答 / Find the Most Common Response · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1942
// https://leetcode.cn/problems/find-the-most-common-response/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 同一天的重复回答只计一次，跨天统计出现次数，再取次数最大且字典序最小者。 对每天先用集合去重，再用哈希表累加；最后一遍扫描比较次数与字典序。总长度线性。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 是所有回答的总长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
namespace method1 {
class Solution {
public:
    string findCommonResponse(vector<vector<string>>& responses) {
        unordered_map<string, int> cnt;
        for (const auto& ws : responses) {
            unordered_set<string> s;
            for (const auto& w : ws) {
                if (s.insert(w).second) {
                    ++cnt[w];
                }
            }
        }
        string ans = responses[0][0];
        for (const auto& e : cnt) {
            const string& w = e.first;
            int v = e.second;
            if (cnt[ans] < v || (cnt[ans] == v && w < ans)) {
                ans = w;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
