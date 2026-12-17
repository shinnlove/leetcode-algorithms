package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 1404 · 将二进制表示减到 1 的步骤数 / Number of Steps to Reduce a Number in Binary Representation to One · Medium
 * 配套笔记  ../LT_1404_位运算_将二进制表示减到_1_的步骤数.md
 * 手算样例 1（参数列表 → 参考结果）  ["1101"] → 6
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #971
 * https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
 */
public class LT1404NumberOfStepsToReduceANumberInBinaryRepresentationToOne {
    public int numSteps(String s) {
        return new Method1.Solution().numSteps(s);
    }

    /**
     * 解法 1 · 模拟
     * 按题意反复对整数做「奇数加一、偶数右移」， $s$ 最长 $500$，若每次在二进制串上做加法并处理进位，最坏每次加一可能扫过整串。 从最低位向前看：当前位为 $0$ 时只需一次右移；为 $1$ 时先加一变成偶数再右移，加一产生的进位会向高位传播。因此不必改写字符串，用布尔 $carry$ 记录尚未消化的加一即可。 自右向左扫描 $s[1:]$（最高位单独处理），遇 $1$ 则步数加二并置位进位，遇 $0$ 则步数加一。扫描结束后若进位仍在，最高位还需再计一步。 我们模拟操作 $1$ 和 $2$，同时维护一个进位 $carry$ 来表示当前是否有进位，初始时 $carry = false$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSteps(String s) {
                // 按题意反复对整数做「奇数加一、偶数右移」， s 最长 500，若每次在二进制串上做加法并处理进位，最坏每次加一可能扫过整串。 从最低位向前看：当前位为 0 时只需一次右移；为 1 时先加一变成偶数再右移，加一产生的进位会向高位传播。因此不必改写字符串，用布尔 carry 记录尚未消化的加一即可。 自右向左扫描 s[1:]（最高位单独处理），遇 1 则步数加二并置位进位，遇 0 则步数加一。扫描结束后若进位仍在，最高位还需再计一步。
                boolean carry = false;
                int ans = 0;
                for (int i = s.length() - 1; i > 0; --i) {
                    char c = s.charAt(i);
                    if (carry) {
                        if (c == '0') {
                            c = '1';
                            carry = false;
                        } else {
                            c = '0';
                        }
                    }
                    if (c == '1') {
                        ++ans;
                        carry = true;
                    }
                    ++ans;
                }
                if (carry) {
                    ++ans;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1404, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1404,\"name\":\"numSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1101\"],\"expected\":6},{\"inputs\":[\"10\"],\"expected\":1},{\"inputs\":[\"1\"],\"expected\":0}]}";
}
