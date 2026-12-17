// LeetCode 1295 · 统计位数为偶数的数字 / Find Numbers with Even Number of Digits · Easy
// 配套笔记  ../LT_1295_数学与数论_统计位数为偶数的数字.md
// 手算样例 1（参数列表 → 参考结果）  [[12,345,2,6,7896]] → 2
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #500
// https://leetcode.cn/problems/find-numbers-with-even-number-of-digits/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n ≤ 500$，把每个数转成十进制字符串看长度奇偶即可。位数也可反复除 $10$ 得到，字符串写法更短。
// 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的元素的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
namespace method1 {
class Solution {
public:
    int findNumbers(vector<int>& nums) {
        int ans = 0;
        for (int& x : nums) {
            ans += to_string(x).size() % 2 == 0;
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(nlog(logm)), n the length of nums, m is the max value of nums，空间 O(logm)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-numbers-with-even-number-of-digits.cpp
namespace method2 {
// Time:  O(nlog(logm)), n the length of nums, m is the max value of nums
// Space: O(logm)

class Solution {
public:
    Solution() {
        static const int M = 1e5;
        lookup_.emplace_back(0);
        int i = 10;
        for (; i < M; i *= 10) {
            lookup_.emplace_back(i);
        }
        lookup_.emplace_back(i);
    }

    int findNumbers(vector<int>& nums) {
        return accumulate(nums.cbegin(), nums.cend(), 0,
                          [this](const auto& x, const auto& y) {
                              return x + int(digit_count(y) % 2 == 0);
                          });
    }

private:
    int digit_count(int n) {
        return distance(lookup_.cbegin(),
                        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                        upper_bound(lookup_.cbegin(), lookup_.cend(), n));
    }
    
    vector<int> lookup_;
};
}

// 解法 3 · 前缀和
// 时间 O(nlogm), n the length of nums, m is the max value of nums，空间 O(logm)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-numbers-with-even-number-of-digits.cpp
namespace method3 {
class Solution {
public:
    int findNumbers(vector<int>& nums) {
        return accumulate(nums.cbegin(), nums.cend(), 0,
                          [this](const auto& x, const auto& y) {
                              return x + int(digit_count(y) % 2 == 0);
                          });
    }

private:
    int digit_count(int n) {
        int result = 0;
        for (; n; n /= 10, ++result);
        return result;
    }
};
}

using Solution = method1::Solution;
