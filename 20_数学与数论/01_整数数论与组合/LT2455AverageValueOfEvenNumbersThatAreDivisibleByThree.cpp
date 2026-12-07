// LeetCode 2455 · 可被三整除的偶数的平均值 / Average Value of Even Numbers That Are Divisible by Three · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1766
// https://leetcode.cn/problems/average-value-of-even-numbers-that-are-divisible-by-three/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n ≤ 1000$，同时为偶数且整除 $3$ 即整除 $6$。累加这些数的和与个数，个数为 $0$ 则返回 $0$，否则整除平均。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
namespace method1 {
class Solution {
public:
    int averageValue(vector<int>& nums) {
        int s = 0, n = 0;
        for (int x : nums) {
            if (x % 6 == 0) {
                s += x;
                ++n;
            }
        }
        return n == 0 ? 0 : s / n;
    }
};
}

using Solution = method1::Solution;
