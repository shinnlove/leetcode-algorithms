// LeetCode 238 · 除了自身以外数组的乘积 / Product of Array Except Self · Medium
// 配套笔记  ../LT_0238_前后缀与差分_除了自身以外数组的乘积.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [24,12,8,6]
// 自测  [2,0,3] 应得到 [0,6,0]。每格只乘严格位于它左右两侧的元素，空侧的乘积为 1。
// 13_前后缀与差分 / 01_前后缀乘积 · 全局 #19
// https://leetcode.cn/problems/product-of-array-except-self/
// 结果数组存前缀积，逆向累乘后缀、独立前缀积与后缀积数组、逐个排除下标并枚举乘积
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 结果数组存前缀积，逆向累乘后缀
// We can compute the product of all elements except the current one without using extra prefix and suffix arrays. Instead, we reuse the result array and build the answer in two simple passes: - In the first pass, we fill `res[i]` with the product of all elements to the left of `i` (prefix product). - In the second pass, we multiply each `res[i]` with the product of all elements to the right of `i` (`postfix` product).
// 时间: O(n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
namespace method1 {
class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> res(n, 1);

        for (int i = 1; i < n; i++) {
            // 1. 这一步只乘左侧元素，不能包含当前位置。
            res[i] = res[i - 1] * nums[i - 1];
        }

        int postfix = 1;
        for (int i = n - 1; i >= 0; i--) {
            // 2. 先使用右侧乘积更新答案，再乘当前元素供下一轮使用。
            res[i] *= postfix;
            postfix *= nums[i];
        }
        return res;
    }
};
}

// 解法 2 · 独立前缀积与后缀积数组
// For each index, we need the product of all elements before it and all elements after it. Instead of recomputing the product repeatedly, we can pre-compute two helpful arrays: - Prefix product: `pref[i]` = product of all elements to the left of `i` - Suffix product: `suff[i]` = product of all elements to the right of `i` Then, the final answer for each index is simply: result[i] = pref[i] × suff[i] This works because: - The …
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
namespace method2 {
class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> res(n);
        vector<int> pref(n);
        vector<int> suff(n);

        pref[0] = 1;
        suff[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = nums[i - 1] * pref[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = nums[i + 1] * suff[i + 1];
        }
        for (int i = 0; i < n; i++) {
            res[i] = pref[i] * suff[i];
        }
        return res;
    }
};
}

// 解法 3 · 逐个排除下标并枚举乘积
// For each position in the array, we can compute the product of all other elements by multiplying every value except the one at the current index. This directly follows the problem statement and is the most straightforward approach: for each index, multiply all elements except itself. Although simple, this method is inefficient because it repeats a full pass through the array for every element.
// 时间: O(n ^ 2) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
namespace method3 {
class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> res(n);

        for (int i = 0; i < n; i++) {
            int prod = 1;
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    prod *= nums[j];
                }
            }
            res[i] = prod;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
