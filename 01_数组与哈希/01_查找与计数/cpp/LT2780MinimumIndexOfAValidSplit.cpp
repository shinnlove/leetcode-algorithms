// LeetCode 2780 · 合法分割的最小下标 / Minimum Index of a Valid Split · Medium
// 配套笔记  ../LT_2780_数组与哈希_合法分割的最小下标.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,2]] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1863
// https://leetcode.cn/problems/minimum-index-of-a-valid-split/
// 哈希表、Boyer-Moore Voting Algorithm、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 合法分割要求左右两段的支配元素相同。支配元素是出现次数严格过半者，整个数组的支配元素若存在则唯一，分割后也必须是它。 先用计数找出全局众数 $x$ 及其频次，再扫前缀累计 $x$ 的次数，当左右两段都严格过半时返回当前下标。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
namespace method1 {
class Solution {
public:
    int minimumIndex(vector<int>& nums) {
        int x = 0, cnt = 0;
        unordered_map<int, int> freq;
        for (int v : nums) {
            // freq 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++freq[v];
            if (freq[v] > cnt) {
                cnt = freq[v];
                x = v;
            }
        }
        int cur = 0;
        for (int i = 1; i <= nums.size(); ++i) {
            if (nums[i - 1] == x) {
                ++cur;
                if (cur * 2 > i && (cnt - cur) * 2 > nums.size() - i) {
                    return i - 1;
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · Boyer-Moore Voting Algorithm
// Since the problem guarantees a dominant element exists in the full array, we can first identify it using Boyer-Moore voting. This algorithm finds the majority element in O(n) time and O(1) space by maintaining a candidate and a counter. Once we know the dominant element, we just need to track its count on each side as we scan through, checking if it remains dominant in both portions at each potential split.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
namespace method2 {
class Solution {
public:
    int minimumIndex(vector<int>& nums) {
        int majority = 0, count = 0;
        for (int num : nums) {
            if (count == 0) majority = num;
            count += (num == majority ? 1 : -1);
        }

        int leftCnt = 0, rightCnt = count_if(nums.begin(), nums.end(),
                                             [&](int x) { return x == majority; });

        int n = nums.size();
        for (int i = 0; i < n; i++) {
            if (nums[i] == majority) {
                leftCnt++;
                rightCnt--;
            }

            int leftLen = i + 1;
            int rightLen = n - i - 1;

            if (2 * leftCnt > leftLen && 2 * rightCnt > rightLen) {
                return i;
            }
        }

        return -1;
    }
};
}

// 解法 3 · 枚举所有候选
// A valid split requires that the same element is dominant in both the left and right subarrays. The dominant element must appear more than half the time in each part. The straightforward approach is to try every possible split point and, for each one, count element frequencies in both halves. We then check if any element satisfies the dominance condition on both sides.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
namespace method3 {
class Solution {
public:
    int minimumIndex(vector<int>& nums) {
        int n = nums.size();

        for (int i = 0; i < n - 1; i++) {
            unordered_map<int, int> leftCnt, rightCnt;
            for (int l = 0; l <= i; l++) {
                // 1. leftCnt 以 nums[l] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                leftCnt[nums[l]]++;
            }
            for (int r = i + 1; r < n; r++) {
                // 2. rightCnt 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                rightCnt[nums[r]]++;
            }

            for (auto& [num, cnt] : leftCnt) {
                if (cnt > (i + 1) / 2 && rightCnt[num] > (n - i - 1) / 2) {
                    return i;
                }
            }
        }

        return -1;
    }
};
}

using Solution = method1::Solution;
