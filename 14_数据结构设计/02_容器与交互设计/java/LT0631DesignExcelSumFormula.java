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
 * LeetCode 631 · 设计 Excel 求和公式 / Design Excel Sum Formula · Hard
 * 配套笔记  ../LT_0631_数据结构设计_设计_Excel_求和公式.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1431
 * https://leetcode.cn/problems/design-excel-sum-formula/
 * 哈希集合
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/631.%20Design%20Excel%20Sum%20Formula
 */
public class LT0631DesignExcelSumFormula {
    /**
     * 解法 1 · 哈希集合
     * 时间 Constructor: O(height · width) set(row: int, column: chr, val: int) get(row: int, column: chr): O(1) sum(row: int, column: chr, numbers: list[str]): O(／numbers／)，空间 O(height · width)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/631.%20Design%20Excel%20Sum%20Formula
     */
    public static class Method1 {
        public static class Cell {
          public int val = 0;
          public Map<Integer, Integer> posCount = new HashMap<>(); // {pos, count}
          public Cell(int val, Map<Integer, Integer> posCount) {
            this.val = val;
            this.posCount = posCount;
          }
        }

        public static class Excel {
          public Excel(int height, char width) {
            this.width = width;
            this.sheet = new Cell[height][width];

            for (int i = 0; i < height; ++i)
              for (int j = 0; j < width; ++j)
                sheet[i][j] = new Cell(0, null);
          }

          public void set(int row, char column, int val) {
            sheet[row - 1][column - 'A'] = new Cell(val, null);
          }

          public int get(int row, char column) {
            Cell cell = sheet[row - 1][column - 'A'];
            if (cell.posCount == null)
              return cell.val;

            int val = 0;
            for (Map.Entry<Integer, Integer> entry : cell.posCount.entrySet()) {
              final int pos = entry.getKey();
              final int count = entry.getValue();
              val += get(pos / width + 1, (char) ((pos % width) + 'A')) * count;
            }
            return val;
          }

          public int sum(int row, char column, String[] numbers) {
            sheet[row - 1][column - 'A'].posCount = parse(numbers);
            return get(row, column);
          }

          private int width;
          private Cell[][] sheet;

          private Map<Integer, Integer> parse(String[] numbers) {
            Map<Integer, Integer> count = new HashMap<>();

            for (final String s : numbers) {
              Pair<String, String> tokens = parse(s);
              final int startRow = Integer.parseInt(tokens.getKey().substring(1));
              final char startCol = tokens.getKey().charAt(0);
              final int endRow = Integer.parseInt(tokens.getValue().substring(1));
              final char endCol = tokens.getValue().charAt(0);
              for (int i = startRow - 1; i < endRow; ++i)
                for (int j = startCol - 'A'; j < endCol - 'A' + 1; ++j)
                  // count 用 i * width + j 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                  count.merge(i * width + j, 1, Integer::sum);
            }

            return count;
          }

          private Pair<String, String> parse(final String s) {
            if (!s.contains(":"))
              return new Pair<>(s, s);

            String[] tokens = s.split(":");
            return new Pair<>(tokens[0], tokens[1]);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(631, new Class<?>[]{Method1.Excel.class}, CASES);
    }

    private static final String CASES = "{\"id\":631,\"name\":\"Excel\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Excel\",\"set\",\"sum\",\"set\",\"get\"],[[3,\"C\"],[1,\"A\",2],[3,\"C\",[\"A1\",\"A1:B2\"]],[2,\"B\",2],[3,\"C\"]]],\"expected\":[null,null,4,null,6]}]}";
}
