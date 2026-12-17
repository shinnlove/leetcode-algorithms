package com.shinnlove.springall.algorithm.leetcode.design_14.stream;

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
 * LeetCode 346 · 数据流中的移动平均值 / Moving Average from Data Stream · Easy
 * 配套笔记  ../LT_0346_数据结构设计_数据流中的移动平均值.md
 * 固定容量队列与滚动和求均值。
 * 手算样例 1（参数列表 → 参考结果）  [["MovingAverage","next","next","next","next"],[[3],[1],[10],[3],[5]]] → [null,1.0,5.5,4.66667,6.0]
 * 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #474
 * https://leetcode.cn/problems/moving-average-from-data-stream/
 * 循环数组、队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0346.Moving%20Average%20from%20Data%20Stream/README.md
 */
public class LT0346MovingAverageFromDataStream {
    /**
     * 解法 1 · 循环数组
     * 数据流上固定窗口的平均值。每次重算窗口和为 $O(size)$。维护和即可 $O(1)$ 更新。 循环数组记下窗口，下标 $cnt\bmod size$ 覆盖最旧值：和先减旧加新。平均值为 $s/min(cnt,size)$。 我们定义一个变量 $s$，用于计算当前最后 $size$ 个元素的和，用一个变量 $cnt$ 记录当前元素的总数。另外，我们用一个长度为 $size$ 的数组 $data$ 记录每个位置的元素对应的值。 调用 $next$ 函数时，我们先计算出 $val$ 要存放的下标 $i$，然后我们更新元素和 $s$，并且将下标 $i$ 处的值设置为 $val$，同时将元素的个数加一。最后，我们返回 $\frac{s}{min(cnt, size)}$ 的值即可。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 是题目给定的整数 size。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0346.Moving%20Average%20from%20Data%20Stream/README.md
     */
    public static class Method1 {
        public static class MovingAverage {
            private int s;
            private int cnt;
            private int[] data;

            public MovingAverage(int size) {
                data = new int[size];
            }

            public double next(int val) {
                int i = cnt % data.length;
                // 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 11 → 14 → 18。
                s += val - data[i];
                data[i] = val;
                ++cnt;
                return s * 1.0 / Math.min(cnt, data.length);
            }
        }
    }

    /**
     * 解法 2 · 队列
     * 循环数组需手写取模。队列保存窗口：满则弹出队首并减和，再入队新值。语义相同，实现更直观。 我们可以使用一个队列 $q$ 来存储最后 $size$ 个元素，同时用一个变量 $s$ 来记录这 $size$ 个元素的和。 在调用 $next$ 函数时，我们首先判断队列 $q$ 的长度是否等于 $size$，如果等于 $size$，则将队列 $q$ 的头部元素出队，并且更新 $s$ 的值。然后将 $val$ 入队，并且更新 $s$ 的值。最后返回 $\frac{s}{len(q)}$ 的值即可。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 是题目给定的整数 size。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0346.Moving%20Average%20from%20Data%20Stream/README.md
     */
    public static class Method2 {
        public static class MovingAverage {
            private Deque<Integer> q = new ArrayDeque<>();
            private int n;
            private int s;

            public MovingAverage(int size) {
                n = size;
            }

            public double next(int val) {
                if (q.size() == n) {
                    s -= q.pollFirst();
                }
                // 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,10] → [1,10,3] → [10,3,5]。
                q.offer(val);
                s += val;
                return s * 1.0 / q.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(346, new Class<?>[]{Method1.MovingAverage.class, Method2.MovingAverage.class}, CASES);
    }

    private static final String CASES = "{\"id\":346,\"name\":\"next\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MovingAverage\",\"next\",\"next\",\"next\",\"next\"],[[3],[1],[10],[3],[5]]],\"expected\":[null,1.0,5.5,4.66667,6.0]}]}";
}
