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
 * LeetCode 379 · 电话目录管理系统 / Design Phone Directory · Medium
 * 配套笔记  ../LT_0379_数据结构设计_电话目录管理系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1781
 * https://leetcode.cn/problems/design-phone-directory/
 * 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0379.Design%20Phone%20Directory/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/379.%20Design%20Phone%20Directory
 */
public class LT0379DesignPhoneDirectory {
    /**
     * 解法 1 · 哈希表
     * 号码池：取号、查询空闲、归还，均须均摊常数。数组扫描找空号过慢。 哈希集合存未分配号码。`get` 弹出任一元素，`check` 查是否仍在集合，`release` 加回。空集合返回 $-1$。
     * 调用 get 方法时，我们从 available 中取出一个未被分配的电话号码，如果 available 为空，则返回 `-1`。时间复杂度 O(1)。 调用 check 方法时，我们只需要判断 number 是否在 available 中即可。时间复杂度 O(1)。 调用 release 方法时，我们将 number 添加到 available 中。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 是 maxNumbers 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0379.Design%20Phone%20Directory/README.md
     */
    public static class Method1 {
        public static class PhoneDirectory {
            private Set<Integer> available = new HashSet<>();

            public PhoneDirectory(int maxNumbers) {
                for (int i = 0; i < maxNumbers; ++i) {
                    // 样例 1 中，观察本行执行后 available 的变化（节选）  [0] → [0,1] → [0,1,2]。
                    available.add(i);
                }
            }

            public int get() {
                if (available.isEmpty()) {
                    return -1;
                }
                int x = available.iterator().next();
                available.remove(x);
                return x;
            }

            public boolean check(int number) {
                return available.contains(number);
            }

            public void release(int number) {
                available.add(number);
            }
        }

        /**
         * Your PhoneDirectory object will be instantiated and called as such:
         * PhoneDirectory obj = new PhoneDirectory(maxNumbers);
         * int param_1 = obj.get();
         * boolean param_2 = obj.check(number);
         * obj.release(number);
         */
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(1)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/379.%20Design%20Phone%20Directory
     */
    public static class Method2 {
        public static class PhoneDirectory {
          public PhoneDirectory(int maxNumbers) {
            next = new int[maxNumbers];
            for (int i = 0; i < maxNumbers - 1; ++i)
              next[i] = i + 1;
            next[maxNumbers - 1] = 0;
          }

          public int get() {
            if (next[number] == -1)
              return -1;
            final int availableNum = number;
            // 样例 1 中，观察本行执行后 number 的变化（节选）  1 → 2 → 0。
            number = next[number];
            next[availableNum] = -1; // Mark as used.
            return availableNum;
          }

          public boolean check(int number) {
            return next[number] != -1;
          }

          public void release(int number) {
            if (next[number] != -1)
              return;

            next[number] = this.number;
            this.number = number;
          }

          private int number; // the current possible available number
          private int[] next; // the next available numbers
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(379, new Class<?>[]{Method1.PhoneDirectory.class, Method2.PhoneDirectory.class}, CASES);
    }

    private static final String CASES = "{\"id\":379,\"name\":\"PhoneDirectory\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"PhoneDirectory\",\"get\",\"get\",\"check\",\"get\",\"check\",\"release\",\"check\"],[[3],[],[],[2],[],[2],[2],[2]]],\"expected\":[null,0,1,true,2,false,null,true]}]}";
}
