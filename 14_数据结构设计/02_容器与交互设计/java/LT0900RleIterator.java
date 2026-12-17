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
 * LeetCode 900 · RLE 迭代器 / RLE Iterator · Medium
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1821
 * https://leetcode.cn/problems/rle-iterator/
 * 维护两个指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md
 */
public class LT0900RleIterator {
    /**
     * 解法 1 · 维护两个指针
     * 游程次数可达 $10^9$，若将编码展开成完整序列，空间无法承受；每次 `next` 的 $n$ 同样可达 $10^9$，按元素逐个消耗也不现实。 因此必须直接在压缩表示上消耗。当前游程剩余量为 $encoding[i]-j$，若小于待消耗的 $n$，则整段跳过并把 $i$ 前进 $2$；否则只在本段内推进 $j$。两个指针只向前移动，全部查询合计线性扫描一遍编码。
     * 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 是游程编码的长度，而 q 是调用 `next(n)` 的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md
     */
    public static class Method1 {
        public static class RLEIterator {
            private int[] encoding;
            private int i;
            private int j;

            public RLEIterator(int[] encoding) {
                this.encoding = encoding;
            }

            public int next(int n) {
                while (i < encoding.length) {
                    if (encoding[i] - j < n) {
                        n -= (encoding[i] - j);
                        i += 2;
                        j = 0;
                    } else {
                        j += n;
                        return encoding[i + 1];
                    }
                }
                return -1;
            }
        }

        /**
         * Your RLEIterator object will be instantiated and called as such:
         * RLEIterator obj = new RLEIterator(encoding);
         * int param_1 = obj.next(n);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(900, new Class<?>[]{Method1.RLEIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":900,\"name\":\"RLEIterator\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"RLEIterator\",\"next\",\"next\",\"next\",\"next\"],[[[3,8,0,9,2,5]],[2],[1],[1],[2]]],\"expected\":[null,8,8,5,-1]}]}";
}
