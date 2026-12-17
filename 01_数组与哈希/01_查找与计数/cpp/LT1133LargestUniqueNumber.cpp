// LeetCode 1133 · 最大唯一数 / Largest Unique Number · Easy
// 配套笔记  ../LT_1133_数组与哈希_最大唯一数.md
// 手算样例 1（参数列表 → 参考结果）  [[5,7,3,9,4,9,8,3,1]] → 8
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1953
// https://leetcode.cn/problems/largest-unique-number/
// 计数 + 倒序遍历、排序、Sorted Map
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 倒序遍历
// 只出现一次的数中取最大，没有则返回 $-1$。计数后筛选频次为 $1$ 的键并取最大即可。值域 $≤ 1000$ 时也可用定长数组从大到小扫，语义相同。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 为数组长度；而 M 为数组中出现的最大数字，本题中 M ≤ 1000。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
namespace method1 {
class Solution {
public:
    int largestUniqueNumber(vector<int>& nums) {
        int cnt[1001]{};
        for (int& x : nums) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        for (int x = 1000; ~x; --x) {
            if (cnt[x] == 1) {
                return x;
            }
        }
        return -1;
    }
};
}

// 解法 2 · 排序
// After sorting in descending order, we can scan from largest to smallest. A number is unique if it differs from its neighbors. We skip over groups of duplicates and return the first number that appears exactly once.
// 时间: O(n · log n) 空间: O(S) Depends on the language of implementation
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
namespace method2 {
class Solution {
public:
    int largestUniqueNumber(vector<int>& nums) {
        int n = nums.size();

        // If there's only one element, it's unique by default
        if (n == 1) {
            return nums[0];
        }

        sort(nums.begin(), nums.end(), greater<int>());

        // Start from the beginning (largest numbers)
        int currentIndex = 0;

        // 边界自测  令 currentIndex 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (currentIndex < n) {
            // If it's the last element or different from the next one,
            // it's unique
            if (currentIndex == n - 1 ||
                nums[currentIndex] != nums[currentIndex + 1]) {
                return nums[currentIndex];
            }

            // Skip duplicates
            while (currentIndex < n - 1 &&
                   nums[currentIndex] == nums[currentIndex + 1]) {
                currentIndex++;
            }

            // Move to the next unique number
            currentIndex++;
        }

        return -1;
    }
};
}

// 解法 3 · Sorted Map
// We can count the frequency of each number using a sorted map (tree map). Since the map maintains keys in sorted order, we iterate from the largest key downward and return the first key with frequency `1`.
// 时间: O(n · log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
namespace method3 {
class Solution {
public:
    int largestUniqueNumber(vector<int>& nums) {
        // Use a map to store numbers and their frequencies
        map<int, int> frequencyMap;

        // Populate the frequencyMap
        for (int num : nums) {
            // frequencyMap 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            frequencyMap[num]++;
        }

        // Initialize the result to -1 (default if no unique number is found)
        int largestUnique = -1;

        // Iterate through the map in reverse order (largest to smallest)
        for (auto it = frequencyMap.rbegin(); it != frequencyMap.rend(); ++it) {
            // If the frequency is 1, we've found our largest unique number
            if (it->second == 1) {
                largestUnique = it->first;
                break;
            }
        }

        return largestUnique;
    }
};
}

using Solution = method1::Solution;
