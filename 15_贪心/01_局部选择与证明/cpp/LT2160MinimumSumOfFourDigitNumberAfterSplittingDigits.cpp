// LeetCode 2160 · 拆分数位后四位数字的最小和 / Minimum Sum of Four Digit Number After Splitting Digits · Easy
// 配套笔记  ../LT_2160_贪心_拆分数位后四位数字的最小和.md
// 手算样例 1（参数列表 → 参考结果）  [2932] → 52
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1856
// https://leetcode.cn/problems/minimum-sum-of-four-digit-number-after-splitting-digits/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 四位数字拆成两个整数，要求和最小。前导零允许。枚举所有拆分方式数量很少，但更直接的是让两个数都尽量小，即较小的两个数字做十位。 取出四位排序后，十位取最小的两个，个位取剩下两个。 和为 $10(a+b)+c+d$。
// 题面固定字长模型下时间 O(1)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
namespace method1 {
class Solution {
public:
    int minimumSum(int num) {
        vector<int> nums;
        while (num) {
            nums.push_back(num % 10);
            num /= 10;
        }
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        return 10 * (nums[0] + nums[1]) + nums[2] + nums[3];
    }
};
}

// 解法 2 · 贪心
// 时间 O(d) = O(1), d is the number of digits，空间 O(d) = O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sum-of-four-digit-number-after-splitting-digits.cpp
namespace method2 {
// Time:  O(d) = O(1), d is the number of digits
// Space: O(d) = O(1)

// greedy
class Solution {
public:
    int minimumSum(int num) {
        vector<int> nums;
        for (; num; num /= 10) {
            nums.emplace_back(num % 10);
        }
        inplace_counting_sort(&nums, false);
        int a = 0, b = 0;
        for (const auto& x: nums) {
            a = a * 10 + x;
            swap(a, b);
        }
        return a + b;
    }

private:
    void inplace_counting_sort(vector<int> *nums, bool is_reverse) {
        const int max_num = *max_element(cbegin(*nums), cend(*nums));
        vector<int> count(max_num + 1);
        for (const auto& num : *nums) {
            // 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++count[num];
        }
        for (int i = 1; i < size(count); ++i) {
            count[i] += count[i - 1];
        }
        for (int i = size(*nums) - 1; i >= 0; --i) {  // inplace but unstable sort
            while ((*nums)[i] >= 0) {
                // 2. count 以 (*nums)[i] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --count[(*nums)[i]];
                const int j = count[(*nums)[i]];
                tie((*nums)[i], (*nums)[j]) = pair((*nums)[j], ~(*nums)[i]);
            }
        }
        for (auto& num : *nums) {
            num = ~num;  // restore values
        }
        if (is_reverse) {  // unstable sort
            reverse(begin(*nums), end(*nums));
        }
    }
};
}

using Solution = method1::Solution;
