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
 * LeetCode 1352 · 最后 K 个数的乘积 / Product of the Last K Numbers · Medium
 * 配套笔记  ../LT_1352_数据结构设计_最后_K_个数的乘积.md
 * 前缀乘积遇零重置，查询区间跨零则结果为零。
 * 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #431
 * https://leetcode.cn/problems/product-of-the-last-k-numbers/
 * 前缀积、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
 */
public class LT1352ProductOfTheLastKNumbers {
    /**
     * 解法 1 · 前缀积
     * 动态追加数字并查询末尾 $k$ 个的积。每次重乘是 $O(k)$，调用可达 $4 × 10^4$。前缀积使区间积变成两次取值相除。遇到 $0$ 时其后任何含该 $0$ 的积都是 $0$，因此把前缀重置为 $[1]$，查询时若长度不足 $k$ 则说明窗口里有 $0$。 我们初始化一个数组 $s$，其中 $s[i]$ 表示前 $i$ 个数字的乘积。 当调用 `add(num)` 时，我们判断 `num` 是否为 $0$，若是，则将 $s$ 置为 `[1]`，否则将 $s$ 的最后一个元素乘以 `num`，并将结果添加到 $s$ 的末尾。 当调用 `getProduct(k)` 时，此时判断 $s$ 的长度是否小于等于 $k$，若是，则返回 $0$，否则返回 $s$ 的最后一个元素除以 $s$ 的倒数第 $k + 1$ 个元素。即 $s[-1] / s[-k - 1]$。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为调用 add 的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
     */
    public static class Method1 {
        public static class ProductOfNumbers {
            private List<Integer> s = new ArrayList<>();

            public ProductOfNumbers() {
                s.add(1);
            }

            public void add(int num) {
                // 动态追加数字并查询末尾 k 个的积。每次重乘是 O(k)，调用可达 4 \times 10^4。前缀积使区间积变成两次取值相除。遇到 0 时其后任何含该 0 的积都是 0，因此把前缀重置为 [1]，查询时若长度不足 k 则说明窗口里有 0。
                if (num == 0) {
                    s.clear();
                    s.add(1);
                    return;
                }
                // 样例 1 中，观察本行执行后 s 的变化（节选）  [1,3] → [1,2] → [1,2,10] → [1,2,10,40]。
                s.add(s.get(s.size() - 1) * num);
            }

            public int getProduct(int k) {
                int n = s.size();
                return n <= k ? 0 : s.get(n - 1) / s.get(n - k - 1);
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 Constructor: O(1) add(num: int): O(1) getProduct(k: int): O(1)，空间 O(／add()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
     */
    public static class Method2 {
        public static class ProductOfNumbers {
          public ProductOfNumbers() {
            prefix = new ArrayList<>(List.of(1));
          }

          public void add(int num) {
            if (num == 0)
              prefix = new ArrayList<>(List.of(1));
            else
              prefix.add(prefix.get(prefix.size() - 1) * num);
          }

          public int getProduct(int k) {
            return k >= prefix.size() ? 0
                                      : prefix.get(prefix.size() - 1) / prefix.get(prefix.size() - k - 1);
          }

          private List<Integer> prefix = new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1352, new Class<?>[]{Method1.ProductOfNumbers.class, Method2.ProductOfNumbers.class}, CASES);
    }

    private static final String CASES = "{\"id\":1352,\"name\":\"ProductOfNumbers\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"ProductOfNumbers\",\"add\",\"add\",\"add\",\"add\",\"add\",\"getProduct\",\"getProduct\",\"getProduct\",\"add\",\"getProduct\"],[[],[3],[0],[2],[5],[4],[2],[3],[4],[8],[2]]],\"expected\":[null,null,null,null,null,null,20,40,0,null,32]}]}";
}
