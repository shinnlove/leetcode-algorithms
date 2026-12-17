// LeetCode 1822 · 数组元素积的符号 / Sign of the Product of an Array · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #879
// https://leetcode.cn/problems/sign-of-the-product-of-an-array/
// 直接遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接遍历
// 乘积的符号只取决于是否出现 $0$ 以及负数的个数。若先算出全部乘积再取符号，中间结果可能溢出。 从左到右维护符号 $ans$，遇 $0$ 立即返回，遇负数则翻转 $ans$。遍历结束即得乘积符号，全程使用常数空间且无需乘法。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int arraySign(vector<int>& nums) {
        int ans = 1;
        for (int v : nums) {
            if (!v) return 0;
            if (v < 0) ans *= -1;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
