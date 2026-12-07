// LeetCode 3727 · 最大交替平方和 / Maximum Alternating Sum of Squares · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #989
// https://leetcode.cn/problems/maximum-alternating-sum-of-squares/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3727.Maximum%20Alternating%20Sum%20of%20Squares/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 交替得分只依赖平方值的奇偶下标，符号与原数正负无关。平方大的应放在正号位置、小的放在负号位置；按平方排序后，后一半之和减去前一半之和即为最优。 我们可以将数组中的元素按其平方值进行排序，然后将平方值较大的元素放在偶数下标位置，平方值较小的元素放在奇数下标位置。 最终的交替得分即为平方值较大的元素之和减去平方值较小的元素之和，即数组 $nums$ 排序后的后半部分元素平方和减去前半部分元素平方和。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3727.Maximum%20Alternating%20Sum%20of%20Squares/README.md
namespace method1 {
class Solution {
public:
    long long maxAlternatingSum(vector<int>& nums) {
        for (int& x : nums) {
            x = x * x;
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(nums);
        long long ans = 0;
        int m = nums.size() >> 1;
        for (int i = 0; i < nums.size(); ++i) {
            ans += i < m ? -nums[i] : nums[i];
        }
        return ans;
    }
};
}

// 解法 2 · 贪心, 快速选择
// 完整实现位于本题的 C++ 文件。返回处 `return accumulate(cbegin(arr), cend(arr), 0ll) - 2 * accumulate(cbegin(arr), cbegin(arr) + (size(arr) / 2), 0ll)` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-alternating-sum-of-squares.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// greedy, quick select
class Solution {
public:
    long long maxAlternatingSum(vector<int>& nums) {
        vector<int> arr(size(nums));
        for (int i = 0; i < size(arr); ++i) {
            arr[i] = nums[i] * nums[i];
        }
        nth_element(begin(arr), begin(arr) + (size(nums) / 2), end(arr));
        return accumulate(cbegin(arr), cend(arr), 0ll) - 2 * accumulate(cbegin(arr), cbegin(arr) + (size(arr) / 2), 0ll);
    }
};
}

// 解法 3 · 贪心, 排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-alternating-sum-of-squares.cpp
namespace method3 {
class Solution {
public:
    long long maxAlternatingSum(vector<int>& nums) {
        vector<int> arr(size(nums));
        for (int i = 0; i < size(arr); ++i) {
            arr[i] = nums[i] * nums[i];
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(arr), end(arr));
        return accumulate(cbegin(arr), cend(arr), 0ll) - 2 * accumulate(cbegin(arr), cbegin(arr) + (size(arr) / 2), 0ll);
    }
};
}

using Solution = method1::Solution;
