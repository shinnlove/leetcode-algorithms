package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 751 · IP 到 CIDR / IP to CIDR · Medium
 * 配套笔记  ../LT_0751_位运算_IP_到_CIDR.md
 * 手算样例 1（参数列表 → 参考结果）  ["255.0.0.7",10] → ["255.0.0.7/32","255.0.0.8/29","255.0.0.16/32"]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1875
 * https://leetcode.cn/problems/ip-to-cidr/
 * 前缀和、位运算
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/751.%20IP%20to%20CIDR
 */
public class LT0751IpToCidr {
    public List<String> ipToCIDR(String ip, int n) {
        return new Method1.Solution().ipToCIDR(ip, n);
    }

    /**
     * 解法 1 · 前缀和、位运算
     * 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。
     * 时间 O(log n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/751.%20IP%20to%20CIDR
     */
    public static class Method1 {
        public static class Solution {
          public List<String> ipToCIDR(String ip, int n) {
            List<String> ans = new ArrayList<>();
            long num = getNum(ip.split("\\."));

            while (n > 0) {
              final long lowbit = num & -num;
              final long count = lowbit == 0 ? maxLow(n) : firstFit(lowbit, n);
              // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["255.0.0.7/32"] → ["255.0.0.7/32","255.0.0.8/29"]。
              ans.add(getCIDR(num, getPrefix(count)));
              n -= (int) count;
              num += count;
            }

            return ans;
          }

          private long getNum(String[] x) {
            long num = 0;
            for (int i = 0; i < 4; ++i)
              num = num * 256 + Long.parseLong(x[i]);
            return num;
          }

          // Returns the maximum i s.t. 2^i < n.
          private int maxLow(int n) {
            for (int i = 0; i < 32; ++i)
              // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
              if (1 << i + 1 > n)
                return 1 << i;
            throw new IllegalArgumentException();
          }

          private long firstFit(long lowbit, long n) {
            while (lowbit > n)
              lowbit >>= 1;
            return lowbit;
          }

          private String getCIDR(long num, long prefix) {
            final long d = num & 255;
            num >>= 8;
            final long c = num & 255;
            num >>= 8;
            final long b = num & 255;
            num >>= 8;
            final long a = num & 255;
            return new StringBuilder()
                .append(a)
                .append(".")
                .append(b)
                .append(".")
                .append(c)
                .append(".")
                .append(d)
                .append("/")
                .append(prefix)
                .toString();
          }

          // e.g. count = 8 = 2^3 -> prefix = 32 - 3 = 29
          //      count = 1 = 2^0 -> prefix = 32 - 0 = 32
          private int getPrefix(long count) {
            for (int i = 0; i < 32; ++i)
              if (count == 1 << i)
                return 32 - i;
            throw new IllegalArgumentException();
          }
        }
    }


    /**
     * 解法 2 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_751.java
     */
    public static class Method2 {
        public static class Solution {
        public List<String> ipToCIDR(String ip, int n) {
            List<String> result = new ArrayList<>();
            //convert this dotted IP to long to avoid integer overflow
            long x = ipToLong(ip);

            // 1. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (n > 0) {
                //find the largest power-of-2 block aligned with x
                //if x == 0, any power of 2 up to 2^32 is aligned
                //ensure the block size does not exceed remaining IPs (n)
                long blockSize = (x == 0) ? (1L << 32) : (x & -x);
                //The purpose of x & -x is to instantly find the largest power of 2 that divides x evenly (which also tells you the position of its rightmost 1 bit) in O(1) time—a single CPU instruction—without needing any loops.
                /**
                 * In IP networking (CIDR), a subnet block of size 2ᵏ must start at an address that is a multiple of 2ᵏ.
                 * • For IP ending in .12, 12 & -12 = 4. This tells you immediately that 4 is the largest valid CIDR block size that can start at .12 (covering .12, .13, .14, .15).
                 * • You cannot start a block of 8 at .12 because 12 is not divisible by 8 (a block of 8 would have to start at .8 or .16).
                 * • For IP ending in .13, 13 & -13 = 1. This tells you immediately that 1 is the largest valid CIDR block size that can start at .13 (covering only an IP address ending in .13)
                 * */

                while (blockSize > n) {
                    blockSize >>= 1; //then we keep shifting to the right by one bit, changing blockSize from 16 -> 8 -> 4 -> 2 -> 1
                }

                //compute prefix length and format as CIDR
                int prefixLength = 32 - Long.numberOfTrailingZeros(blockSize);
                // 2. 样例 1 中，观察本行执行后 result 的变化（节选）  ["255.0.0.7/32"] → ["255.0.0.7/32","255.0.0.8/29"]。
                result.add(longToIp(x) + "/" + prefixLength);

                //advance current IP and decrement remaining count
                x += blockSize;
                n -= (int) blockSize;
            }

            return result;
        }

        private long ipToLong(String ip) {
            String[] parts = ip.split("\\.");
            long res = 0;
            for (String part : parts) {
                //• res << 8 (Left Shift by 8 bits): Multiplies res by 256 (2⁸), shifting all existing bits 8 places to the left to make room for the next octet on the right. The newly opened 8 slots on the right are filled with zeros (00000000).
                //| (Bitwise OR): Drops the new 8-bit integer directly into the 8 empty zero-slots created on the right. (Since those 8 slots are all zeros, | acts just like addition +).
                res = (res << 8) | Integer.parseInt(part);
                //the above line is equivalent to below one, pick either one would make it AC'd.
                //res = (res * 256) + Integer.parseInt(part);
            }
            return res;
        }

        private String longToIp(long x) {
            return ((x >> 24) & 255) + "."
                    + ((x >> 16) & 255) + "."
                    + ((x >> 8) & 255) + "."
                    + (x & 255);
        }

        }
    }


    /**
     * 解法 3 · 位掩码
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/java/751_IP_to_CIDR.java
     */
    public static class Method3 {
        public static class Solution {
            public List<String> ipToCIDR(String ip, int n) {
                long start = ipToLong(ip);
                List<String> ans = new ArrayList();
                // 1. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    int mask = Math.max(33 - bitLength(Long.lowestOneBit(start)),
                                        33 - bitLength(n));
                    ans.add(longToIP(start) + "/" + mask);
                    start += 1 << (32 - mask);
                    n -= 1 << (32 - mask);
                }
                return ans;
            }
            private long ipToLong(String ip) {
                long ans = 0;
                for (String x: ip.split("\\.")) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  255 → 65280 → 16711680 → 4278190087。
                    ans = 256 * ans + Integer.valueOf(x);
                }
                return ans;
            }
            private String longToIP(long x) {
                return String.format("%s.%s.%s.%s",
                    x >> 24, (x >> 16) % 256, (x >> 8) % 256, x % 256);
            }
            private int bitLength(long x) {
                if (x == 0) return 1;
                int ans = 0;
                while (x > 0) {
                    x >>= 1;
                    ans++;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(751, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":751,\"name\":\"ipToCIDR\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"255.0.0.7\",10],\"expected\":[\"255.0.0.7/32\",\"255.0.0.8/29\",\"255.0.0.16/32\"]},{\"inputs\":[\"117.145.102.62\",8],\"expected\":[\"117.145.102.62/31\",\"117.145.102.64/30\",\"117.145.102.68/31\"]}]}";
}
