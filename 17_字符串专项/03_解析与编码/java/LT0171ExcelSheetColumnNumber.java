package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 171 · Excel 表列序号 / Excel Sheet Column Number · Easy
 * 配套笔记  ../LT_0171_字符串专项_Excel_表列序号.md
 * 手算样例 1（参数列表 → 参考结果）  ["A"] → 1
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #665
 * https://leetcode.cn/problems/excel-sheet-column-number/
 * 进制转换
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md
 */
public class LT0171ExcelSheetColumnNumber {
    public int titleToNumber(String columnTitle) {
        return new Method1.Solution().titleToNumber(columnTitle);
    }

    /**
     * 解法 1 · 进制转换
     * 列名转序号，是 $168$ 的逆过程：每位是 $1\ldots 26$ 的 $26$ 进制。从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。 Excel 表格中的列名称是一种 26 进制的表示方法。例如，"AB" 表示的列序号是 $1 × 26 + 2 = 28$。 因此，我们可以遍历字符串 `columnTitle`，将每个字符转换为对应的数值，然后计算结果即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 columnTitle 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int titleToNumber(String columnTitle) {
                int ans = 0;
                for (int i = 0; i < columnTitle.length(); ++i) {
                    ans = ans * 26 + (columnTitle.charAt(i) - 'A' + 1);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(171, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":171,\"name\":\"titleToNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"A\"],\"expected\":1},{\"inputs\":[\"AB\"],\"expected\":28},{\"inputs\":[\"ZY\"],\"expected\":701}]}";
}
