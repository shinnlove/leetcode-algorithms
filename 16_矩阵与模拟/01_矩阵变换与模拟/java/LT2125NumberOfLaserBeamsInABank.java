package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 2125 · 银行中的激光束数量 / Number of Laser Beams in a Bank · Medium
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1415
 * https://leetcode.cn/problems/number-of-laser-beams-in-a-bank/
 * 逐行统计
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2125.Number%20of%20Laser%20Beams%20in%20a%20Bank/README.md
 */
public class LT2125NumberOfLaserBeamsInABank {
    public int numberOfBeams(String[] bank) {
        return new Method1.Solution().numberOfBeams(bank);
    }

    /**
     * 解法 1 · 逐行统计
     * 激光只存在于两行安全设备之间，且中间行不能再有设备。若枚举行对再检查中间是否全空，行数为 $m$ 时可达 $O(m^2)$ 的行对，再乘上扫行的代价。 相邻两个「非空行」之间的光束数恰为两行设备数之积，中间的空行可以跳过。因此只需按行统计 `1` 的个数，记住上一非空行的计数。 扫过每一行，若当前计数 $cur>0$，则累加 $pre×cur$ 并更新 $pre$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2125.Number%20of%20Laser%20Beams%20in%20a%20Bank/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfBeams(String[] bank) {
                int ans = 0, pre = 0;
                for (String row : bank) {
                    int cur = 0;
                    for (int i = 0; i < row.length(); ++i) {
                        cur += row.charAt(i) - '0';
                    }
                    if (cur > 0) {
                        ans += pre * cur;
                        pre = cur;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数
     * Laser beams only form between adjacent rows that contain at least one security device. If one row has `a` devices and the next non-empty row has `b` devices, they form `a * b` beams. We track the count from the previous non-empty row and multiply it by the current row's `count` whenever we encounter a new row with devices.
     * 时间: O(m * n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-laser-beams-in-a-bank.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberOfBeams(String[] bank) {
                int prev = countOnes(bank[0]);
                int res = 0;

                for (int i = 1; i < bank.length; i++) {
                    int curr = countOnes(bank[i]);
                    if (curr > 0) {
                        res += prev * curr;
                        prev = curr;
                    }
                }

                return res;
            }

            private int countOnes(String s) {
                int count = 0;
                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) == '1') count++;
                }
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2125, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2125,\"name\":\"numberOfBeams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"011001\",\"000000\",\"010100\",\"001000\"]],\"expected\":8},{\"inputs\":[[\"000\",\"111\",\"000\"]],\"expected\":0}]}";
}
