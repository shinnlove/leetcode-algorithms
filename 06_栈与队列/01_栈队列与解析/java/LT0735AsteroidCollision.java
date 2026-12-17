package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.LinkedList;
import java.util.ArrayDeque;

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
 * LeetCode 735 · 小行星碰撞 / Asteroid Collision · Medium
 * 配套笔记  ../LT_0735_栈与队列_小行星碰撞.md
 * 只有右行与后续左行相遇时才碰撞。
 * 手算样例 1（参数列表 → 参考结果）  [[5,10,-5]] → [5,10]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #110
 * https://leetcode.cn/problems/asteroid-collision/
 * 栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0735.Asteroid%20Collision/README.md
 */
public class LT0735AsteroidCollision {
    public int[] asteroidCollision(int[] asteroids) {
        return new Method1.Solution().asteroidCollision(asteroids);
    }

    /**
     * 解法 1 · 栈
     * 行星只在「右行遇到左行」时相撞，同向或相离都不会撞。 $n≤ 10^4$，模拟每一对碰撞需要按存活序列处理，栈正好保存仍向右、尚未被摧毁的行星。 正数不会与左侧相撞，直接入栈。负数则不断与栈顶的正数比质量：栈顶更小则爆炸并继续，相等则双方消失，栈顶更大则当前行星消失。 从左到右扫一遍，每个行星至多入栈出栈一次，时间 $O(n)$。 我们从左到右遍历每个小行星 $x$，由于每个小行星可能与之前的多个小行星发生碰撞，考虑用栈来存储。 - 对于当前小行星，如果 $x \gt 0$，那么它一定不会跟前面的小行星发生碰撞，我们可以直接将 $x$ 入栈。 - 否则，如果栈不为空并且栈顶元素大于 $0$，且栈顶元素小于 $-x$，那么栈顶元素对应的小行星会发生爆炸，我们循环将栈顶元素出栈，直到不满足条件。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 asteroids 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0735.Asteroid%20Collision/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] asteroidCollision(int[] asteroids) {
                // 行星只在「右行遇到左行」时相撞，同向或相离都不会撞。 n\le 10^4，模拟每一对碰撞需要按存活序列处理，栈正好保存仍向右、尚未被摧毁的行星。 正数不会与左侧相撞，直接入栈。负数则不断与栈顶的正数比质量：栈顶更小则爆炸并继续，相等则双方消失，栈顶更大则当前行星消失。 从左到右扫一遍，每个行星至多入栈出栈一次，时间 O(n)。
                Deque<Integer> stk = new ArrayDeque<>();
                for (int x : asteroids) {
                    // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x > 0) {
                        stk.offerLast(x);
                    } else {
                        while (!stk.isEmpty() && stk.peekLast() > 0 && stk.peekLast() < -x) {
                            stk.pollLast();
                        }
                        if (!stk.isEmpty() && stk.peekLast() == -x) {
                            stk.pollLast();
                        } else if (stk.isEmpty() || stk.peekLast() < 0) {
                            stk.offerLast(x);
                        }
                    }
                }
                return stk.stream().mapToInt(Integer::valueOf).toArray();
            }
        }
    }


    /**
     * 解法 2 · 单调栈
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_735.java
     */
    public static class Method2 {
        public static class Solution {
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> stack = new LinkedList<>();
            for (int i = 0; i < asteroids.length; i++) {
                if (!stack.isEmpty() && stack.peek() > 0 && asteroids[i] < 0) {
                    if (Math.abs(stack.peek()) < Math.abs(asteroids[i])) {
                        stack.pop();
                        stack.push(asteroids[i]);
                        collide(stack);
                    } else if (Math.abs(stack.peek()) == Math.abs(asteroids[i])) {
                        stack.pop();
                    }
                } else {
                    // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [5] → [10,5]。
                    stack.push(asteroids[i]);
                }
            }
            int[] result = new int[stack.size()];
            int i = stack.size();
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stack.isEmpty()) {
                result[--i] = stack.pop();
            }
            return result;
        }

        private void collide(Deque<Integer> stack) {
            do {
                Integer top = stack.pop();
                if (!stack.isEmpty() && stack.peek() * top < 0) {
                    if (stack.peek() < Math.abs(top)) {
                        stack.pop();
                        stack.push(top);
                    } else if (stack.peek() == Math.abs(top)) {
                        stack.pop();
                        break;
                    } else {
                        break;
                    }
                } else if (stack.isEmpty() || stack.peek() * top > 0) {
                    stack.push(top);
                    break;
                }
            } while (!stack.isEmpty());
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(735, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":735,\"name\":\"asteroidCollision\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,10,-5]],\"expected\":[5,10]},{\"inputs\":[[8,-8]],\"expected\":[]},{\"inputs\":[[10,2,-5]],\"expected\":[10]},{\"inputs\":[[3,5,-6,2,-1,4]],\"expected\":[-6,2,4]}]}";
}
