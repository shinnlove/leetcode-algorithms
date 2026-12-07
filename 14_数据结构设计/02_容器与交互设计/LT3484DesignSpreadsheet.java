package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 3484 · 设计电子表格 / Design Spreadsheet · Medium
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1816
 * https://leetcode.cn/problems/design-spreadsheet/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
 */
public class LT3484DesignSpreadsheet {
    /**
     * 解法 1 · 哈希表
     * 单元格按引用读写，公式固定为 $=X+Y$，其中 $X,Y$ 是引用或整数。调用次数 $10^4$，用哈希表即可，不必开完整网格。 未赋值的引用视为 $0$，重置即删除键。 $getValue$ 去掉等号后按 $+$ 拆开：数字段直接转换，引用段用 $d.get(cell,0)$。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为公式的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
     */
    public static class Method1 {
        public static class Spreadsheet {
            private Map<String, Integer> d = new HashMap<>();

            public Spreadsheet(int rows) {
            }

            public void setCell(String cell, int value) {
                d.put(cell, value);
            }

            public void resetCell(String cell) {
                d.remove(cell);
            }

            public int getValue(String formula) {
                int ans = 0;
                for (String cell : formula.substring(1).split("\\+")) {
                    ans += Character.isDigit(cell.charAt(0)) ? Integer.parseInt(cell)
                                                             : d.getOrDefault(cell, 0);
                }
                return ans;
            }
        }

        /**
         * Your Spreadsheet object will be instantiated and called as such:
         * Spreadsheet obj = new Spreadsheet(rows);
         * obj.setCell(cell,value);
         * obj.resetCell(cell);
         * int param_3 = obj.getValue(formula);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(3484, new Class<?>[]{Method1.Spreadsheet.class}, CASES);
    }

    private static final String CASES = "{\"id\":3484,\"name\":\"Spreadsheet\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Spreadsheet\",\"getValue\",\"setCell\",\"getValue\",\"setCell\",\"getValue\",\"resetCell\",\"getValue\"],[[3],[\"=5+7\"],[\"A1\",10],[\"=A1+6\"],[\"B2\",15],[\"=A1+B2\"],[\"A1\"],[\"=A1+B2\"]]],\"expected\":[null,12,null,16,null,25,null,15]}]}";
}
