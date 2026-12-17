package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1381 · 设计一个支持增量操作的栈 / Design a Stack With Increment Operation · Medium
 * 配套笔记  ../LT_1381_数据结构设计_设计一个支持增量操作的栈.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #907
 * https://leetcode.cn/problems/design-a-stack-with-increment-operation/
 * 数组模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
 */
public class LT1381DesignAStackWithIncrementOperation {
    /**
     * 解法 1 · 数组模拟
     * $increment$ 要把栈底 $k$ 个元素都加 $val$。若每次扫描栈内，三种操作各 $10^3$ 次尚可，但可以做到 $O(1)$：差分数组 $add[i]$ 表示位置 $i$ 及以下应加的增量。增量记在第 $min(k,size)-1$ 位；弹出时把该位增量传给下一层并清零，使懒标记随出栈下沉。 我们可以用一个数组 $stk$ 来模拟栈，用一个整数 $i$ 表示下一个入栈的元素位置。另外，我们还需要一个数组 $add$ 来记录每个位置上的增量累加值。 调用 $push(x)$ 时，如果 $i \lt maxSize$，我们将 $x$ 放入 $stk[i]$ 中，并将 $i$ 加一。 调用 $pop()$ 时，如果 $i ≤ 0$，说明栈为空，返回 $-1$。否则我们将 $i$ 减一，答案为 $stk[i] + add[i]$，然后我们将 $add[i - 1]$ 加上 $add[i]$，并将 $add[i]$ 清零。最后返回答案。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 是栈的最大容量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
     */
    public static class Method1 {
        public static class CustomStack {
            private int[] stk;
            private int[] add;
            private int i;

            public CustomStack(int maxSize) {
                stk = new int[maxSize];
                add = new int[maxSize];
            }

            public void push(int x) {
                // increment 要把栈底 k 个元素都加 val。若每次扫描栈内，三种操作各 10^3 次尚可，但可以做到 O(1)：差分数组 add[i] 表示位置 i 及以下应加的增量。增量记在第 \min(k,size)-1 位；弹出时把该位增量传给下一层并清零，使懒标记随出栈下沉。
                // 1. 边界自测  令 i 恰好等于 stk.length，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i < stk.length) {
                    stk[i++] = x;
                }
            }

            public int pop() {
                if (i <= 0) {
                    return -1;
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 103 → 202 → 201。
                int ans = stk[--i] + add[i];
                if (i > 0) {
                    add[i - 1] += add[i];
                }
                add[i] = 0;
                return ans;
            }

            public void increment(int k, int val) {
                if (i > 0) {
                    add[Math.min(i, k) - 1] += val;
                }
            }
        }
    }


    /**
     * 解法 2 · 栈
     * 时间 Constructor: O(1) (C++/Python) ／ O(maxSize) (Java) push(x: int): O(1) pop(): O(1) increment(k: int, x: val): O(1)，空间 O(／push()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1381.%20Design%20a%20Stack%20With%20Increment%20Operation
     */
    public static class Method2 {
        public static class CustomStack {
          public CustomStack(int maxSize) {
            this.maxSize = maxSize;
          }

          public void push(int x) {
            if (stack.size() == maxSize)
              return;
            // 1. 样例 1 中，观察本行执行后 stack 的变化（节选）  [1] → [2,1] → [2,1] → [3,2,1]。
            stack.push(x);
            pendingIncrements.add(0);
          }

          public int pop() {
            if (stack.isEmpty())
              return -1;
            final int i = stack.size() - 1;
            final int pendingIncrement = pendingIncrements.get(i);
            pendingIncrements.remove(i);
            // 2. 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (i > 0)
              pendingIncrements.set(i - 1, pendingIncrements.get(i - 1) + pendingIncrement);
            return stack.pop() + pendingIncrement;
          }

          public void increment(int k, int val) {
            if (stack.isEmpty())
              return;
            final int i = Math.min(k - 1, stack.size() - 1);
            pendingIncrements.set(i, pendingIncrements.get(i) + val);
          }

          private int maxSize;
          private Deque<Integer> stack = new ArrayDeque<>();
          // pendingIncrements[i] := the pending increment for stack[0..i].
          private List<Integer> pendingIncrements = new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1381, new Class<?>[]{Method1.CustomStack.class, Method2.CustomStack.class}, CASES);
    }

    private static final String CASES = "{\"id\":1381,\"name\":\"CustomStack\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"CustomStack\",\"push\",\"push\",\"pop\",\"push\",\"push\",\"push\",\"increment\",\"increment\",\"pop\",\"pop\",\"pop\",\"pop\"],[[3],[1],[2],[],[2],[3],[4],[5,100],[2,100],[],[],[],[]]],\"expected\":[null,null,null,2,null,null,null,null,null,103,202,201,-1]}]}";
}
