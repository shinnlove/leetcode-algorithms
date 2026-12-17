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
 * LeetCode 777 · 在 LR 字符串中交换相邻字符 / Swap Adjacent in LR String · Medium
 * 配套笔记  ../LT_0777_双指针_在_LR_字符串中交换相邻字符.md
 * 手算样例 1（参数列表 → 参考结果）  ["RXXLRXRXL","XRLXXRRLX"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1640
 * https://leetcode.cn/problems/swap-adjacent-in-lr-string/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0777.Swap%20Adjacent%20in%20LR%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/777.%20Swap%20Adjacent%20in%20LR%20String
 */
public class LT0777SwapAdjacentInLrString {
    public boolean canTransform(String start, String end) {
        return new Method1.Solution().canTransform(start, end);
    }

    public boolean canTransformV2(String start, String end) {
        return new Method2.Solution().canTransform(start, end);
    }

    /**
     * 解法 1 · 双指针
     * `XL`→`LX`、`RX`→`XR` 相当于 `L` 左移、`R` 右移，且二者不能穿过对方。 $n≤ 10^4$，去掉 `X` 后字母序列必须相同。 对齐非 `X` 字符后，每个 `L` 在 $start$ 中的下标不能小于目标（不能右移），每个 `R` 不能大于目标（不能左移）。 双指针跳过 `X` 后逐对检验。
     * 时间复杂度 O(n)。其中 n 表示字符串 start 或 end 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0777.Swap%20Adjacent%20in%20LR%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canTransform(String start, String end) {
                int n = start.length();
                int i = 0, j = 0;
                while (true) {
                    while (i < n && start.charAt(i) == 'X') {
                        ++i;
                    }
                    while (j < n && end.charAt(j) == 'X') {
                        ++j;
                    }
                    if (i == n && j == n) {
                        return true;
                    }
                    if (i == n || j == n || start.charAt(i) != end.charAt(j)) {
                        return false;
                    }
                    if (start.charAt(i) == 'L' && i < j || start.charAt(i) == 'R' && i > j) {
                        return false;
                    }
                    ++i;
                    ++j;
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/777.%20Swap%20Adjacent%20in%20LR%20String
     */
    public static class Method2 {
        public static class Solution {
          public boolean canTransform(String start, String end) {
            if (!start.replace("X", "").equals(end.replace("X", "")))
              return false;

            int i = 0; // start's index
            int j = 0; // end's index

            while (i < start.length() && j < end.length()) {
              while (i < start.length() && start.charAt(i) == 'X')
                ++i;
              while (j < end.length() && end.charAt(j) == 'X')
                ++j;
              if (i == start.length() && j == end.length())
                return true;
              if (i == start.length() || j == end.length())
                return false;
              // L can only move to left.
              if (start.charAt(i) == 'L' && i < j)
                return false;
              // R can only move to right.
              if (start.charAt(i) == 'R' && i > j)
                return false;
              ++i;
              ++j;
            }

            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(777, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":777,\"name\":\"canTransform\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"RXXLRXRXL\",\"XRLXXRRLX\"],\"expected\":true},{\"inputs\":[\"X\",\"L\"],\"expected\":false}]}";
}
