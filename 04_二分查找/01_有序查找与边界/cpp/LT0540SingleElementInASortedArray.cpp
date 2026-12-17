// LeetCode 540 · 有序数组中的单一元素 / Single Element in a Sorted Array · Medium
// 配套笔记  ../LT_0540_二分查找_有序数组中的单一元素.md
// 利用相邻配对下标奇偶性定位唯一值。
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,3,3,4,4,8,8]] → 2
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #193
// https://leetcode.cn/problems/single-element-in-a-sorted-array/
// 二分查找、枚举所有候选、枚举所有候选 (Bitwise Xor)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0540.Single%20Element%20in%20a%20Sorted%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-element-in-a-sorted-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 有序数组中只有一个元素出现一次，其余成对相邻。要求 $O(log n)$，不能整表扫描。 成对元素占据偶数-奇数下标。若 $mid$ 与 $mid \oplus 1$ 仍是一对，则单独元素在右半，否则在左半（含 $mid$）。二分缩小到单独元素。按位异或避免讨论 $mid$ 奇偶分支。 题目给定的数组 $nums$ 是有序的，且要求在 $O(log n)$ 时间找到只出现一次的元素，因此我们考虑使用二分查找解决。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n - 1$，其中 $n$ 是数组的长度。 在每一步中，我们取中间位置 $mid = (l + r) / 2$，如果下标 $mid$ 为偶数，那么我们应该将 $nums[mid]$ 与 $nums[mid + 1]$ 进行比较；如果下标 $mid$ 为奇数，那么我们应该将 $nums[mid]$ 与 $nums[mid - 1]$ 进行比较。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0540.Single%20Element%20in%20a%20Sorted%20Array/README.md
namespace method1 {
class Solution {
public:
    int singleNonDuplicate(vector<int>& nums) {
        // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int l = 0, r = nums.size() - 1;
        while (l < r) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            if (nums[mid] != nums[mid ^ 1]) {
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return nums[l];
    }
};
}

// 解法 2 · 枚举所有候选
// The simplest approach is to scan the array and check each element against its neighbors. If an element is different from both its left and right neighbors, it must be the single element. This works because every other element appears exactly twice and must be adjacent to its duplicate in a sorted array.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-element-in-a-sorted-array.md
namespace method2 {
class Solution {
public:
    int singleNonDuplicate(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n; i++) {
            if ((i > 0 && nums[i] == nums[i - 1]) ||
                (i < n - 1 && nums[i] == nums[i + 1])) {
                continue;
            }
            return nums[i];
        }
        return -1;
    }
};
}

// 解法 3 · 枚举所有候选 (Bitwise Xor)
// XOR has a useful property: a number XORed with itself gives `0`, and a number XORed with `0` gives the number itself. Since every element except one appears twice, XORing all elements together will cancel out all pairs, leaving only the single element.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-element-in-a-sorted-array.md
namespace method3 {
class Solution {
public:
    int singleNonDuplicate(vector<int>& nums) {
        int xorr = 0;
        for (int num : nums) {
            xorr ^= num;
        }
        return xorr;
    }
};
}

using Solution = method1::Solution;
