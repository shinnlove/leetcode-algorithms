package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 556 · 下一个更大元素 III / Next Greater Element III · Medium
 * 配套笔记  ../LT_0556_双指针_下一个更大元素_III.md
 * 同一下一个排列思路，加上整数溢出检查。
 * 手算样例 1（参数列表 → 参考结果）  [12] → 21
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #443
 * https://leetcode.cn/problems/next-greater-element-iii/
 * 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
 */
public class LT0556NextGreaterElementIII {
    public int nextGreaterElement(int n) {
        return new Method1.Solution().nextGreaterElement(n);
    }

    /**
     * 解法 1 · 双指针
     * 要找比 $n$ 大的最小整数，且所用数字是 $n$ 的一个排列。下一个排列算法正好做这件事。 从右找第一个下降位置 $i$（ $cs[i] < cs[i+1]$），再从右找刚好比 $cs[i]$ 大的 $j$，交换后把 $i$ 右侧反转成升序。若不存在下降位置则已是最大排列，返回 $-1$。结果超出 $32$ 位整数也返回 $-1$。 从右找到首次上升位置，与右侧最小更大数字交换，然后反转后缀取得最小尾部。没有上升位置则不存在更大排列；结果超过 int 最大值也返回负一。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间 O(d)，辅助空间 O(d)，d 为十进制位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int nextGreaterElement(int n) {
                // 要找比 n 大的最小整数，且所用数字是 n 的一个排列。下一个排列算法正好做这件事。 从右找第一个下降位置 i（ cs[i] < cs[i+1]），再从右找刚好比 cs[i] 大的 j，交换后把 i 右侧反转成升序。若不存在下降位置则已是最大排列，返回 -1。结果超出 32 位整数也返回 -1。
                char[] cs = String.valueOf(n).toCharArray();
                n = cs.length;
                int i = n - 2, j = n - 1;
                for (; i >= 0 && cs[i] >= cs[i + 1]; --i)
                    ;
                // 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i < 0) {
                    return -1;
                }
                for (; cs[i] >= cs[j]; --j)
                    ;
                swap(cs, i, j);
                reverse(cs, i + 1, n - 1);
                long ans = Long.parseLong(String.valueOf(cs));
                return ans > Integer.MAX_VALUE ? -1 : (int) ans;
            }

            private void swap(char[] cs, int i, int j) {
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
            }

            private void reverse(char[] cs, int i, int j) {
                for (; i < j; ++i, --j) {
                    swap(cs, i, j);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(556, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":556,\"name\":\"nextGreaterElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12],\"expected\":21},{\"inputs\":[21],\"expected\":-1}]}";
}
