// LeetCode 1152 · 用户网站访问行为分析 / Analyze User Website Visit Pattern · Medium
// 配套笔记  ../LT_1152_数组与哈希_用户网站访问行为分析.md
// 手算样例 2（参数列表 → 参考结果）  [["ua","ua","ua","ub","ub","ub"],[1,2,3,4,5,6],["a","b","a","a","b","c"]] → ["a","b","a"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1042
// https://leetcode.cn/problems/analyze-user-website-visit-pattern/
// 哈希表 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 模式按时间顺序的三元组计，同一用户的相同三元组只贡献一次，再在用户间累加。先按时间排序并按用户收集访问序列，对每人枚举有序三下标得到去重三元组，用计数器统计后按次数降序、字典序升序取第一条。 我们先用哈希表 $d$ 记录每个用户访问的网站，然后遍历 $d$，对于每个用户，我们枚举其访问的所有三元组，统计去重三元组的出现次数，最后遍历所有三元组，返回出现次数最多的、字典序最小的三元组。
// 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 是 username 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
namespace method1 {
class Solution {
public:
    vector<string> mostVisitedPattern(vector<string>& username, vector<int>& timestamp, vector<string>& website) {
        unordered_map<string, vector<pair<int, string>>> d;
        int n = username.size();
        for (int i = 0; i < n; ++i) {
            auto user = username[i];
            int ts = timestamp[i];
            auto site = website[i];
            d[user].emplace_back(ts, site);
        }
        unordered_map<string, int> cnt;
        for (auto& [_, sites] : d) {
            int m = sites.size();
            unordered_set<string> s;
            if (m > 2) {
                // 1. 直接重排 sites 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                sort(sites.begin(), sites.end());
                for (int i = 0; i < m - 2; ++i) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < m - 1; ++j) {
                        for (int k = j + 1; k < m; ++k) {
                            s.insert(sites[i].second + "," + sites[j].second + "," + sites[k].second);
                        }
                    }
                }
            }
            for (auto& t : s) {
                // 3. cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[t]++;
            }
        }
        int mx = 0;
        string t;
        for (auto& [p, v] : cnt) {
            if (mx < v || (mx == v && t > p)) {
                mx = v;
                t = p;
            }
        }
        return split(t, ',');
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
