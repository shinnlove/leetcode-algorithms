package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 989 · 数组形式的整数加法 / Add to Array-Form of Integer · Easy
 * 配套笔记  ../LT_0989_数学与数论_数组形式的整数加法.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,0,0],34] → [1,2,3,4]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #829
 * https://leetcode.cn/problems/add-to-array-form-of-integer/
 * 模拟、Without Reverse()
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
 */
public class LT0989AddToArrayFormOfInteger {
    public List<Integer> addToArrayForm(int[] num, int k) {
        return new Method1.Solution().addToArrayForm(num, k);
    }

    public int[] addToArrayFormV2(int[] num, int k) {
        return new Method2.Solution().addToArrayForm(num, k);
    }

    /**
     * 解法 1 · 模拟
     * 数组表示的整数加上 $k$，需处理进位。从最低位起把 $k$ 加到当前位，用除法留下进位继续，直到数组与 $k$ 都耗尽。结果先低后高，最后反转。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示 num 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> addToArrayForm(int[] num, int k) {
                List<Integer> ans = new ArrayList<>();
                for (int i = num.length - 1; i >= 0 || k > 0; --i) {
                    k += (i >= 0 ? num[i] : 0);
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [4] → [4,3] → [4,3,2] → [4,3,2,1]。
                    ans.add(k % 10);
                    k /= 10;
                }
                Collections.reverse(ans);
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Without Reverse()
     * We can avoid the explicit reverse operation by inserting digits at the front of our result as we compute them. Using a deque (double-ended queue) or linked list allows O(1) insertion at the front. The logic remains the same: process from right to left, compute each digit with the carry, and build the result. The difference is just in how we construct the output to avoid a final reversal step.
     * 时间: O(max(n, m)) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] addToArrayForm(int[] num, int k) {
                LinkedList<Integer> result = new LinkedList<>();
                int carry = 0, i = num.length - 1;

                while (i >= 0 || k > 0 || carry > 0) {
                    // 样例 1 中，观察本行执行后 digit 的变化（节选）  4 → 3 → 0 → 0。
                    int digit = k % 10;
                    int sum = carry + (i >= 0 ? num[i] : 0) + digit;

                    result.addFirst(sum % 10);
                    carry = sum / 10;

                    k /= 10;
                    i--;
                }

                return result.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(989, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":989,\"name\":\"addToArrayForm\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,0,0],34],\"expected\":[1,2,3,4]},{\"inputs\":[[2,7,4],181],\"expected\":[4,5,5]},{\"inputs\":[[2,1,5],806],\"expected\":[1,0,2,1]}]}";
}
