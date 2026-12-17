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
 * LeetCode 901 · 股票价格跨度 / Online Stock Span · Medium
 * 配套笔记  ../LT_0901_栈与队列_股票价格跨度.md
 * 在线输出连续不超过当前价格的跨度。
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #166
 * https://leetcode.cn/problems/online-stock-span/
 * 单调栈、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0901.Online%20Stock%20Span/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/online-stock-span.md
 */
public class LT0901OnlineStockSpan {
    /**
     * 解法 1 · 单调栈
     * 每次查询若从当日向前扫描，直到遇到更大价格，则调用次数较多时合计为平方级。已经被更早价格覆盖的连续段不必重算：若栈顶价格不超过当日 $price$，其跨度可以并入当日。 为此维护价格从栈底到栈顶单调递减的栈，元素为 $(price, cnt)$。弹出并累加后入栈，每个价格至多进出一次，单次查询均摊常数。 根据题目描述，我们可以知道，对于当日价格 $price$，从这个价格开始往前找，找到第一个比这个价格大的价格，这两个价格的下标差 $cnt$ 就是当日价格的跨度。 这实际上是经典的单调栈模型，找出左侧第一个比当前元素大的元素。 我们维护一个从栈底到栈顶价格单调递减的栈，栈中每个元素存放的是 $(price, cnt)$ 数据对，其中 $price$ 表示价格，而 $cnt$ 表示当前价格的跨度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是调用 `next(price)` 的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0901.Online%20Stock%20Span/README.md
     */
    public static class Method1 {
        public static class StockSpanner {
            private Deque<int[]> stk = new ArrayDeque<>();

            public StockSpanner() {
            }

            public int next(int price) {
                // 每次查询若从当日向前扫描，直到遇到更大价格，则调用次数较多时合计为平方级。已经被更早价格覆盖的连续段不必重算：若栈顶价格不超过当日 price，其跨度可以并入当日。 为此维护价格从栈底到栈顶单调递减的栈，元素为 (price, cnt)。弹出并累加后入栈，每个价格至多进出一次，单次查询均摊常数。
                int cnt = 1;
                // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while (!stk.isEmpty() && stk.peek()[0] <= price) {
                    cnt += stk.pop()[1];
                }
                stk.push(new int[] {price, cnt});
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The stock span is the number of consecutive days (including today) where the price was less than or equal to today's price. The simplest approach is to store all prices and, for each new price, look backward through the history counting days until we find a higher price.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/online-stock-span.md
     */
    public static class Method2 {
        public static class StockSpanner {
            private List<Integer> arr;

            public StockSpanner() {
                arr = new ArrayList<>();
            }

            public int next(int price) {
                // 样例 1 中，观察本行执行后 arr 的变化（节选）  [100] → [100,80] → [100,80,60] → [100,80,60,70]。
                arr.add(price);
                int i = arr.size() - 2;
                while (i >= 0 && arr.get(i) <= price) {
                    i--;
                }
                return arr.size() - i - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(901, new Class<?>[]{Method1.StockSpanner.class, Method2.StockSpanner.class}, CASES);
    }

    private static final String CASES = "{\"id\":901,\"name\":\"StockSpanner\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"StockSpanner\",\"next\",\"next\",\"next\",\"next\",\"next\",\"next\",\"next\"],[[],[100],[80],[60],[70],[60],[75],[85]]],\"expected\":[null,1,1,1,2,1,4,6]}]}";
}
