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
 * LeetCode 604 · 迭代压缩字符串 / Design Compressed String Iterator · Easy
 * 配套笔记  ../LT_0604_数据结构设计_迭代压缩字符串.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1910
 * https://leetcode.cn/problems/design-compressed-string-iterator/
 * 解析存储、Demand-Computation
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0604.Design%20Compressed%20String%20Iterator/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/604.%20Design%20Compressed%20String%20Iterator
 */
public class LT0604DesignCompressedStringIterator {
    /**
     * 解法 1 · 解析存储
     * `next` 可能被多次调用，每次从压缩串现场解析数字，指针管理容易出错且重复扫描。 构造时按「字母 + 十进制次数」拆成 $(c, x)$ 列表，查询时只维护下标 $p$ 并递减次数。摊还后每次 $O(1)$。
     * 初始化的时间复杂度为 O(n)，其余操作的时间复杂度为 O(1)。其中 n 为 compressedString 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0604.Design%20Compressed%20String%20Iterator/README.md
     */
    public static class Method1 {
        public static class StringIterator {
            private List<Node> d = new ArrayList<>();
            private int p;

            public StringIterator(String compressedString) {
                int n = compressedString.length();
                int i = 0;
                // 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    char c = compressedString.charAt(i);
                    int x = 0;
                    while (++i < n && Character.isDigit(compressedString.charAt(i))) {
                        x = x * 10 + (compressedString.charAt(i) - '0');
                    }
                    d.add(new Node(c, x));
                }
            }

            public char next() {
                if (!hasNext()) {
                    return ' ';
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  L → e → e → t。
                char ans = d.get(p).c;
                if (--d.get(p).x == 0) {
                    ++p;
                }
                return ans;
            }

            public boolean hasNext() {
                return p < d.size() && d.get(p).x > 0;
            }
        }

        public static class Node {
            char c;
            int x;

            Node(char c, int x) {
                this.c = c;
                this.x = x;
            }
        }

        /**
         * Your StringIterator object will be instantiated and called as such:
         * StringIterator obj = new StringIterator(compressedString);
         * char param_1 = obj.next();
         * boolean param_2 = obj.hasNext();
         */
    }

    /**
     * 解法 2 · Demand-Computation
     * 时间 Constructor: O(／compressedString／) next(): O(1) hasNext(): O(1)，空间 O(／compressedString／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/604.%20Design%20Compressed%20String%20Iterator
     */
    public static class Method2 {
        public static class StringIterator {
          public StringIterator(String compressedString) {
            int i = 0; // compressedString's index
            // 边界自测  令 i 恰好等于 compressedString.length()，不会进入循环体。若改变比较符号，最小反例是什么？
            while (i < compressedString.length()) {
              final char c = compressedString.charAt(i++);
              int num = 0;
              while (i < compressedString.length() && Character.isDigit(compressedString.charAt(i)))
                num = num * 10 + (compressedString.charAt(i++) - '0');
              q.offer(new Pair<>(c, num));
            }
          }

          public char next() {
            if (!hasNext())
              return ' ';
            final char c = q.peek().getKey();
            final int num = q.poll().getValue();
            if (num > 1)
              q.addFirst(new Pair<>(c, num - 1));
            return c;
          }

          public boolean hasNext() {
            return !q.isEmpty();
          }

          // (currentChar, num)
          private LinkedList<Pair<Character, Integer>> q = new LinkedList<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(604, new Class<?>[]{Method1.StringIterator.class, Method2.StringIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":604,\"name\":\"StringIterator\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"StringIterator\",\"next\",\"next\",\"next\",\"next\",\"next\",\"next\",\"hasNext\",\"next\",\"hasNext\"],[[\"L1e2t1C1o1d1e1\"],[],[],[],[],[],[],[],[],[]]],\"expected\":[null,\"L\",\"e\",\"e\",\"t\",\"C\",\"o\",true,\"d\",true]}]}";
}
