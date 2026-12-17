// LeetCode 2456 · 最流行的视频创作者 / Most Popular Video Creator · Medium
// 配套笔记  ../LT_2456_数组与哈希_最流行的视频创作者.md
// 手算样例 2（参数列表 → 参考结果）  [["alice","alice","alice"],["a","b","c"],[1,2,2]] → [["alice","b"]]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1770
// https://leetcode.cn/problems/most-popular-video-creator/
// 哈希表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 先从 d[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// $n ≤ 10^5$，按创作者聚合总播放量，并记录其播放最高、字典序最小的视频。哈希表 $cnt$ 累加播放， $d$ 保存当前最优视频下标；再取总播放的最大值，筛出并列的创作者。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为视频数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
namespace method1 {
class Solution {
public:
    vector<vector<string>> mostPopularCreator(vector<string>& creators, vector<string>& ids, vector<int>& views) {
        unordered_map<string, long long> cnt;
        unordered_map<string, int> d;
        int n = ids.size();
        for (int k = 0; k < n; ++k) {
            auto c = creators[k], id = ids[k];
            int v = views[k];
            cnt[c] += v;
            if (!d.count(c) || views[d[c]] < v || (views[d[c]] == v && ids[d[c]] > id)) {
                d[c] = k;
            }
        }
        long long mx = 0;
        for (auto& [_, x] : cnt) {
            // mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x);
        }
        vector<vector<string>> ans;
        for (auto& [c, x] : cnt) {
            if (x == mx) {
                ans.push_back({c, ids[d[c]]});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数与位运算
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
namespace method2 {
struct Creator {
  long popularity;  // the popularity sum
  string videoId;   // the video id that has the maximum view
  int maxView;      // the maximum view of the creator
};

class Solution {
 public:
  vector<vector<string>> mostPopularCreator(vector<string>& creators,
                                            vector<string>& ids,
                                            vector<int>& views) {
    vector<vector<string>> ans;
    unordered_map<string, Creator> nameToCreator;
    long maxPopularity = 0;

    for (int i = 0; i < creators.size(); ++i) {
      if (!nameToCreator.contains(creators[i])) {
        nameToCreator[creators[i]] = Creator{
            .popularity = views[i],
            .videoId = ids[i],
            .maxView = views[i],
        };
        // maxPopularity 是滚动维护的历史最大值。新候选 static_cast<long>(views[i]) 不能改进时保留原值。
        maxPopularity = max(maxPopularity, static_cast<long>(views[i]));
        continue;
      }
      Creator& creator = nameToCreator[creators[i]];
      creator.popularity += views[i];
      maxPopularity = max(maxPopularity, static_cast<long>(creator.popularity));
      if (creator.maxView < views[i] ||
          creator.maxView == views[i] && creator.videoId > ids[i]) {
        creator.videoId = ids[i];
        creator.maxView = views[i];
      }
    }

    for (const auto& [name, creator] : nameToCreator)
      if (creator.popularity == maxPopularity)
        ans.push_back({name, creator.videoId});

    return ans;
  }
};
}

using Solution = method1::Solution;
