// LeetCode 3347 · 执行操作后元素的最高频率 II / Maximum Frequency of an Element After Performing Operations II · Hard
// 03_滑动窗口 / 01_变长窗口 · 全局 #1374
// https://leetcode.cn/problems/maximum-frequency-of-an-element-after-performing-operations-ii/
// 差分、排序、哈希计数、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3347.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3347.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分
// 题意与 I 相同，但 $x$ 与 $k$ 可至 $10^9$，不能开真实数组，只能用有序映射做离散差分。 覆盖关系不变：仍在 $x-k$、 $x+k+1$ 与 $x$ 三处打点，排序后扫前缀和。 频率公式同为 $min(s,cnt[x]+numOperations)$，实现与 I 共用。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3347.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II/README.md
namespace method1 {
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k, int numOperations) {
        unordered_map<int, int> cnt;
        map<int, int> d;

        for (int x : nums) {
            cnt[x]++;
            d[x];
            d[x - k]++;
            d[x + k + 1]--;
        }

        int ans = 0, s = 0;
        for (const auto& [x, t] : d) {
            s += t;
            ans = max(ans, min(s, cnt[x] + numOperations));
        }

        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数、哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3347.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II
namespace method2 {
class Solution {
 public:
  // Same as 3346. Maximum Frequency of an Element After Performing Operations I
  int maxFrequency(vector<int>& nums, int k, int numOperations) {
    int ans = 1;
    int adjustable = 0;
    unordered_map<int, int> count;
    map<int, int> line;
    set<int> candidates;

    for (const int num : nums) {
      ++count[num];
      ++line[num - k];
      --line[num + k + 1];
      candidates.insert(num);
      candidates.insert(num - k);
      candidates.insert(num + k + 1);
    }

    for (const int num : candidates) {
      adjustable += line.contains(num) ? line[num] : 0;
      const int countNum = count.contains(num) ? count[num] : 0;
      const int adjusted = adjustable - countNum;
      ans = max(ans, countNum + min(numOperations, adjusted));
    }

    return ans;
  }
};
}

// 解法 3 · 排序, 频数表, 双指针, 滑动窗口
// 代码使用排序。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-frequency-of-an-element-after-performing-operations-ii.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// sort, freq table, two pointers, sliding window
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k, int numOperations) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(nums), end(nums));
        int result = 0;
        unordered_map<int, int> cnt;
        for (int i = 0, left = 0, right = -1; i < size(nums); ++i) {
            while (right + 1 < size(nums) && nums[right + 1] - nums[i] <= k) {
                ++cnt[nums[++right]];
            }
            while (nums[i] - nums[left] > k) {
                --cnt[nums[left++]];
            }
            result = max(result, cnt[nums[i]] + min((right - left + 1) - cnt[nums[i]], numOperations));
        }
        for (int right = 0, left = 0; right < size(nums); ++right) {
            while (nums[left] + k < nums[right] - k) {
                ++left;
            }
            result = max(result, min(right - left + 1, numOperations));
        }
        return result;
    }
};
}

using Solution = method1::Solution;
