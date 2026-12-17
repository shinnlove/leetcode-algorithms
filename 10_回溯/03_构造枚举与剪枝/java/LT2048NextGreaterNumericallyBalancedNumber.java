package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2048 · 下一个更大的数值平衡数 / Next Greater Numerically Balanced Number · Medium
 * 配套笔记  ../LT_2048_回溯_下一个更大的数值平衡数.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → 22
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1239
 * https://leetcode.cn/problems/next-greater-numerically-balanced-number/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2048.Next%20Greater%20Numerically%20Balanced%20Number/README.md
 */
public class LT2048NextGreaterNumericallyBalancedNumber {
    public int nextBeautifulNumber(int n) {
        return new Method1.Solution().nextBeautifulNumber(n);
    }

    /**
     * 解法 1 · 枚举
     * $n ≤ 10^6$，下一个平衡数不超过 $1224444$，从 $n+1$ 逐个检验可行。平衡指数字 $d$ 若出现则恰出现 $d$ 次。 对每个 $x$ 统计十进制各位频次，检查非零频次是否等于该数字本身。`count` 递增直到命中。
     * 时间复杂度 O(M - n)，空间复杂度 O(1)。其中 M = 1224444。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2048.Next%20Greater%20Numerically%20Balanced%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int nextBeautifulNumber(int n) {
                for (int x = n + 1;; ++x) {
                    int[] cnt = new int[10];
                    for (int y = x; y > 0; y /= 10) {
                        ++cnt[y % 10];
                    }
                    boolean ok = true;
                    for (int y = x; y > 0; y /= 10) {
                        if (y % 10 != cnt[y % 10]) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        return x;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2048.java
     */
    public static class Method2 {
        public static class Solution {
        public int nextBeautifulNumber(int n) {
            int ans = n;
            do {
                // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 4 → 5。
                ans++;
                if (isNumeric(ans)) {
                    return ans;
                }
            } while (true);
        }

        private boolean isNumeric(int number) {
            Map<Integer, Integer> map = new HashMap<>();
            while (number != 0) {
                int digit = number % 10;
                // 2. 查 map 时，键 digit 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(digit, map.getOrDefault(digit, 0) + 1);
                number /= 10;
            }
            for (int key : map.keySet()) {
                if (key != map.get(key) || (key == 0 && map.get(key) != 0)) {
                    return false;
                }
            }
            return true;
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(100000log 100000)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2048.%20Next%20Greater%20Numerically%20Balanced%20Number
     */
    public static class Method3 {
        public static class Solution {
          public int nextBeautifulNumber(int n) {
            while (!isBalance(++n))
              ;
            return n;
          }

          private boolean isBalance(int num) {
            int[] count = new int[10];
            // 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (num > 0) {
              if (num % 10 == 0)
                return false;
              ++count[num % 10];
              num /= 10;
            }
            for (int i = 1; i < 10; ++i)
              if (count[i] > 0 && count[i] != i)
                return false;
            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2048, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2048,\"name\":\"nextBeautifulNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":22},{\"inputs\":[1000],\"expected\":1333},{\"inputs\":[3000],\"expected\":3133}]}";
}
