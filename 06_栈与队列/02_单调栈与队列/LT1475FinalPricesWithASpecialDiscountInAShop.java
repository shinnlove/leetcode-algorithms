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
 * LeetCode 1475 · 商品折扣后的最终价格 / Final Prices With a Special Discount in a Shop · Easy
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #587
 * https://leetcode.cn/problems/final-prices-with-a-special-discount-in-a-shop/
 * 单调栈、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1475.Final%20Prices%20With%20a%20Special%20Discount%20in%20a%20Shop/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/28/a/1475.md
 */
public class LT1475FinalPricesWithASpecialDiscountInAShop {
    public int[] finalPrices(int[] prices) {
        return new Method1.Solution().finalPrices(prices);
    }

    public int[] finalPricesV2(int[] prices) {
        return new Method2.Solution().finalPrices(prices);
    }

    /**
     * 解法 1 · 单调栈
     * 折扣是右侧第一个不超过当前价格的值。 $n≤ 500$ 可双重循环，单调栈可在线性时间内找「下一个更小或相等」。从右往左维护递增栈，栈顶即折扣，就地改写。 题目实际上是求每个元素右侧第一个比它小的元素，可以使用单调栈来解决。 我们逆序遍历数组 $prices$，利用单调栈找出左侧最近一个比当前元素小的元素，然后计算折扣。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 prices 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1475.Final%20Prices%20With%20a%20Special%20Discount%20in%20a%20Shop/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] finalPrices(int[] prices) {
                int n = prices.length;
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = n - 1; i >= 0; --i) {
                    int x = prices[i];
                    while (!stk.isEmpty() && stk.peek() > x) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        prices[i] -= stk.peek();
                    }
                    stk.push(x);
                }
                return prices;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 本题要求的是在 $i$ 右边最近的 $≤ prices[i]$ 的数，这是单调栈的标准应用，原理请看 单调栈【基础算法精讲 26】。 栈中记录折扣值。
     * 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/28/a/1475.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] finalPrices(int[] prices) {
                int n = prices.length;
                int[] ans = new int[n];
                Deque<Integer> st = new ArrayDeque<>();
                st.push(0); // 哨兵，作为没有折扣时的栈顶值
                for (int i = n - 1; i >= 0; i--) {
                    int p = prices[i];
                    while (st.peek() > p) {
                        st.pop(); // p 比栈顶小，比栈顶更能成为左侧元素的折扣值
                    }
                    // 循环结束后，栈顶的价格 <= p，作为折扣值
                    ans[i] = p - st.peek();
                    st.push(p);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1475, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1475,\"name\":\"finalPrices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,4,6,2,3]],\"expected\":[4,2,4,2,3]},{\"inputs\":[[1,2,3,4,5]],\"expected\":[1,2,3,4,5]},{\"inputs\":[[10,1,1,6]],\"expected\":[9,0,1,6]}]}";
}
