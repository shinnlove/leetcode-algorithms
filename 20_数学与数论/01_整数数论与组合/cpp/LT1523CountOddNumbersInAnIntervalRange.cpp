// LeetCode 1523 · 在区间范围内统计奇数数目 / Count Odd Numbers in an Interval Range · Easy
// 配套笔记  ../LT_1523_数学与数论_在区间范围内统计奇数数目.md
// 手算样例 1（参数列表 → 参考结果）  [3,7] → 3
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #676
// https://leetcode.cn/problems/count-odd-numbers-in-an-interval-range/
// 前缀和思想、数学、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1523.Count%20Odd%20Numbers%20in%20an%20Interval%20Range/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-odd-numbers-in-an-interval-range.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和思想
// 统计闭区间 $[low,high]$ 中的奇数个数。区间长度可达 $10^9$，不能逐个数判断奇偶。 $[0,x]$ 中奇数的个数为 $⌊ (x+1)/2⌋$。因此答案等于 $[0,high]$ 的奇数个数减去 $[0,low-1]$ 的奇数个数，即 $⌊(high+1)/2⌋-⌊ low/2⌋$，可用移位在常数时间内求出。 我们知道，在 $[0, x]$ 范围内奇数的个数为 $⌊\frac{x+1}{2}⌋$。因此， $[low, high]$ 范围内奇数的个数为 $⌊\frac{high+1}{2}⌋ - ⌊\frac{low}{2}⌋$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1523.Count%20Odd%20Numbers%20in%20an%20Interval%20Range/README.md
namespace method1 {
class Solution {
public:
    int countOdds(int low, int high) {
        return (high + 1 >> 1) - (low >> 1);
    }
};
}

// 解法 2 · 数学
// In any range of consecutive integers, odd and even numbers alternate. In a range of length `n`, there are `n/2` odd numbers if `n` is even. If `n` is odd, the count depends on whether the range starts with an odd number. Starting with odd gives one extra odd number.
// 时间: O(1) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-odd-numbers-in-an-interval-range.md
namespace method2 {
class Solution {
public:
    int countOdds(int low, int high) {
        int length = high - low + 1;
        int count = length / 2;
        if (length % 2 == 1 && low % 2 == 1) {
            count++;
        }
        return count;
    }
};
}

// 解法 3 · 枚举所有候选
// The simplest approach is to iterate through every number in the range and check if it is odd. We count all numbers where the least significant bit is 1.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-odd-numbers-in-an-interval-range.md
namespace method3 {
class Solution {
public:
    int countOdds(int low, int high) {
        int odd = 0;
        for (int num = low; num <= high; num++) {
            if (num & 1) {
                odd++;
            }
        }
        return odd;
    }
};
}

using Solution = method1::Solution;
