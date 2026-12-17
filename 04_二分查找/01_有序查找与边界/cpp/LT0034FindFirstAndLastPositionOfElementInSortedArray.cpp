// LeetCode 34 · 在排序数组中查找元素的第一个和最后一个位置 / Find First and Last Position of Element in Sorted Array · Medium
// 配套笔记  ../LT_0034_二分查找_在排序数组中查找元素的第一个和最后一个位置.md
// 手算样例 1（参数列表 → 参考结果）  [[5,7,7,8,8,10],8] → [3,4]
// 自测  用 [2,2,2] 和不存在的值自测。要找的是最早、最晚两个命中位置，任意一次命中还不够。
// 04_二分查找 / 01_有序查找与边界 · 全局 #31
// https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/
// 两次边界二分、先定位目标再追踪左右边界、线性记录首次和末次出现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0034.Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次边界二分
// 扫描一遍记下 $target$ 的首次与末次出现，时间复杂度为 $O(n)$。 $n ≤ 10^5$ 且题目要求 $O(log n)$；即便先找到一个命中再向两侧扩展，最坏仍是线性。 数组非递减，左右边界各自是一个二分问题，不必在同一轮里同时寻找两端。左边界即第一个不小于 $target$ 的位置，右边界即第一个不小于 $target+1$ 的位置减一。两次下界查找即可；若两次结果相同，说明 $target$ 不存在。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0034.Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> searchRange(vector<int>& nums, int target) {
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        int l = lower_bound(nums.begin(), nums.end(), target) - nums.begin();
        // 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        int r = lower_bound(nums.begin(), nums.end(), target + 1) - nums.begin();
        if (l == r) {
            return {-1, -1};
        }
        return {l, r - 1};
    }
};
}

// 解法 2 · 先定位目标再追踪左右边界
// Binary search can find any occurrence of the target in O(log n) time, but we need both the first and last occurrences. The key insight is that when we find the target, instead of returning immediately, we continue searching. For the leftmost occurrence, we search the left half after finding a match. For the rightmost, we search the right half. This gives us two separate binary searches with a bias parameter.
// 时间: O(log n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
namespace method2 {
class Solution {
public:
    vector<int> searchRange(vector<int>& nums, int target) {
        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);
        return {left, right};
    }

private:
    int binarySearch(vector<int>& nums, int target, bool leftBias) {
        int l = 0, r = nums.size() - 1, i = -1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (target > nums[m]) {
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            } else if (target < nums[m]) {
                r = m - 1;
            } else {
                i = m;
                if (leftBias) {
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            }
        }
        return i;
    }
};
}

// 解法 3 · 线性记录首次和末次出现
// Since the array is sorted, all occurrences of the target will be consecutive. We can scan through the array once, recording the first and last positions where we encounter the target. The first time we see the target, we set both the start and end to that index. For subsequent matches, we only update the end position.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
namespace method3 {
class Solution {
public:
    vector<int> searchRange(vector<int>& nums, int target) {
        vector<int> res = {-1, -1};

        for (int i = 0; i < nums.size(); i++) {
            if (nums[i] == target) {
                if (res[0] == -1) {
                    res[0] = res[1] = i;
                } else {
                    res[1] = i;
                }
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
