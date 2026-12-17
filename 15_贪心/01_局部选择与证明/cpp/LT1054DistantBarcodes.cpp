// LeetCode 1054 · 距离相等的条形码 / Distant Barcodes · Medium
// 配套笔记  ../LT_1054_贪心_距离相等的条形码.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,2]] → [2,1,2,1,2,1]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1146
// https://leetcode.cn/problems/distant-barcodes/
// 计数 + 排序、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 排序
// 相邻不能相同，出现次数最多的值不超过 $⌈ n/2⌉$ 时一定有解。把高频值尽量隔开放，先铺偶数下标再铺奇数下标即可错开。 按频次降序、值升序排列，使相同数相邻且高频在前，再把前一半写入偶数位、后一半写入奇数位。 这样最频繁的值优先占据相隔的偶数槽，不会与自己相邻。
// 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 和 M 分别是数组 barcodes 的长度以及数组 barcodes 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
namespace method1 {
class Solution {
public:
    vector<int> rearrangeBarcodes(vector<int>& barcodes) {
        int mx = *max_element(barcodes.begin(), barcodes.end());
        int cnt[mx + 1];
        memset(cnt, 0, sizeof(cnt));
        for (int x : barcodes) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        sort(barcodes.begin(), barcodes.end(), [&](int a, int b) {
            return cnt[a] > cnt[b] || (cnt[a] == cnt[b] && a < b);
        });
        int n = barcodes.size();
        vector<int> ans(n);
        for (int k = 0, j = 0; k < 2; ++k) {
            for (int i = k; i < n; i += 2) {
                ans[i] = barcodes[j++];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
namespace method2 {
class Solution {
 public:
  vector<int> rearrangeBarcodes(vector<int>& barcodes) {
    vector<int> ans(barcodes.size());
    vector<int> count(10001);
    int i = 0;  // ans' index

    for (const int b : barcodes)
      // count 以 b 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[b];

    const auto maxIt = ranges::max_element(count);
    const int maxNum = maxIt - count.begin();

    auto fillAns = [&](int num) {
      while (count[num]-- > 0) {
        ans[i] = num;
        i = i + 2 < barcodes.size() ? i + 2 : 1;
      }
    };

    fillAns(maxNum);
    for (int num = 1; num < 10001; ++num)
      fillAns(num);

    return ans;
  }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(n + klogk), k is the number of distinct barcode，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/distant-barcodes.cpp
namespace method3 {
class Solution {
public:
    vector<int> rearrangeBarcodes(vector<int>& barcodes) {
        unordered_map<int, int> cnts;
        for (const auto& barcode : barcodes) {
            // cnts 以 barcode 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnts[barcode];
        }
        vector<pair<int, int>> sorted_cnts;
        for (const auto& kvp : cnts) {
            sorted_cnts.emplace_back(kvp.second, kvp.first);
        }
        sort(sorted_cnts.begin(), sorted_cnts.end(),
             greater<pair<int, int>>());
        
        int i = 0;
        for (const auto& kvp : sorted_cnts) {
            for (int j = 0; j < kvp.first; ++j) {
                barcodes[i] = kvp.second;
                i += 2;
                if (i >= barcodes.size()) {
                    i = 1;
                }
            }
        }
        return barcodes;
    }
};
}

using Solution = method1::Solution;
