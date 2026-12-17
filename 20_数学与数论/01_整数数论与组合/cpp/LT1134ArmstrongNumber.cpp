// LeetCode 1134 · 阿姆斯特朗数 / Armstrong Number · Easy
// 配套笔记  ../LT_1134_数学与数论_阿姆斯特朗数.md
// 手算样例 1（参数列表 → 参考结果）  [153] → true
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1954
// https://leetcode.cn/problems/armstrong-number/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1134.Armstrong%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 阿姆斯壮数要求各位数字的 $k$ 次幂之和等于自身， $k$ 为位数。先由十进制长度得 $k$，再反复取模累加幂次并整除缩小，最后与原数比较。位数很少，直接模拟即可。
// 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为给定的数字。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1134.Armstrong%20Number/README.md
namespace method1 {
class Solution {
public:
    bool isArmstrong(int n) {
        int k = to_string(n).size();
        int s = 0;
        for (int x = n; x; x /= 10) {
            s += pow(x % 10, k);
        }
        return s == n;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(klogk)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/armstrong-number.cpp
namespace method2 {
// Time:  O(klogk)
// Space: O(k)

class Solution {
public:
    bool isArmstrong(int N) {
        const auto& n_str = to_string(N);
        return accumulate(n_str.cbegin(), n_str.cend(), 0,
                          [&](const auto& x, const auto& y) {
                              return x + pow(y - '0', n_str.length());
                          }) == N;
    }
};
}

// 解法 3 · Calculate k by Converting to String
// An Armstrong number equals the sum of its digits each raised to the power of the total digit count. For example, 153 has 3 digits, and 1^3 + 5^3 + 3^3 = 153. The straightforward approach is to convert the number to a string to count digits, then extract each digit and compute the sum of powers. We compare this sum to the original number.
// 时间: O(M) 空间: O(1) constant space
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/armstrong-number.md
namespace method3 {
class Solution {
public:
    int getSumOfKthPowerOfDigits(int n, int k) {
        int result = 0;

        while (n != 0) {
            result += pow(n % 10, k);
            n /= 10;
        }

        return result;
    }

    bool isArmstrong(int n) {
        int length = to_string(n).length();

        return getSumOfKthPowerOfDigits(n, length) == n;
    }
};
}

using Solution = method1::Solution;
