package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Stack;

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
 * LeetCode 946 · 验证栈序列 / Validate Stack Sequences · Medium
 * 配套笔记  ../LT_0946_栈与队列_验证栈序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[4,5,3,2,1]] → true
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #725
 * https://leetcode.cn/problems/validate-stack-sequences/
 * 栈模拟、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
 */
public class LT0946ValidateStackSequences {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        return new Method1.Solution().validateStackSequences(pushed, popped);
    }

    public boolean validateStackSequencesV2(int[] pushed, int[] popped) {
        return new Method2.Solution().validateStackSequences(pushed, popped);
    }

    /**
     * 解法 1 · 栈模拟
     * 判断 $popped$ 是否为某次入栈顺序下的合法出栈。元素互不相同，按 $pushed$ 入栈，栈顶与下一个应出元素相等就弹出。能弹出全部则序列合法。 我们遍历 $pushed$ 数组，对于当前遍历到的元素 $x$，我们将其压入栈 $stk$ 中，然后判断栈顶元素是否和 $popped$ 数组中下一个要弹出的元素相等，如果相等，我们就将栈顶元素弹出并将 $popped$ 数组中下一个要弹出的元素的索引 $i$ 加一。最后，如果要弹出的元素都能按照 $popped$ 数组的顺序弹出，返回 $true$，否则返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 pushed 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean validateStackSequences(int[] pushed, int[] popped) {
                // 判断 popped 是否为某次入栈顺序下的合法出栈。元素互不相同，按 pushed 入栈，栈顶与下一个应出元素相等就弹出。能弹出全部则序列合法。
                Deque<Integer> stk = new ArrayDeque<>();
                int i = 0;
                for (int x : pushed) {
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [1] → [2,1] → [3,2,1] → [4,3,2,1]。
                    stk.push(x);
                    while (!stk.isEmpty() && stk.peek() == popped[i]) {
                        stk.pop();
                        ++i;
                    }
                }
                return i == popped.length;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Instead of using a separate stack, we can reuse the `pushed` array itself as the stack. The left portion of the array acts as our stack, eliminating the need for extra space. This works because as we process elements, we overwrite positions that are no longer needed.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean validateStackSequences(int[] pushed, int[] popped) {
                int l = 0, r = 0;
                for (int num : pushed) {
                    pushed[l++] = num;
                    while (l > 0 && pushed[l - 1] == popped[r]) {
                        // 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2 → 3 → 4。
                        r++;
                        l--;
                    }
                }
                return l == 0;
            }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 与首解相比，省去双端队列。 完整实现位于本题的 Java 文件。返回处 `return stack.isEmpty()` 给出了这一版最终取值的位置。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_946.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean validateStackSequences(int[] pushed, int[] popped) {
            if (pushed == null || popped == null || pushed.length == 0 || popped.length == 0) {
                return true;
            }
            Stack<Integer> stack = new Stack<>();
            stack.push(pushed[0]);
            int i = 1;
            int j = 0;
            // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stack.isEmpty() || j < popped.length) {
                if (j < popped.length && !stack.isEmpty() && stack.peek() == popped[j]) {
                    stack.pop();
                    j++;
                } else {
                    if (i < pushed.length) {
                        // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [1,2] → [1,2,3] → [1,2,3,4] → [1,2,3,5]。
                        stack.push(pushed[i++]);
                    } else {
                        return stack.isEmpty();
                    }
                }
            }
            return stack.isEmpty();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(946, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":946,\"name\":\"validateStackSequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],[4,5,3,2,1]],\"expected\":true},{\"inputs\":[[1,2,3,4,5],[4,3,5,1,2]],\"expected\":false}]}";
}
