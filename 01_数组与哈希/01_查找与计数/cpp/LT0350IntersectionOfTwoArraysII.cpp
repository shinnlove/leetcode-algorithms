// LeetCode 350 · 两个数组的交集 II / Intersection of Two Arrays II · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #455
// https://leetcode.cn/problems/intersection-of-two-arrays-ii/
// 哈希表、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 交集须保留出现次数，取两边的较小频次。相对 349，不能去重到一次。 统计 $nums1$ 的频次，扫 $nums2$：尚有余额则写入答案并减一。输出长度等于各值 $min$ 次数之和。 我们可以用一个哈希表 $cnt$ 统计数组 $nums1$ 中每个元素出现的次数，然后遍历数组 $nums2$，如果元素 $x$ 在 $cnt$ 中，并且 $x$ 的出现次数大于 $0$，那么将 $x$ 加入答案，然后将 $x$ 的出现次数减一。 遍历结束后，返回答案数组即可。
// 时间复杂度 O(m + n)，空间复杂度 O(m)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> intersect(vector<int>& nums1, vector<int>& nums2) {
        unordered_map<int, int> cnt;
        for (int x : nums1) {
            ++cnt[x];
        }
        vector<int> ans;
        for (int x : nums2) {
            if (cnt[x]-- > 0) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(m + n)，空间 O(min(m, n))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
namespace method2 {
// If the given array is not sorted and the memory is unlimited:
//   - Time:  O(m + n)
//   - Space: O(min(m, n))
// elif the given array is already sorted:
//   if m << n or m >> n:
//     - Time:  O(min(m, n) * log(max(m, n)))
//     - Space: O(1)
//   else:
//     - Time:  O(m + n)
//     - Soace: O(1)
// else: (the given array is not sorted and the memory is limited)
//     - Time:  O(max(m, n) * log(max(m, n)))
//     - Space: O(1)

// If the given array is not sorted and the memory is unlimited.
// Time:  O(m + n)
// Space: O(min(m, n))
// Hash solution.
class Solution {
public:
    vector<int> intersect(vector<int>& nums1, vector<int>& nums2) {
        if (nums1.size() > nums2.size()) {
            return intersect(nums2, nums1);
        }

        unordered_map<int, int> lookup;
        for (const auto& i : nums1) {
            ++lookup[i];
        }

        vector<int> result;
        for (const auto& i : nums2) {
            if (lookup[i] > 0) {
                result.emplace_back(i);
                --lookup[i];
            }
        }

        return result;
    }
};
}


using Solution = method1::Solution;
