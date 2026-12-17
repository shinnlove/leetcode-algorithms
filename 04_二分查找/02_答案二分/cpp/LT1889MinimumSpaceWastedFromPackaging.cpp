// LeetCode 1889 · 装包裹的最小浪费空间 / Minimum Space Wasted From Packaging · Hard
// 配套笔记  ../LT_1889_二分查找_装包裹的最小浪费空间.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5],[[4,8],[2,8]]] → 6
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1961
// https://leetcode.cn/problems/minimum-space-wasted-from-packaging/
// 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 每个供应商提供一组箱子，箱子只能装不大于其尺寸的包裹且每个箱子至多一个包裹，求最小浪费空间。包裹与箱子都可达 $10^5$，对每个箱子扫描包裹不可行。 包裹排序后，对每个供应商的箱子也排序。用二分把能装进当前箱子、尚未装箱的包裹一次性切出，累加 $b×$ 个数。总空间减包裹总和即浪费，取各供应商的最小者。
// 时间复杂度 O(n log n + l log l + l log n)，空间复杂度 O(log n + log l)。其中 n 是包裹的数量，而 l 是所有箱子的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
namespace method1 {
class Solution {
public:
    int minWastedSpace(vector<int>& packages, vector<vector<int>>& boxes) {
        int n = packages.size(), m = boxes.size();
        // 1. 先使 packages 有序，后面的二分才能根据中点判断整侧元素。
        sort(packages.begin(), packages.end());
        const int mod = 1e9 + 7;
        const long long inf = 1LL << 62;
        // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long ans = inf;
        for (auto& box : boxes) {
            // 3. 先使 box 有序，后面的二分才能根据中点判断整侧元素。
            sort(box.begin(), box.end());
            if (packages.back() > box.back()) {
                continue;
            }
            int i = 0;
            long long s = 0;
            for (auto& b : box) {
                // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                int j = upper_bound(packages.begin() + i, packages.end(), b) - packages.begin();
                s += 1LL * (j - i) * b;
                i = j;
            }
            ans = min(ans, s);
        }
        return ans == inf ? -1 : (ans - accumulate(packages.begin(), packages.end(), 0LL)) % mod;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort(n) + sort(m) + mlog n), 其中 n = ／packages／ and m = ／boxes／，空间 O(sort(n) + sort(m))
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1889.%20Minimum%20Space%20Wasted%20From%20Packaging
namespace method2 {
class Solution {
 public:
  int minWastedSpace(vector<int>& packages, vector<vector<int>>& boxes) {
    constexpr int kMod = 1'000'000'007;
    constexpr long kInf = 100'000'000'000;
    const long packagesSum = accumulate(packages.begin(), packages.end(), 0L);
    long minBoxesSum = kInf;

    // 1. 先使 packages 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(packages);

    for (vector<int>& box : boxes) {
      // 2. 先使 box 有序，后面的二分才能根据中点判断整侧元素。
      ranges::sort(box);
      if (box.back() < packages.back())
        continue;
      long accu = 0;
      long i = 0;
      for (const int b : box) {
        const long j = firstGreaterEqual(packages, b + 1);
        accu += b * (j - i);
        i = j;
      }
      // 3. minBoxesSum 是滚动维护的历史最小值。新候选 accu 不能改进时保留原值。
      minBoxesSum = min(minBoxesSum, accu);
    }

    return minBoxesSum == kInf ? -1 : (minBoxesSum - packagesSum) % kMod;
  }

 private:
  int firstGreaterEqual(const vector<int>& arr, int target) {
    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return ranges::lower_bound(arr, target) - arr.begin();
  }
};
}

// 解法 3 · 二分查找、排序
// 与首解相比，省去位集合、字符排序键。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(mlogm + nlogn + mlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-space-wasted-from-packaging.cpp
namespace method3 {
// Time:  O(mlogm + nlogn + mlogn)
// Space: O(1)

class Solution {
public:
    int minWastedSpace(vector<int>& packages, vector<vector<int>>& boxes) {
        static const int MOD = 1e9 + 7;
        static const int64_t INF = numeric_limits<int64_t>::max();

        sort(begin(packages), end(packages));
        int64_t result = INF;
        for (auto& box : boxes) {
            sort(begin(box), end(box));
            if (box.back() < packages.back()) {
                continue;
            }
            int64_t curr = 0;
            auto left = cbegin(packages);
            for (const auto& b : box) {
                // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                auto right = upper_bound(left, cend(packages), b);
                curr += b * (right - left);
                left = right;
            }
            // result 是滚动维护的历史最小值。新候选 curr 不能改进时保留原值。
            result = min(result, curr);
        }
        int64_t total = accumulate(cbegin(packages), cend(packages), 0LL);
        return result != INF ? (result - total) % MOD : -1;
    }
};
}

using Solution = method1::Solution;
