// 学习笔记：../LT_0692_堆与TopK_前K个高频单词.md
// LeetCode 692 · 前K个高频单词 / Top K Frequent Words · Medium
// 09_堆与TopK / 01_TopK与选择 · 全局 #383
// https://leetcode.cn/problems/top-k-frequent-words/
// 哈希表 + 排序、哈希表 + 小顶堆、频次分桶 + 候选排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 统计次数后，按次数从多到少、同频按单词从小到大排列。
// 平均时间 O(n + U log U)，空间 O(U)，U 为不同词数，忽略词长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
namespace method1 {
class Solution {
public:
    vector<string> topKFrequent(vector<string>& words, int k) {
        // 1. 词是键，次数是值。计数完成后再按频率排序，保证比较过程中优先级不变。
        unordered_map<string, int> cnt;
        for (const auto& w : words) {
            ++cnt[w];
        }
        vector<string> ans;
        for (const auto& [w, _] : cnt) {
            ans.push_back(w);
        }
        // 2. 只对不同的词排序。先比次数，越多越靠前。同频按单词升序。
        ranges::sort(ans, [&](const string& a, const string& b) {
            return cnt[a] > cnt[b] || (cnt[a] == cnt[b] && a < b);
        });
        ans.resize(k);
        return ans;
    }
};
}

// 解法 2 · 哈希表 + 小顶堆
// 堆中保留暂时领先的 k 个不同单词。每轮多放一个，再剔除频率最低、同频时字典序最大的词。
// 平均时间 O(n + U log(k + 1))，空间 O(U + k)，U 为不同词数，忽略词长。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
namespace method2 {
struct T {
  string word;
  int freq;
};

class Solution {
 public:
  vector<string> topKFrequent(vector<string>& words, int k) {
    vector<string> ans;
    unordered_map<string, int> count;

    // 1. 先定义淘汰顺序。paris 与 shanghai 同频时，堆顶应当先取出 shanghai。
    auto compare = [](const T& a, const T& b) {
      return a.freq == b.freq ? a.word < b.word : a.freq > b.freq;
    };
    priority_queue<T, vector<T>, decltype(compare)> heap(compare);

    for (const string& word : words)
      ++count[word];

    // 2. 每个不同单词只入堆一次。超过 k 个就移除最弱的一项，入选者始终不超过 k 个。
    for (const auto& [word, freq] : count) {
      heap.emplace(word, freq);
      if (heap.size() > k)
        heap.pop();
    }

    // 3. 每次取出的都是剩余候选中排名最低的单词，直接遍历堆不能得到相同顺序。
    while (!heap.empty())
      ans.push_back(heap.top().word), heap.pop();

    // 4. 原地翻转候选，从冠军开始返回。
    ranges::reverse(ans);
    return ans;
  }
};
}

// 解法 3 · 频次分桶 + 候选排序
// 按频率分组，降序取整桶。凑够 k 个后排序候选，再从其中取前 k 名。
// 平均时间 O(n + B log B)，空间 O(n)，B 为含边界同频词的候选数，忽略词长。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/top-k-frequent-words.cpp
namespace method3 {
class Solution {
public:
    vector<string> topKFrequent(vector<string>& words, int k) {
        unordered_map<string, int> counts;
        for (const auto& word : words) {
            ++counts[word];
        }
        // 1. 词频取值为 1 到 n，分配 n+1 个桶，让下标等于词频。
        vector<vector<string>> buckets(words.size() + 1);
        for (const auto& kvp : counts) {
            buckets[kvp.second].emplace_back(kvp.first);
        }

        vector<pair<int, string>> p;
        // 2. 从频率 n 开始，否则所有词相同时会跳过唯一的非空桶。跨过 k 的最后一桶要完整保留。
        for (int i = buckets.size() - 1; i >= 0; --i) {
            for (const auto& word : buckets[i]) {
                p.emplace_back(-i, word);
            }
            if (p.size() >= k) {
                break;
            }
        }
        // 3. 同频的边界可能落在桶内。以负频率和单词为排序键，再截取前 k 个。
        sort(p.begin(), p.end());
        vector<string> result;
        for (int i = 0; i < k; ++i) {
            result.emplace_back(p[i].second);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
