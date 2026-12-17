// LeetCode 2099 · 找到和最大的长度为 K 的子序列 / Find Subsequence of Length K With the Largest Sum · Easy
// 配套笔记  ../LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3,3],2] → [3,3]
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #717
// https://leetcode.cn/problems/find-subsequence-of-length-k-with-the-largest-sum/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2099.Find%20Subsequence%20of%20Length%20K%20With%20the%20Largest%20Sum/README.md
#include <bits/stdc++.h>
#include <ranges>
using namespace std;

// 解法 1 · 排序
// 要和最大且保持相对顺序。等价于选出值最大的 $k$ 个下标，再按原下标排序。 $n ≤ 1000$，对下标按值排序即可。 取排序后的最后 $k$ 个下标，再按位置升序读出元素。 我们先创建一个索引数组 $idx$，数组中的每个元素是数组 $nums$ 的下标。然后我们根据数组 $nums$ 的值对索引数组 $idx$ 进行排序，排序的规则是 $nums[i] < nums[j]$，其中 $i$ 和 $j$ 是索引数组 $idx$ 中的两个下标。 排序完成后，我们取索引数组 $idx$ 的最后 $k$ 个元素，这 $k$ 个元素对应的就是数组 $nums$ 中最大的 $k$ 个元素。然后我们对这 $k$ 个下标进行排序，得到的就是最大的 $k$ 个元素在数组 $nums$ 中的顺序。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2099.Find%20Subsequence%20of%20Length%20K%20With%20the%20Largest%20Sum/README.md
namespace method1 {

class Solution {
public:
    vector<int> maxSubsequence(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> idx(n);
        ranges::iota(idx, 0);
        // 直接重排 idx 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(idx, [&](int i, int j) { return nums[i] < nums[j]; });
        ranges::sort(idx | views::drop(n - k));
        vector<int> ans(k);
        for (int i = n - k; i < n; ++i) {
            ans[i - (n - k)] = nums[idx[i]];
        }
        return ans;
    }
};
}

// 解法 2 · 快速选择 solution
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-subsequence-of-length-k-with-the-largest-sum.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// quick select solution
class Solution {
public:
    vector<int> maxSubsequence(vector<int>& nums, int k) {
        vector<int> partition(begin(nums), end(nums));
        nth_element(begin(partition), begin(partition) + k - 1, end(partition), greater<int>());
        int cnt = count(begin(partition), begin(partition) + k, partition[k - 1]);
        vector<int> result;
        for (int i = 0; i < size(nums); ++i) {
            if (nums[i] > partition[k - 1] || (nums[i] == partition[k - 1] && --cnt >= 0)) {
                result.emplace_back(nums[i]);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
