// LeetCode 451 · 根据字符出现频率排序 / Sort Characters By Frequency · Medium
// 配套笔记  ../LT_0451_堆与TopK_根据字符出现频率排序.md
// 输出对象改为完整频率排序字符串。
// 手算样例 1（参数列表 → 参考结果）  ["tree"] → "eert"
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #315
// https://leetcode.cn/problems/sort-characters-by-frequency/
// 哈希表 + 排序、Bucket Sort
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0451.Sort%20Characters%20By%20Frequency/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。 哈希表统计频次，按次数降序排序，再把字符重复 $v$ 次拼接。 排序对象是不同字符而不是整个串，复杂度随字符集而非 $nlog n$ 的全串排序。 我们用哈希表 $cnt$ 统计字符串 $s$ 中每个字符出现的次数，然后将 $cnt$ 中的键值对按照出现次数降序排序，最后按照排序后的顺序拼接字符串即可。
// 时间复杂度 O(n + k log k)，空间复杂度 O(n + k)。其中 n 为字符串 s 的长度，而 k 为不同字符的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0451.Sort%20Characters%20By%20Frequency/README.md
namespace method1 {
class Solution {
public:
    string frequencySort(string s) {
        unordered_map<char, int> cnt;
        for (char& c : s) {
            // cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c];
        }
        vector<char> cs;
        for (auto& [c, _] : cnt) {
            cs.push_back(c);
        }
        sort(cs.begin(), cs.end(), [&](char& a, char& b) {
            return cnt[a] > cnt[b];
        });
        string ans;
        for (char& c : cs) {
            ans += string(cnt[c], c);
        }
        return ans;
    }
};
}

// 解法 2 · Bucket Sort
// Bucket sort avoids comparison-based sorting entirely. Since frequencies range from 1 to n (the string length), we create buckets indexed by frequency. Each bucket holds characters that appear exactly that many times. By iterating from the highest frequency bucket down to the lowest, we naturally process characters in the required order.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md
namespace method2 {
class Solution {
public:
    string frequencySort(string s) {
        unordered_map<char, int> count;
        for (char c : s) {
            // count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[c]++;
        }

        vector<vector<char>> buckets(s.size() + 1);
        for (auto& entry : count) {
            buckets[entry.second].push_back(entry.first);
        }

        string res;
        for (int i = s.size(); i > 0; i--) {
            for (char c : buckets[i]) {
                res += string(i, c);
            }
        }

        return res;
    }
};
}

// 解法 3 · 优先级队列
// C++默认的priority_queue是大顶堆。 C++构造把字符重复多次的新字符串的一个方法是append方法，第一个参数是整形表示重复次数，第二个参数是字符。 C++代码如下：
// n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/451.%20Sort%20Characters%20By%20Frequency%20%E6%A0%B9%E6%8D%AE%E5%AD%97%E7%AC%A6%E5%87%BA%E7%8E%B0%E9%A2%91%E7%8E%87%E6%8E%92%E5%BA%8F.md
namespace method3 {
class Solution {
public:
    string frequencySort(string s) {
        string res;
        unordered_map<char, int> count;
        for (char c : s) count[c]++;
        priority_queue<pair<int, char>> q;
        for (auto a : count) q.push({a.second, a.first});
        while (!q.empty()) {
            auto t = q.top(); q.pop();
            res.append(t.first, t.second);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
