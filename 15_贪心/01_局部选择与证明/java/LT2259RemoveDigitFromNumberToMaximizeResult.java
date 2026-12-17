package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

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
 * LeetCode 2259 · 移除指定数字得到的最大结果 / Remove Digit From Number to Maximize Result · Easy
 * 配套笔记  ../LT_2259_贪心_移除指定数字得到的最大结果.md
 * 手算样例 1（参数列表 → 参考结果）  ["123","3"] → "12"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1211
 * https://leetcode.cn/problems/remove-digit-from-number-to-maximize-result/
 * 暴力枚举、贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
 */
public class LT2259RemoveDigitFromNumberToMaximizeResult {
    public String removeDigit(String number, char digit) {
        return new Method1.Solution().removeDigit(number, digit);
    }

    public String removeDigitV2(String number, char digit) {
        return new Method2.Solution().removeDigit(number, digit);
    }

    /**
     * 解法 1 · 暴力枚举
     * 必须删去恰好一个给定数字，使剩下的十进制串最大。长度不超过 $100$，每种删除位置拼出新串再取最大即可。 枚举所有等于 $digit$ 的下标 $i$，比较 $number[:i]+number[i+1:]$。字符串比较与数值比较一致。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 number 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeDigit(String number, char digit) {
                String ans = "0";
                for (int i = 0, n = number.length(); i < n; ++i) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 2 → 3。
                    char d = number.charAt(i);
                    if (d == digit) {
                        String t = number.substring(0, i) + number.substring(i + 1);
                        if (ans.compareTo(t) < 0) {
                            ans = t;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * 方法一要生成并比较多段字符串。从左到右看，若某次出现的 $digit$ 小于它的下一位，删掉它会立刻让高位变大，这就是最优。若不存在这样的下降，则删最后一次出现，以免高位变小。 一遍记下最后位置 $last$，遇到 $d < number[i+1]$ 即可提前结束。时间降为线性。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 number 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeDigit(String number, char digit) {
                int last = -1;
                int n = number.length();
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 2 → 3。
                    char d = number.charAt(i);
                    if (d == digit) {
                        last = i;
                        if (i + 1 < n && d < number.charAt(i + 1)) {
                            break;
                        }
                    }
                }
                return number.substring(0, last) + number.substring(last + 1);
            }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2259.java
     */
    public static class Method3 {
        public static class Solution {
        public String removeDigit(String number, char digit) {
            StringBuilder sb = new StringBuilder();
            List<String> nums = new ArrayList<>();
            String result = "";
            for (int i = 0; i < number.length(); i++) {
                if (number.charAt(i) == digit) {
                    sb.append(number.substring(0, i));
                    sb.append(number.substring(i + 1));
                    nums.add(sb.toString());
                    sb.setLength(0);
                }
            }
            Collections.sort(nums, Collections.reverseOrder());
            return nums.get(0);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2259, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2259,\"name\":\"removeDigit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"123\",\"3\"],\"expected\":\"12\"},{\"inputs\":[\"1231\",\"1\"],\"expected\":\"231\"},{\"inputs\":[\"551\",\"5\"],\"expected\":\"51\"}]}";
}
