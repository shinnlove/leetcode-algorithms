// LeetCode 3347 · 执行操作后元素的最高频率 II / Maximum Frequency of an Element After Performing Operations II · Hard
// 配套笔记  ../LT_3347_滑动窗口_执行操作后元素的最高频率_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,5],1,2] → 2
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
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
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x]++;
            d[x];
            // 2. d 以 x - k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[x - k]++;
            d[x + k + 1]--;
        }

        int ans = 0, s = 0;
        for (const auto& [x, t] : d) {
            // 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t;
            ans = max(ans, min(s, cnt[x] + numOperations));
        }

        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数、哈希集合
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
      // 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[num];
      ++line[num - k];
      // 2. line 以 num + k + 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
      --line[num + k + 1];
      candidates.insert(num);
      candidates.insert(num - k);
      candidates.insert(num + k + 1);
    }

    for (const int num : candidates) {
      adjustable += line.contains(num) ? line[num] : 0;
      const int countNum = count.contains(num) ? count[num] : 0;
      const int adjusted = adjustable - countNum;
      // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, countNum + min(numOperations, adjusted));
    }

    return ans;
  }
};
}

// 解法 3 · 排序, 频数表, 双指针, 滑动窗口
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-frequency-of-an-element-after-performing-operations-ii.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// sort, freq table, two pointers, sliding window
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k, int numOperations) {
        sort(begin(nums), end(nums));
        int result = 0;
        unordered_map<int, int> cnt;
        for (int i = 0, left = 0, right = -1; i < size(nums); ++i) {
            // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while (right + 1 < size(nums) && nums[right + 1] - nums[i] <= k) {
                ++cnt[nums[++right]];
            }
            while (nums[i] - nums[left] > k) {
                // 2. cnt 以 nums[left++] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --cnt[nums[left++]];
            }
            // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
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
