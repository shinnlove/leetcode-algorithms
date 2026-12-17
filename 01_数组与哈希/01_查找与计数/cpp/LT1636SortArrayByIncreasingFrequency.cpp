// LeetCode 1636 · 按照频率将数组升序排序 / Sort Array by Increasing Frequency · Easy
// 配套笔记  ../LT_1636_数组与哈希_按照频率将数组升序排序.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,2,3]] → [3,1,1,2,2,2]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #735
// https://leetcode.cn/problems/sort-array-by-increasing-frequency/
// 数组或哈希表计数、堆、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组或哈希表计数
// 排序关键字是频次升序、频次相同则数值降序。 $n ≤ 100$，先计数再自定义排序即可。 哈希表（或平移后的数组）得到 $cnt$，排序键取 $(cnt[x], -x)$。 用数组或者哈希表统计 `nums` 中每个数字出现的次数，由于题目中数字的范围是 $[-100, 100]$，我们可以直接创建一个大小为 $201$ 的数组来统计。 然后对 `nums` 按照数字出现次数升序排序，如果出现次数相同，则按照数字降序排序。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
namespace method1 {
class Solution {
public:
    vector<int> frequencySort(vector<int>& nums) {
        vector<int> cnt(201);
        for (int v : nums) {
            // cnt 以 v + 100 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[v + 100];
        }
        sort(nums.begin(), nums.end(), [&](const int a, const int b) {
            if (cnt[a + 100] == cnt[b + 100]) return a > b;
            return cnt[a + 100] < cnt[b + 100];
        });
        return nums;
    }
};
}

// 解法 2 · 堆、哈希计数
// 统计 n 项频数再按频数和数值排序，O(n log n) 时间，辅助 O(n)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
namespace method2 {
struct T {
  int num;
  int freq;
};

class Solution {
 public:
  vector<int> frequencySort(vector<int>& nums) {
    vector<int> ans;
    auto compare = [](const T& a, const T& b) {
      return a.freq == b.freq ? a.num < b.num : a.freq > b.freq;
    };
    priority_queue<T, vector<T>, decltype(compare)> heap(compare);
    unordered_map<int, int> count;

    for (const int num : nums)
      // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[num];

    for (const auto& [num, freq] : count)
      heap.emplace(num, freq);

    while (!heap.empty()) {
      const auto [num, freq] = heap.top();
      heap.pop();
      for (int i = 0; i < freq; ++i)
        ans.push_back(num);
    }

    return ans;
  }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-array-by-increasing-frequency.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<int> frequencySort(vector<int>& nums) {
        unordered_map<int, int> count;
        for (const auto& x : nums) {
            // count 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++count[x];
        }
        sort(begin(nums), end(nums),
             [&count](const auto& a, const auto& b) {
                 return count[a] == count[b] ? a > b : count[a] < count[b];
             });
        return nums;
    }
};
}

using Solution = method1::Solution;
