// LeetCode 1366 · 通过投票对团队排名 / Rank Teams by Votes · Medium
// 配套笔记  ../LT_1366_字符串专项_通过投票对团队排名.md
// 手算样例 1（参数列表 → 参考结果）  [["ABC","ACB","ABC","ACB","ACB"]] → "ACB"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1385
// https://leetcode.cn/problems/rank-teams-by-votes/
// 计数 + 自定义排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 自定义排序
// 多名候选人按各排名上的得票依次比较，并列再按字母。直接对每对候选人扫全部选票是 $O(m^2 n)$。先按人统计每个名次的票数向量，再对该向量与字母的相反序做一次排序，向量较大者靠前。
// 时间复杂度 O(nm + m^2 log m)，空间复杂度 O(m^2)。其中 n 是 votes 的长度，而 m 是候选人的数量，即 votes[0] 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
namespace method1 {
class Solution {
public:
    string rankTeams(vector<string>& votes) {
        int m = votes[0].size();
        array<array<int, 27>, 26> cnt{};

        for (const auto& vote : votes) {
            for (int i = 0; i < m; ++i) {
                // 1. cnt 以 vote[i] - 'A'][i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[vote[i] - 'A'][i];
            }
        }
        string s = votes[0];
        // 2. 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(s, [&](char a, char b) {
            int i = a - 'A', j = b - 'A';
            for (int k = 0; k < m; ++k) {
                if (cnt[i][k] != cnt[j][k]) {
                    return cnt[i][k] > cnt[j][k];
                }
            }
            return a < b;
        });
        return string(s.begin(), s.end());
    }
};
}

// 解法 2 · 排序
// 时间 O(m * (n + mlogm)), n is the number of votes，空间 O(m^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rank-teams-by-votes.cpp
namespace method2 {
// Time:  O(m * (n + mlogm)), n is the number of votes
//                          , m is the length of vote
// Space: O(m^2)

class Solution {
public:
    string rankTeams(vector<string>& votes) {
        unordered_map<char, vector<int>> count;
        for (const auto& v : votes[0]) {
            count[v] = vector<int>(votes[0].size());
            count[v].emplace_back(static_cast<int>(v));
        }
        for (const auto& vote : votes) {
            for (int i = 0; i < vote.length(); ++i) {
                // count 以 vote[i]][i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --count[vote[i]][i];
            }
        }
        sort(begin(votes[0]), end(votes[0]),
             [&count](const auto& a, const auto& b) {
                 return count[a] < count[b];
             });
        return votes[0];
    }
};
}

using Solution = method1::Solution;
