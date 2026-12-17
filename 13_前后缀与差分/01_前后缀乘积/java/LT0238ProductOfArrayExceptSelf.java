package com.shinnlove.springall.algorithm.leetcode.prefix_13.products;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 238 · 除了自身以外数组的乘积 / Product of Array Except Self · Medium
 * 配套笔记  ../LT_0238_前后缀与差分_除了自身以外数组的乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [24,12,8,6]
 * 自测  [2,0,3] 应得到 [0,6,0]。每格只乘严格位于它左右两侧的元素，空侧的乘积为 1。
 * 13_前后缀与差分 / 01_前后缀乘积 · 全局 #19
 * https://leetcode.cn/problems/product-of-array-except-self/
 * 结果数组存前缀积，逆向累乘后缀、独立前缀积与后缀积数组、逐个排除下标并枚举乘积
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
 */
public class LT0238ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        return new Method1.Solution().productExceptSelf(nums);
    }

    public int[] productExceptSelfV2(int[] nums) {
        return new Method2.Solution().productExceptSelf(nums);
    }

    public int[] productExceptSelfV3(int[] nums) {
        return new Method3.Solution().productExceptSelf(nums);
    }

    /**
     * 解法 1 · 结果数组存前缀积，逆向累乘后缀
     * We can compute the product of all elements except the current one without using extra prefix and suffix arrays. Instead, we reuse the result array and build the answer in two simple passes: - In the first pass, we fill `res[i]` with the product of all elements to the left of `i` (prefix product). - In the second pass, we multiply each `res[i]` with the product of all elements to the right of `i` (`postfix` product).
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] productExceptSelf(int[] nums) {
                int n = nums.length;
                int[] res = new int[n];

                // 1. 第一个元素左侧为空，空乘积是 1。
                res[0] = 1;
                for (int i = 1; i < n; i++) {
                    // 2. 这一步只乘左侧元素，不能包含当前位置。
                    res[i] = res[i - 1] * nums[i - 1];
                }

                int postfix = 1;
                for (int i = n - 1; i >= 0; i--) {
                    // 3. 先使用右侧乘积更新答案，再乘当前元素供下一轮使用。
                    res[i] *= postfix;
                    postfix *= nums[i];
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 独立前缀积与后缀积数组
     * For each index, we need the product of all elements before it and all elements after it. Instead of recomputing the product repeatedly, we can pre-compute two helpful arrays: - Prefix product: `pref[i]` = product of all elements to the left of `i` - Suffix product: `suff[i]` = product of all elements to the right of `i` Then, the final answer for each index is simply: result[i] = pref[i] × suff[i] This works because: - The …
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] productExceptSelf(int[] nums) {
                int n = nums.length;
                int[] res = new int[n];
                int[] pref = new int[n];
                int[] suff = new int[n];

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
        }
    }

    /**
     * 解法 3 · 逐个排除下标并枚举乘积
     * For each position in the array, we can compute the product of all other elements by multiplying every value except the one at the current index. This directly follows the problem statement and is the most straightforward approach: for each index, multiply all elements except itself. Although simple, this method is inefficient because it repeats a full pass through the array for every element.
     * 时间: O(n ^ 2) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] productExceptSelf(int[] nums) {
                int n = nums.length;
                int[] res = new int[n];

                for (int i = 0; i < n; i++) {
                    int prod = 1;
                    for (int j = 0; j < n; j++) {
                        if (i != j) {
                            // 样例 1 中，观察本行执行后 prod 的变化（节选）  2 → 6 → 24 → 1。
                            prod *= nums[j];
                        }
                    }
                    res[i] = prod;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(238, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":238,\"name\":\"productExceptSelf\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":[24,12,8,6]},{\"inputs\":[[-1,1,0,-3,3]],\"expected\":[0,0,9,0,0]},{\"inputs\":[[5,-5,-5]],\"expected\":[25,-25,-25]},{\"inputs\":[[-5,-1,3]],\"expected\":[-3,-15,5]},{\"inputs\":[[5,-3,2]],\"expected\":[-6,10,-15]},{\"inputs\":[[0,0,-1,-5]],\"expected\":[0,0,0,0]},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":[36,-36,36,27,-108]},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":[60,-60,300,75,-100,300]},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":[0,0,0,0,-36]},{\"inputs\":[[-1]],\"expected\":[1]},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":[-300,300,-300,-1500,-500,-375]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":[0,0,0,0,0,0,0,0,0]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":[0,0,0,0,0,0,1200,0,0]},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":[0,0,0,-384,0,0,0]},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":[0,0,0,0,0,-720,0]},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":[600,600,360,900,900,-360,-900]},{\"inputs\":[[-3,5]],\"expected\":[5,-3]},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":[-10,-50,25,-10,50,50]},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":[600,120,120,300,-150,600,-200]},{\"inputs\":[[1,4,5,5]],\"expected\":[100,25,20,20]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":[0,0,0,0,1536,0,0,0,0]},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":[-96,-32,-24,-24,96,-48]},{\"inputs\":[[4,0,0,3]],\"expected\":[0,0,0,0]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":[0,0,0,0,216,0,0,0,0]},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":[-96,48,64,-96,192,48]},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":[0,-120,0,0,0,0,0]},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":[500,-375,300,-300,300]},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":[-240,-60,-60,-48,80]},{\"inputs\":[[-3,1,1,0]],\"expected\":[0,0,0,-3]},{\"inputs\":[[4,0]],\"expected\":[0,4]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":[0,0,0,0,0,0,0,0,0]},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":[-2500,1500,-1500,-1500,-1875,1500]},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":[-16,32,64,-32,16]},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":[0,0,-180,0,0,0,0]}]}";
}
