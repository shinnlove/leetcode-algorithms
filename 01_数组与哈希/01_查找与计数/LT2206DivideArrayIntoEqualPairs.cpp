// LeetCode 2206 · 将数组划分成相等数对 / Divide Array Into Equal Pairs · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1637
// https://leetcode.cn/problems/divide-array-into-equal-pairs/
// 计数、排序、哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 长度为 $2n$ 的数组要分成 $n$ 对相等元素。配对方案不必输出，只需判断是否存在。若枚举所有配对， $n ≤ 500$ 仍会陷入组合搜索。 一对相等元素会消耗该值两次，因此每个值的出现次数必须为偶数。用计数器统计频率，检查是否全部为偶数即可。 $n$ 很小，哈希表一次遍历足够。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
namespace method1 {
class Solution {
public:
    bool divideArray(vector<int>& nums) {
        int cnt[510]{};
        for (int x : nums) {
            ++cnt[x];
        }
        for (int i = 1; i <= 500; ++i) {
            if (cnt[i] % 2) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 排序
// For an array to be divisible into pairs of equal elements, every distinct value must appear an even number of times. By sorting the array, identical elements become adjacent. We can then scan through and count consecutive runs of equal values. If any run has an odd length, we cannot form valid pairs.
// 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
namespace method2 {
class Solution {
public:
    bool divideArray(vector<int>& nums) {
        int N = nums.size();
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());

        int i = 0;
        while (i < N) {
            int j = i;
            while (j < N && nums[i] == nums[j]) {
                j++;
            }

            if ((j - i) % 2 != 0) {
                return false;
            }

            i = j;
        }

        return true;
    }
};
}

// 解法 3 · 哈希表
// We can count the frequency of each element using a hash map. After counting, we check if every element appears an even number of times. If any element has an odd count, it cannot be fully paired, so we return `false`.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
namespace method3 {
class Solution {
public:
    bool divideArray(vector<int>& nums) {
        unordered_map<int, int> count;
        for (int num : nums) {
            count[num]++;
        }

        for (auto& [key, cnt] : count) {
            if (cnt % 2 == 1) {
                return false;
            }
        }

        return true;
    }
};
}

using Solution = method1::Solution;
