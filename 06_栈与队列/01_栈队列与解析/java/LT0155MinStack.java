package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 155 · 最小栈 / Min Stack · Medium
 * 配套笔记  ../LT_0155_栈与队列_最小栈.md
 * 主栈之外保存每个状态的最小值。
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #96
 * https://leetcode.cn/problems/min-stack/
 * 主栈与同步最小值栈、单栈保存旧最小值哨兵、单栈记录相对最小值的 64 位差值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
 * 本版依据题面独立实现
 */
public class LT0155MinStack {
    /**
     * 解法 1 · 主栈与同步最小值栈
     * 栈的 $getMin$ 要与 $push/pop$ 一样 $O(1)$。每次扫描栈底是线性的，调用可达 $3× 10^4$。最小值只在入栈更小元素或弹出当前最小时变化，因此再维护一个同步的最小栈：每次压入 $min(x, \text{当前最小})$，弹出时两栈一起弹。 我们用两个栈来实现，其中 `stk1` 用来存储数据，`stk2` 用来存储当前栈中的最小值。初始时，`stk2` 中存储一个极大值。 - 当我们向栈中压入一个元素 $x$ 时，我们将 $x$ 压入 `stk1`，并将 `min(x, stk2[-1])` 压入 `stk2`。 - 当我们从栈中弹出一个元素时，我们将 `stk1` 和 `stk2` 的栈顶元素都弹出。 - 当我们要获取当前栈中的栈顶元素时，我们只需要返回 `stk1` 的栈顶元素即可。 - 当我们要获取当前栈中的最小值时，我们只需要返回 `stk2` 的栈顶元素即可。
     * 每个操作的时间复杂度为 O(1)。整体的空间复杂度为 O(n)，其中 n 为栈中元素的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
     */
    public static class Method1 {
        public static class MinStack {
            private Deque<Integer> stk1 = new ArrayDeque<>();
            private Deque<Integer> stk2 = new ArrayDeque<>();

            public MinStack() {
                stk2.push(Integer.MAX_VALUE);
            }

            public void push(int val) {
                // 栈的 getMin 要与 push/pop 一样 O(1)。每次扫描栈底是线性的，调用可达 3\times 10^4。最小值只在入栈更小元素或弹出当前最小时变化，因此再维护一个同步的最小栈：每次压入 \min(x, 当前最小)，弹出时两栈一起弹。
                stk1.push(val);
                // 样例 1 中，观察本行执行后 stk2 的变化（节选）  [-2,2147483647] → [-2,-2,2147483647] → [-3,-2,-2,2147483647]。
                stk2.push(Math.min(val, stk2.peek()));
            }

            public void pop() {
                stk1.pop();
                stk2.pop();
            }

            public int top() {
                return stk1.peek();
            }

            public int getMin() {
                return stk2.peek();
            }
        }
    }

    /**
     * 解法 2 · 单栈保存旧最小值哨兵
     * 当新元素不大于当前最小值时，先压入旧最小值，再压新元素。弹出当前最小值时，随后弹出的哨兵恢复旧最小值。相等时也要记录，才能正确处理重复最小值。
     * 四个操作均 O(1)，栈占 O(n)，每次 push 最多写两个值。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class MinStack {
            private final Deque<Long> stack=new ArrayDeque<>();private long low=Long.MAX_VALUE;
            public void push(int val){if(val<=low){stack.push(low);low=val;}stack.push((long)val);}
            public void pop(){if(stack.pop()==low)low=stack.pop();}
            public int top(){return stack.peek().intValue();}
            public int getMin(){return (int)low;}
        }
    }

    /**
     * 解法 3 · 单栈记录相对最小值的 64 位差值
     * 压入 d=x−旧最小值。d<0 表示 x 刷新最小值；弹出时用 当前最小值−d 还原。32 位极值相减可能溢出，Java/C++ 在相减前先提升为 64 位。
     * 每个操作 O(1)，每个元素一个差值，共 O(n) 空间。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class MinStack {
            private final Deque<Long> diff=new ArrayDeque<>();private long low;
            public void push(int val){if(diff.isEmpty())low=val;long d=(long)val-low;diff.push(d);if(d<0)low=val;}
            public void pop(){long d=diff.pop();if(d<0)low-=d;}
            public int top(){return (int)(low+Math.max(0L,diff.peek()));}
            public int getMin(){return (int)low;}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(155, new Class<?>[]{Method1.MinStack.class, Method2.MinStack.class, Method3.MinStack.class}, CASES);
    }

    private static final String CASES = "{\"id\":155,\"name\":\"MinStack\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MinStack\",\"push\",\"push\",\"push\",\"getMin\",\"pop\",\"top\",\"getMin\"],[[],[-2],[0],[-3],[],[],[],[]]],\"expected\":[null,null,null,null,-3,null,0,-2]}]}";
}
