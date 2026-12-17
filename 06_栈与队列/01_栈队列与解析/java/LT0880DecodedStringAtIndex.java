package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 880 · 索引处的解码字符串 / Decoded String at Index · Medium
 * 配套笔记  ../LT_0880_栈与队列_索引处的解码字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["leet2code3",10] → "o"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1731
 * https://leetcode.cn/problems/decoded-string-at-index/
 * 逆向思维
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0880.Decoded%20String%20at%20Index/README.md
 */
public class LT0880DecodedStringAtIndex {
    public String decodeAtIndex(String s, int k) {
        return new Method1.Solution().decodeAtIndex(s, k);
    }

    /**
     * 解法 1 · 逆向思维
     * 解码串由字母与重复数字生成，长度可达 $10^{18}$ 量级， $k$ 达 $10^9$，不能真正展开。第 $k$ 个字符由最后一次使长度覆盖 $k$ 的操作决定。 先正向累加解码长度 $m$，再逆向：数字把 $k$ 对当前长度取模并缩短 $m$，字母在 $k\equiv 0$ 时即为所求。这样只走两遍原串。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0880.Decoded%20String%20at%20Index/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String decodeAtIndex(String s, int k) {
                long m = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (Character.isDigit(s.charAt(i))) {
                        m *= (s.charAt(i) - '0');
                    } else {
                        ++m;
                    }
                }
                for (int i = s.length() - 1;; --i) {
                    k %= m;
                    if (k == 0 && !Character.isDigit(s.charAt(i))) {
                        return String.valueOf(s.charAt(i));
                    }
                    if (Character.isDigit(s.charAt(i))) {
                        m /= (s.charAt(i) - '0');
                    } else {
                        --m;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(880, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":880,\"name\":\"decodeAtIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leet2code3\",10],\"expected\":\"o\"},{\"inputs\":[\"ha22\",5],\"expected\":\"h\"},{\"inputs\":[\"a2345678999999999999999\",1],\"expected\":\"a\"}]}";
}
