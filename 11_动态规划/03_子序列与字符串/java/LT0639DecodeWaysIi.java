package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 639 · 解码方法 II / Decode Ways II · Hard
 * 配套笔记  ../LT_0639_动态规划_解码方法_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["*"] → 9
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1623
 * https://leetcode.cn/problems/decode-ways-ii/
 * 滚动动态规划与通配符计数
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/decode-ways-ii.cpp
 */
public class LT0639DecodeWaysIi {
    public int numDecodings(String s) {
        return new Method1.Solution().numDecodings(s);
    }

    /**
     * 解法 1 · 滚动动态规划与通配符计数
     * 滚动保存长度为 i−1 和 i−2 的解码数。星号单独解码有 9 种，两位都是星号则有 15 种。分别计算单字符贡献和相邻字符配对贡献，再取模。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/decode-ways-ii.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int numDecodings(String s){
                long prev2=1,prev=1;char last=0;long mod=1000000007;
                for(char c:s.toCharArray()){
                    long single=c=='*'?9:c=='0'?0:1;
                    long pair=last=='*'?(c=='*'?15:c<='6'?2:1):last=='1'?(c=='*'?9:1):last=='2'?(c=='*'?6:c<='6'?1:0):0;
                    long next=(single*prev+pair*prev2)%mod;prev2=prev;prev=next;last=c;
                }
                return (int)prev;
            }
        }
    }


    /**
     * 解法 2 · 动态规划
     * 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0639_decode_ways_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int numDecodings(String s) {
                if (s.charAt(0) == '0') {
                    return 0;
                }
                long[] dp = new long[s.length() + 1];
                dp[0] = 1;
                dp[1] = s.charAt(0) == '*' ? 9 : 1;
                char[] ch = s.toCharArray();

                for (int i = 2; i <= ch.length; i++) {
                    if (ch[i - 1] == '0') {
                        if (ch[i - 2] == '1' || ch[i - 2] == '2') {
                            dp[i] = dp[i - 2];
                        } else if (ch[i - 2] == '*') {
                            dp[i] = 2 * dp[i - 2];
                        } else {
                            return 0;
                        }
                    } else if (ch[i - 1] >= '1' && ch[i - 1] <= '6') {
                        dp[i] = dp[i - 1];
                        if (ch[i - 2] == '1' || ch[i - 2] == '2') {
                            dp[i] += dp[i - 2];
                        } else if (ch[i - 2] == '*') {
                            dp[i] += 2 * dp[i - 2];
                        }
                    } else if (ch[i - 1] >= '7' && ch[i - 1] <= '9') {
                        dp[i] = dp[i - 1];
                        if (ch[i - 2] == '1' || ch[i - 2] == '*') {
                            dp[i] += dp[i - 2];
                        }
                    } else if (ch[i - 1] == '*') {
                        dp[i] = 9 * dp[i - 1];
                        if (ch[i - 2] == '1') {
                            dp[i] += 9 * dp[i - 2];
                        } else if (ch[i - 2] == '2') {
                            dp[i] += 6 * dp[i - 2];
                        } else if (ch[i - 2] == '*') {
                            dp[i] += 15 * dp[i - 2];
                        }
                    }
                    dp[i] %= 1000000007;
                }

                return (int) dp[s.length()];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(639, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":639,\"name\":\"numDecodings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"*\"],\"expected\":9},{\"inputs\":[\"1*\"],\"expected\":18},{\"inputs\":[\"2*\"],\"expected\":15}]}";
}
