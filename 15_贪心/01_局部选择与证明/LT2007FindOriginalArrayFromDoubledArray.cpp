// LeetCode 2007 · 从双倍数组中还原原数组 / Find Original Array From Doubled Array · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #820
// https://leetcode.cn/problems/find-original-array-from-doubled-array/
// 排序、BFS、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// $n ≤ 10^5$，不能对每个元素再线性查找其两倍。若 `changed` 可由某数组翻倍得到，则其中最小者必属于原数组：更小的「一半」不存在。 排序后从小到大消费：每次把 $x$ 配给尚存的 $2x$。计数器记录剩余次数，已配对的 $x$ 跳过。 若某次 $2x$ 不足，则无法还原。零与重复值由计数器一并处理。 我们注意到，如果数组 `changed` 是一个双倍数组，那么数组 `changed` 中最小的元素也一定是原数组中的元素，因此，我们可以先对数组 `changed` 进行排序，然后以第一个元素作为起点，从小到大遍历数组 `changed`。 我们使用一个哈希表或数组 $cnt$ 来统计数组 `changed` 中每个元素的出现次数。对于数组 `changed` 中的每个元素 $x$，我们首先检查 $x$ 是否存在于 $cnt$ 中。如果不存在，我们直接跳过这个元素。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 changed 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> findOriginalArray(vector<int>& changed) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(changed.begin(), changed.end());
        vector<int> cnt(changed.back() + 1);
        for (int x : changed) {
            ++cnt[x];
        }
        vector<int> ans;
        for (int x : changed) {
            if (cnt[x] == 0) {
                continue;
            }
            --cnt[x];
            int y = x << 1;
            if (y >= cnt.size() || cnt[y] <= 0) {
                return {};
            }
            --cnt[y];
            ans.push_back(x);
        }
        return ans;
    }
};
}

// 解法 2 · BFS、排序
// 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
namespace method2 {
class Solution {
 public:
  vector<int> findOriginalArray(vector<int>& changed) {
    vector<int> ans;
    queue<int> q;

    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(changed);

    for (const int num : changed)
      if (!q.empty() && num == q.front()) {
        q.pop();
      } else {
        q.push(num * 2);
        ans.push_back(num);
      }

    return q.empty() ? ans : vector<int>();
  }
};
}

// 解法 3 · 排序、哈希计数
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + klogk), k is the distinct number of changed，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-original-array-from-doubled-array.cpp
namespace method3 {
// Time:  O(n + klogk), k is the distinct number of changed
// Space: O(k)

class Solution {
public:
    vector<int> findOriginalArray(vector<int>& changed) {
        if (size(changed) % 2) {
            return {};
        }
        unordered_map<int, int> cnts;
        for (const auto& x : changed) {
            ++cnts[x];
        }
        vector<int> nums;
        for (const auto& [x, _] : cnts) {
            nums.emplace_back(x);
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(nums), end(nums));
        vector<int> result;
        for (const auto& x : nums) {
            if (cnts[x] > cnts[2 * x]) {
                return {};
            }
            for (int i = 0; i < cnts[x]; ++i, --cnts[2 * x]) {
                result.emplace_back(x);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
