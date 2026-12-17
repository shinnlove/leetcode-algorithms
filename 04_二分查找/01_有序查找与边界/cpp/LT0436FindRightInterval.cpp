// LeetCode 436 · 寻找右区间 / Find Right Interval · Medium
// 配套笔记  ../LT_0436_二分查找_寻找右区间.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2]]] → [-1]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1595
// https://leetcode.cn/problems/find-right-interval/
// 排序 + 二分查找、二分查找、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 每个区间要找起点不小于其终点、且起点最小的区间。对每个终点线性扫描是 $O(n^2)$。 把 $(start,index)$ 按起点排序，对每个终点二分第一个 $start≥ end$。 排序后起点单调，二分给出「最靠左的合法起点」，下标一并存入以免排序打乱对应关系。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为区间的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
namespace method1 {
class Solution {
public:
    vector<int> findRightInterval(vector<vector<int>>& intervals) {
        int n = intervals.size();
        vector<pair<int, int>> arr;
        for (int i = 0; i < n; ++i) {
            arr.emplace_back(intervals[i][0], i);
        }
        // 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        sort(arr.begin(), arr.end());
        vector<int> ans;
        for (auto& e : intervals) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(arr.begin(), arr.end(), make_pair(e[1], -1)) - arr.begin();
            ans.push_back(j == n ? -1 : arr[j].second);
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找、有序集合
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
namespace method2 {
class Solution {
 public:
  vector<int> findRightInterval(vector<vector<int>>& intervals) {
    vector<int> ans;
    map<int, int> startToIndex;

    for (int i = 0; i < intervals.size(); ++i)
      startToIndex[intervals[i][0]] = i;

    for (const vector<int>& interval : intervals) {
      // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      const auto it = startToIndex.lower_bound(interval[1]);
      ans.push_back(it == startToIndex.cend() ? -1 : it->second);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
