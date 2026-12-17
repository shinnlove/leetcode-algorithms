// LeetCode 220 · 存在重复元素 III / Contains Duplicate III · Hard
// 配套笔记  ../LT_0220_滑动窗口_存在重复元素_III.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1],3,0] → true
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1022
// https://leetcode.cn/problems/contains-duplicate-iii/
// 滑动窗口 + 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口 + 有序集合
// 除下标差不超过 $indexDiff$ 外，还要求值差不超过 $valueDiff$。哈希只能判相等，无法在窗口内找“最接近”的数。 维护长度为 $indexDiff$ 的有序集合：对 $v$ 查找不小于 $v-valueDiff$ 的最小元，若它也不超过 $v+valueDiff$ 则成功。随后插入 $v$，并删去滑出窗口的元素。 我们维护一个大小为 $k$ 的滑动窗口，窗口中的元素保持有序。 遍历数组 $nums$，对于每个元素 $nums[i]$，我们在有序集合中查找第一个大于等于 $nums[i] - t$ 的元素，如果元素存在，并且该元素小于等于 $nums[i] + t$，说明找到了一对符合条件的元素，返回 `true`。否则，我们将 $nums[i]$ 插入到有序集合中，并且如果有序集合的大小超过了 $k$，我们需要将最早加入有序集合的元素删除。
// 时间复杂度 O(n log k)。其中 n 是数组 nums 的长度。对于每个元素，我们需要 O(log k) 的时间来查找有序集合中的元素，一共有 n 个元素，因此总时间复杂度是 O(n log k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md
namespace method1 {
class Solution {
public:
    bool containsNearbyAlmostDuplicate(vector<int>& nums, int indexDiff, int valueDiff) {
        set<long> s;
        for (int i = 0; i < nums.size(); ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = s.lower_bound((long) nums[i] - valueDiff);
            if (it != s.end() && *it <= (long) nums[i] + valueDiff) return true;
            s.insert((long) nums[i]);
            if (i >= indexDiff) s.erase((long) nums[i - indexDiff]);
        }
        return false;
    }
};
}

// 解法 2 · 有序集合
// 时间 O(nlog k)，空间 O(k)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/220.%20Contains%20Duplicate%20III
namespace method2 {
class Solution {
 public:
  bool containsNearbyAlmostDuplicate(vector<int>& nums, int indexDiff,
                                     int valueDiff) {
    if (nums.empty() || indexDiff <= 0 || valueDiff < 0)
      return false;

    const long mn = ranges::min(nums);
    const long diff = valueDiff + 1L;  // In case that `valueDiff` equals 0.
    // Use long because the corner case INT_MAX - (-1) will overflow.
    unordered_map<long, long> bucket;

    for (int i = 0; i < nums.size(); ++i) {
      const long num = nums[i];
      const long key = getKey(num, mn, diff);
      if (bucket.contains(key))  // the current bucket
        return true;
      if (bucket.contains(key - 1) &&
          num - bucket[key - 1] < diff)  // the left adjacent bucket
        return true;
      if (bucket.contains(key + 1) &&
          bucket[key + 1] - num < diff)  // the right adjacent bucket
        return true;
      bucket[key] = num;
      // 边界自测  令 i 恰好等于 indexDiff，仍会进入这一分支。若改变比较符号，最小反例是什么？
      if (i >= indexDiff)
        bucket.erase(getKey(nums[i - indexDiff], mn, diff));
    }

    return false;
  }

 private:
  int getKey(long num, long mn, long diff) {
    return (num - mn) / diff;
  }
};
}

// 解法 3 · BFS与二分查找
// 时间 O(nlogk)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/contains-duplicate-iii.cpp
namespace method3 {
// Time:  O(nlogk)
// Space: O(k)

class Solution {
public:
    bool containsNearbyAlmostDuplicate(vector<int>& nums, int k, int t) {
        if (k < 0 || t < 0) {
            return false;
        }
        
        queue<int64_t> window;
        multiset<int64_t> bst;
        for (int i = 0; i < nums.size(); ++i) {
            // Only keep at most k elements.
            // 边界自测  令 bst.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (bst.size() > k) {
                int num = window.front();
                window.pop();
                bst.erase(bst.find(num));
            }
            // Every search costs time: O(logk).
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            const auto it = bst.lower_bound(static_cast<int64_t>(nums[i]) - t);
            if (it == bst.cend() || (*it - nums[i]) > t) {
                // Not found.
                window.emplace(nums[i]);
                bst.emplace(nums[i]);
            } else {
                return true;
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
