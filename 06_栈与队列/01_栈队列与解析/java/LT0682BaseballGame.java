package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 682 · 棒球比赛 / Baseball Game · Easy
 * 配套笔记  ../LT_0682_栈与队列_棒球比赛.md
 * 栈保存有效回合得分。
 * 手算样例 1（参数列表 → 参考结果）  [["5","2","C","D","+"]] → 30
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #482
 * https://leetcode.cn/problems/baseball-game/
 * 栈 + 模拟、栈 - I、栈 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0682.Baseball%20Game/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
 */
public class LT0682BaseballGame {
    public int calPoints(String[] operations) {
        return new Method1.Solution().calPoints(operations);
    }

    public int calPointsV2(String[] operations) {
        return new Method2.Solution().calPoints(operations);
    }

    public int calPointsV3(String[] ops) {
        return new Method3.Solution().calPoints(ops);
    }

    /**
     * 解法 1 · 栈 + 模拟
     * 操作依赖「上一分」「上两分」或撤销，顺序扫描时必须能取到最近记录。 栈保存每回合得分：`+` 取栈顶两项之和，`D` 翻倍栈顶，`C` 弹出，数字入栈。最后求和。 我们可以使用栈来模拟这个过程。 遍历 $operations$，对于每个操作： - 如果是 `+`，则将栈顶两个元素相加，然后将结果入栈； - 如果是 `D`，则将栈顶元素的值乘以 2，然后将结果入栈； - 如果是 `C`，则将栈顶元素出栈； - 如果是数字，将数字入栈。 最后，将栈中的所有元素求和即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 operations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0682.Baseball%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calPoints(String[] operations) {
                Deque<Integer> stk = new ArrayDeque<>();
                for (String op : operations) {
                    if ("+".equals(op)) {
                        int a = stk.pop();
                        int b = stk.peek();
                        stk.push(a);
                        stk.push(a + b);
                    } else if ("D".equals(op)) {
                        stk.push(stk.peek() << 1);
                    } else if ("C".equals(op)) {
                        stk.pop();
                    } else {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [5] → [2,5]。
                        stk.push(Integer.valueOf(op));
                    }
                }
                return stk.stream().mapToInt(Integer::intValue).sum();
            }
        }
    }

    /**
     * 解法 2 · 栈 - I
     * A stack is perfect for this problem because each operation depends on the most recent scores. When we see `+`, we need the last two scores. When we see `D`, we need the last score. When we see `C`, we need to remove the last score. A stack gives us efficient access to these recent elements.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
     */
    public static class Method2 {
        public static class Solution {
            public int calPoints(String[] operations) {
                Stack<Integer> stack = new Stack<>();
                for (String op : operations) {
                    if (op.equals("+")) {
                        int top = stack.pop();
                        int newTop = top + stack.peek();
                        stack.push(top);
                        stack.push(newTop);
                    } else if (op.equals("D")) {
                        stack.push(2 * stack.peek());
                    } else if (op.equals("C")) {
                        stack.pop();
                    } else {
                        // 样例 1 中，观察本行执行后 stack 的变化（节选）  [5] → [5,2]。
                        stack.push(Integer.parseInt(op));
                    }
                }
                int sum = 0;
                for (int score : stack) {
                    sum += score;
                }
                return sum;
            }
        }
    }

    /**
     * 解法 3 · 栈 - II
     * This approach is similar to the first one, but we maintain a running total as we process operations instead of computing the sum at the end. Whenever we add a score, we add it to our result. When we remove a score with `C`, we subtract it. This gives us the same answer but avoids a final pass through the stack.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
     */
    public static class Method3 {
        public static class Solution {
            public int calPoints(String[] ops) {
                int res = 0;
                Stack<Integer> stack = new Stack<>();
                for (String op : ops) {
                    if (op.equals("+")) {
                        int top = stack.pop();
                        int newTop = top + stack.peek();
                        stack.push(top);
                        stack.push(newTop);
                        res += newTop;
                    } else if (op.equals("D")) {
                        stack.push(2 * stack.peek());
                        res += stack.peek();
                    } else if (op.equals("C")) {
                        res -= stack.pop();
                    } else {
                        // 样例 1 中，观察本行执行后 stack 的变化（节选）  [5] → [5,2]。
                        stack.push(Integer.parseInt(op));
                        res += stack.peek();
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(682, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":682,\"name\":\"calPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"5\",\"2\",\"C\",\"D\",\"+\"]],\"expected\":30},{\"inputs\":[[\"5\",\"-2\",\"4\",\"C\",\"D\",\"9\",\"+\",\"+\"]],\"expected\":27},{\"inputs\":[[\"1\",\"C\"]],\"expected\":0}]}";
}
