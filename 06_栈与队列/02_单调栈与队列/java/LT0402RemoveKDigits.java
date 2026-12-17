package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 402 · 移掉 K 位数字 / Remove K Digits · Medium
 * 配套笔记  ../LT_0402_栈与队列_移掉_K_位数字.md
 * 删 K 位时尽量弹出前面的较大数字。
 * 手算样例 1（参数列表 → 参考结果）  ["1432219",3] → "1219"
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #215
 * https://leetcode.cn/problems/remove-k-digits/
 * 贪心算法、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0402.Remove%20K%20Digits/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
 */
public class LT0402RemoveKDigits {
    public String removeKdigits(String num, int k) {
        return new Method1.Solution().removeKdigits(num, k);
    }

    public String removeKdigitsV2(String num, int k) {
        return new Method2.Solution().removeKdigits(num, k);
    }

    public String removeKdigitsV3(String num, int k) {
        return new Method3.Solution().removeKdigits(num, k);
    }

    /**
     * 解法 1 · 贪心算法
     * 删除 $k$ 位后希望剩下的数字最小。相同位数的大小由最高不同位决定，因此应从高位起尽量丢掉左侧偏大的数字。 从左到右维护单调不降栈：当前位更小则弹出栈顶，相当于删掉更高位的大数，并消耗一次删除额度。删满 $k$ 位后截取剩余长度，再去掉前导零。 扫描必须自左向右：只有先删掉左侧较大数字，右侧较小数字才能进入更高位。 前置知识：两个相同位数的数字大小关系取决于第一个不同位的数的大小。 基本的思路如下： - 从左到右遍历数组元素； - 对于遍历到的当前元素，选择保留； - 但可以选择性丢弃前面的相邻元素，丢弃与否取决于当前元素和前面相邻元素的大小； - 根据前置知识可知当当前元素小于前面相邻元素时可以移除前面相邻的元素。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0402.Remove%20K%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeKdigits(String num, int k) {
                // 删除 k 位后希望剩下的数字最小。相同位数的大小由最高不同位决定，因此应从高位起尽量丢掉左侧偏大的数字。 从左到右维护单调不降栈：当前位更小则弹出栈顶，相当于删掉更高位的大数，并消耗一次删除额度。删满 k 位后截取剩余长度，再去掉前导零。 扫描必须自左向右：只有先删掉左侧较大数字，右侧较小数字才能进入更高位。
                StringBuilder stk = new StringBuilder();
                for (char c : num.toCharArray()) {
                    while (k > 0 && stk.length() > 0 && stk.charAt(stk.length() - 1) > c) {
                        stk.deleteCharAt(stk.length() - 1);
                        --k;
                    }
                    stk.append(c);
                }
                for (; k > 0; --k) {
                    stk.deleteCharAt(stk.length() - 1);
                }
                int i = 0;
                for (; i < stk.length() && stk.charAt(i) == '0'; ++i) {
                }
                String ans = stk.substring(i);
                return "".equals(ans) ? "0" : ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Instead of using a separate stack, we can simulate stack behavior in place using two pointers. The left pointer `l` represents the top of our virtual stack, while the right pointer `r` scans through the input. When we see a smaller digit, we backtrack `l` to remove larger digits, then place the current digit. This achieves the same greedy logic with better space efficiency.
     * 时间: O(n) 空间: O(1) or O(n) depending on the language.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeKdigits(String num, int k) {
                char[] numArray = num.toCharArray();
                int l = 0;

                for (int r = 0; r < numArray.length; r++) {
                    while (l > 0 && k > 0 && numArray[l - 1] > numArray[r]) {
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 1 → 2。
                        l--;
                        k--;
                    }
                    numArray[l++] = numArray[r];
                }

                l -= k;
                int i = 0;
                while (i < l && numArray[i] == '0') {
                    i++;
                }
                String res = new String(numArray, i, l - i);
                return res.isEmpty() ? "0" : res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * To make the smallest possible number, we want smaller digits to appear earlier. If a digit is followed by a smaller digit, removing the larger one produces a smaller result. We repeatedly find the first position where a digit is greater than its successor and remove it. After `k` removals, we strip leading zeros and return the result.
     * 时间: O(n * k) 空间: O(1) or O(n) depending on the language.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
     */
    public static class Method3 {
        public static class Solution {
            public String removeKdigits(String num, int k) {
                StringBuilder sb = new StringBuilder(num);
                // 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (k > 0) {
                    int i = 1;
                    while (i < sb.length() && sb.charAt(i) >= sb.charAt(i - 1)) {
                        i++;
                    }
                    sb.deleteCharAt(i - 1);
                    k--;
                }

                int i = 0;
                while (i < sb.length() && sb.charAt(i) == '0') {
                    i++;
                }

                sb = new StringBuilder(sb.substring(i));
                return sb.length() == 0 ? "0" : sb.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(402, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":402,\"name\":\"removeKdigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1432219\",3],\"expected\":\"1219\"},{\"inputs\":[\"10200\",1],\"expected\":\"200\"},{\"inputs\":[\"10\",2],\"expected\":\"0\"}]}";
}
