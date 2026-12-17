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
 * LeetCode 1486 · 数组异或操作 / XOR Operation in an Array · Easy
 * 配套笔记  ../LT_1486_位运算_数组异或操作.md
 * 手算样例 1（参数列表 → 参考结果）  [5,0] → 8
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1658
 * https://leetcode.cn/problems/xor-operation-in-an-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
 */
public class LT1486XorOperationInAnArray {
    public int xorOperation(int n, int start) {
        return new Method1.Solution().xorOperation(n, start);
    }

    /**
     * 解法 1 · 模拟
     * $n≤ 1000$，按下标生成 $start+2i$ 并依次异或即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int xorOperation(int n, int start) {
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 6 → 0。
                    ans ^= start + 2 * i;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1486, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1486,\"name\":\"xorOperation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,0],\"expected\":8},{\"inputs\":[4,3],\"expected\":8},{\"inputs\":[1,7],\"expected\":7},{\"inputs\":[10,5],\"expected\":2}]}";
}
