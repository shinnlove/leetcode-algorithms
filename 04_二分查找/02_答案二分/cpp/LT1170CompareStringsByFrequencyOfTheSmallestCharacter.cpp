// LeetCode 1170 · 比较字符串最小字母出现频次 / Compare Strings by Frequency of the Smallest Character · Medium
// 配套笔记  ../LT_1170_二分查找_比较字符串最小字母出现频次.md
// 手算样例 1（参数列表 → 参考结果）  [["cbd"],["zaaaz"]] → [1]
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1788
// https://leetcode.cn/problems/compare-strings-by-frequency-of-the-smallest-character/
// 排序 + 二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 每个查询要数 $words$ 中 $f$ 值严格更大的个数。对每个查询扫描全部 $words$ 为 $O(qn)$。先把每个 $f(w)$ 算出并排序，查询时二分第一个大于 $f(q)$ 的位置，右侧长度即为答案。 $f$ 只依赖最小字母的次数，对短串线性可求。
// 时间复杂度 O((n + q)M)，空间复杂度 O(n)。其中 n 和 q 分别是数组 words 和 queries 的长度，而 M 是字符串的最大长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
namespace method1 {
class Solution {
public:
    vector<int> numSmallerByFrequency(vector<string>& queries, vector<string>& words) {
        auto f = [](string s) {
            int cnt[26] = {0};
            for (char c : s) {
                cnt[c - 'a']++;
            }
            for (int x : cnt) {
                if (x) {
                    return x;
                }
            }
            return 0;
        };
        int n = words.size();
        int nums[n];
        for (int i = 0; i < n; i++) {
            nums[i] = f(words[i]);
        }
        // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums, nums + n);
        vector<int> ans;
        for (auto& q : queries) {
            int x = f(q);
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            ans.push_back(n - (upper_bound(nums, nums + n, x) - nums));
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
namespace method2 {
class Solution {
 public:
  vector<int> numSmallerByFrequency(vector<string>& queries,
                                    vector<string>& words) {
    vector<int> ans;
    vector<int> wordsFreq;

    for (const string& word : words)
      wordsFreq.push_back(f(word));
    // 先使 wordsFreq 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(wordsFreq);

    for (const string& query : queries) {
      const int freq = f(query);
      // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
      ans.push_back(wordsFreq.end() - ranges::upper_bound(wordsFreq, freq));
    }

    return ans;
  }

 private:
  int f(const string& word) {
    int count = 0;
    char currentChar = 'z' + 1;

    for (const char c : word)
      if (c < currentChar) {
        currentChar = c;
        count = 1;
      } else if (c == currentChar) {
        ++count;
      }

    return count;
  }
};
}

// 解法 3 · 双重循环
// 第一步，肯定要把每个query和word的f(s)求出来，求每个字符的次数，然后找出最小的字符出现的次数。 第二步，找出words中f(word) > f(query)有多少个时，对于2000*2000的量级，可以暴力两重循环，即对每个query都去遍历一次words的f(word)结果。
// 时间复杂度O(N^2).
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1100-1199/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character%20%E6%AF%94%E8%BE%83%E5%AD%97%E7%AC%A6%E4%B8%B2%E6%9C%80%E5%B0%8F%E5%AD%97%E6%AF%8D%E5%87%BA%E7%8E%B0%E9%A2%91%E6%AC%A1.md
namespace method3 {
class Solution {
public:
    vector<int> numSmallerByFrequency(vector<string>& queries, vector<string>& words) {
        vector<int> qs, ws;
        for (string& q : queries) {
            qs.push_back(getFrequency(q));
        }
        for (string& w : words) {
            ws.push_back(getFrequency(w));
        }
        vector<int> res;
        for (int q : qs) {
            int count = 0;
            for (int w : ws) {
                // 边界自测  令 w 恰好等于 q，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (w > q)
                    count++;
            }
            res.push_back(count);
        }
        return res;
    }
    int getFrequency(string& word) {
        vector<int> counts(26, 0);
        for (char w : word) {
            counts[w - 'a']++;
        }
        for (int i = 0; i < 26; ++i) {
            if (counts[i] != 0)
                return counts[i];
        }
        return 0;
    }
};
}

using Solution = method1::Solution;
