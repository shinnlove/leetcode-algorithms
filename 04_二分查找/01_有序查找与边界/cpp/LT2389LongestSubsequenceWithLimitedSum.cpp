// LeetCode 2389 · 和有限的最长子序列 / Longest Subsequence With Limited Sum · Easy
// 04_二分查找 / 01_有序查找与边界 · 全局 #1127
// https://leetcode.cn/problems/longest-subsequence-with-limited-sum/
// 排序 + 前缀和 + 二分查找、排序 + 离线查询 + 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 前缀和 + 二分查找
// 子序列和不超过查询值且尽量长，应取最小的若干元素。 $n,m ≤ 1000$，排序后前缀和即可。 升序后前缀 $s[j]$ 是选 $j+1$ 个最小元的和。对每个查询二分第一个超过上限的位置，下标即最大长度。
// 时间复杂度 O((n + m) log n)，空间复杂度 O(n) 或 O(log n)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
namespace method1 {
class Solution {
public:
    vector<int> answerQueries(vector<int>& nums, vector<int>& queries) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(nums);
        for (int i = 1; i < nums.size(); i++) {
            nums[i] += nums[i - 1];
        }
        vector<int> ans;
        for (const auto& q : queries) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            ans.emplace_back(upper_bound(nums.begin(), nums.end(), q) - nums.begin());
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 离线查询 + 双指针
// 方法一对每个查询独立二分。查询离线按上限排序后，双指针只向前加元素，总时间在排序之外变为线性。
// 时间复杂度 O(n log n + m)，空间复杂度 O(m)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
namespace method2 {
class Solution {
public:
    vector<int> answerQueries(vector<int>& nums, vector<int>& queries) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        int m = queries.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return queries[i] < queries[j];
        });
        vector<int> ans(m);
        int s = 0, j = 0;
        for (int i : idx) {
            while (j < nums.size() && s + nums[j] <= queries[i]) {
                s += nums[j++];
            }
            ans[i] = j;
        }
        return ans;
    }
};
}

// 解法 3 · 排序
// 代码使用递归调用。与首解相比，省去二分定位。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort(nums) + qn)，空间 O(q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2389.%20Longest%20Subsequence%20With%20Limited%20Sum
namespace method3 {
class Solution {
 public:
  vector<int> answerQueries(vector<int>& nums, vector<int>& queries) {
    vector<int> ans;

    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(nums);

    for (const int query : queries)
      ans.push_back(numOfElementsLessThan(nums, query));

    return ans;
  }

 private:
  int numOfElementsLessThan(const vector<int>& nums, int query) {
    int sum = 0;
    for (int i = 0; i < nums.size(); ++i) {
      sum += nums[i];
      if (sum > query)
        return i;
    }
    return nums.size();
  }
};
}

using Solution = method1::Solution;
