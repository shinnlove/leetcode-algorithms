// LeetCode 3081 · 替换字符串中的问号使分数最小 / Replace Question Marks in String to Minimize Its Value · Medium
// 09_堆与TopK / 01_TopK与选择 · 全局 #1671
// https://leetcode.cn/problems/replace-question-marks-in-string-to-minimize-its-value/
// 贪心 + 优先队列、贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列
// 把 `?` 换成小写字母，使 $\sum freq(freq-1)/2$ 最小，且结果字典序尽量小。 $n ≤ 10^5$。 该平方和在频次越均衡时越小，因此每次应把一个 `?` 给当前出现次数最少的字母。得到的字母多重集再按字典序填回 `?` 的位置。 小根堆维护 $26$ 个 $(cnt,c)$，弹出写入列表后排序，再按原串顺序替换问号。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
namespace method1 {
class Solution {
public:
    string minimizeStringValue(string s) {
        int cnt[26]{};
        int k = 0;
        for (char& c : s) {
            if (c == '?') {
                ++k;
            } else {
                ++cnt[c - 'a'];
            }
        }
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> pq;
        for (int i = 0; i < 26; ++i) {
            pq.push({cnt[i], i});
        }
        vector<int> t(k);
        for (int i = 0; i < k; ++i) {
            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            auto [v, c] = pq.top();
            pq.pop();
            t[i] = c;
            pq.push({v + 1, c});
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(t.begin(), t.end());
        int j = 0;
        for (char& c : s) {
            if (c == '?') {
                c = t[j++] + 'a';
            }
        }
        return s;
    }
};
}

// 解法 2 · 贪心, 计数排序, 堆
// 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 O(n + n * log(26))，空间 O(26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/replace-question-marks-in-string-to-minimize-its-value.cpp
namespace method2 {
class Solution {
public:
    string minimizeStringValue(string s) {
        const auto& counting_sort = [](const auto& cnt) {
            vector<int> result(accumulate(cbegin(cnt), cend(cnt), 0));
            for (int i = 0, j = 0; i < size(cnt); ++i) {
                for (int _ = 0; _ < cnt[i]; ++_) {
                    result[j++] = i;
                }
            }
            return result;
        };

        vector<int> cnt(26);
        for (const auto& x : s) {
            if (x == '?') {
                continue;
            }
            ++cnt[x - 'a'];
        }
        vector<pair<int, int>> pairs(size(cnt));
        for (int i = 0; i < size(cnt); ++i) {
            pairs[i] = {cnt[i], i};
        }
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap(cbegin(pairs), cend(pairs));
        vector<int> cnt2(26);
        const int total = count(cbegin(s), cend(s), '?');
        for (int _ = 0; _ < total; ++_) {
            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            const auto [c, i] = min_heap.top(); min_heap.pop();
            ++cnt2[i];
            min_heap.emplace(c + 1, i);
        }
        const auto& idxs = counting_sort(cnt2);
        int i = 0;
        for (auto& x : s) {
            if (x != '?') {
                continue;
            }
            x = 'a' + idxs[i++];
        }
        return s;
    }
};
}


using Solution = method1::Solution;
