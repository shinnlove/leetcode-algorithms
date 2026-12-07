package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.Arrays;
import java.util.List;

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
 * LeetCode 89 · 格雷编码 / Gray Code · Medium
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1234
 * https://leetcode.cn/problems/gray-code/
 * 二进制码转格雷码
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
 */
public class LT0089GrayCode {
    public List<Integer> grayCode(int n) {
        return new Method1.Solution().grayCode(n);
    }

    /**
     * 解法 1 · 二进制码转格雷码
     * 从 $0$ 出发回溯，每次翻转一个尚未使用的比特，直到得到 $2^n$ 个数，可以构造出一条格雷码序列。 $n ≤ 16$ 搜索能完成，但要显式判重，还要保证首尾也只差一位。 其实不必搜索。二进制反射格雷码有闭式： $i$ 对应 $i \oplus (i \gg 1)$。该公式保证相邻整数的码只差一位，且 $0$ 与 $2^n - 1$ 也只差最高位。 因此直接把 $[0, 2^n)$ 映射过去即可得到答案。
     * 时间复杂度 O(2^n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> grayCode(int n) {
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < 1 << n; ++i) {
                    ans.add(i ^ (i >> 1));
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 完整实现位于本题的 Java 文件。返回处 `return Arrays.asList(n1)` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0001_0100/s0089_gray_code/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> grayCode(int n) {
                Integer[] n1 = {0};
                int shift = 1;
                while (n > 0) {
                    Integer[] temp = new Integer[n1.length * 2];
                    int pos = 0;
                    for (Integer integer : n1) {
                        temp[pos++] = integer;
                    }
                    for (int i = n1.length - 1; i >= 0; i--) {
                        temp[pos++] = n1[i] | shift;
                    }
                    n1 = temp;
                    shift <<= 1;
                    n--;
                }
                return Arrays.asList(n1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(89, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":89,\"name\":\"grayCode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":[0,1,3,2]},{\"inputs\":[1],\"expected\":[0,1]}]}";
}
