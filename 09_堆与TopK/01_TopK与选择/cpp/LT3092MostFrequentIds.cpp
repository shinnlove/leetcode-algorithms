// LeetCode 3092 · 最高频率的 ID / Most Frequent IDs · Medium
// 配套笔记  ../LT_3092_堆与TopK_最高频率的_ID.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,2,1],[3,2,-3,1]] → [3,3,2,2]
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1631
// https://leetcode.cn/problems/most-frequent-ids/
// 哈希表 + 优先队列（大根堆）、哈希计数、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 优先队列（大根堆）
// 动态维护每个 ID 的次数，每次操作后输出当前最大次数。 $n ≤ 10^5$，不能每次扫描。 次数可增可减，堆无法直接改旧值。把过期次数记入懒删除表，堆顶若已过期则弹出。 哈希表存真实次数，另一表记某次次数被作废的个数；每次把新次数压入大根堆并清理堆顶。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
namespace method1 {
class Solution {
public:
    vector<long long> mostFrequentIDs(vector<int>& nums, vector<int>& freq) {
        unordered_map<int, long long> cnt;
        unordered_map<long long, int> lazy;
        int n = nums.size();
        vector<long long> ans(n);
        // 1. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<long long> pq;

        for (int i = 0; i < n; ++i) {
            int x = nums[i], f = freq[i];
            // 2. lazy 以 cnt[x] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            lazy[cnt[x]]++;
            cnt[x] += f;
            pq.push(cnt[x]);
            while (!pq.empty() && lazy[pq.top()] > 0) {
                // 3. lazy 以 pq.top() 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                lazy[pq.top()]--;
                pq.pop();
            }
            ans[i] = pq.empty() ? 0 : pq.top();
        }

        return ans;
    }
};
}

// 解法 2 · 哈希计数、有序集合
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
namespace method2 {
class Solution {
 public:
  vector<long long> mostFrequentIDs(vector<int>& nums, vector<int>& freq) {
    vector<long long> ans;
    unordered_map<int, long> numCount;  // {num: freq}
    map<long, int> freqCount;           // {num's freq: freq}

    for (int i = 0; i < nums.size(); ++i) {
      const int num = nums[i];
      const int f = freq[i];
      if (const auto it = numCount.find(num); it != numCount.cend()) {
        const int numFreq = it->second;
        if (--freqCount[numFreq] == 0)
          freqCount.erase(numFreq);
      }
      const long newFreq = numCount[num] + f;
      if (newFreq == 0) {
        numCount.erase(num);
      } else {
        numCount[num] = newFreq;
        // freqCount 以 newFreq 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        ++freqCount[newFreq];
      }
      ans.push_back(freqCount.empty() ? 0 : freqCount.rbegin()->first);
    }

    return ans;
  }
};
}

// 解法 3 · 哈希表 + 有序集合
// 做法类似 2671. 频率跟踪器： - 用哈希表 $cnt$ 记录 $x=nums[i]$ 的出现次数 $cnt[x]$（用 $freq$ 更新出现次数）。 - 用有序集合记录 $cnt[x]$ 的出现次数，从而可以 $O(log n)$ 知道最大的 $cnt[x]$ 是多少。
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/c/README.md
namespace method3 {
class Solution {
public:
    vector<long long> mostFrequentIDs(vector<int> &nums, vector<int> &freq) {
        unordered_map<int, long long> cnt;
        multiset<long long> m;
        int n = nums.size();
        vector<long long> ans(n);
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            auto it = m.find(cnt[x]);
            if (it != m.end()) {
                m.erase(it);
            }
            cnt[x] += freq[i];
            m.insert(cnt[x]);
            ans[i] = *m.rbegin();
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
