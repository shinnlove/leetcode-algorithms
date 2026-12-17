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
 * LeetCode 2337 · 移动片段得到字符串 / Move Pieces to Obtain a String · Medium
 * 配套笔记  ../LT_2337_双指针_移动片段得到字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["_L__R__R_","L______RR"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #513
 * https://leetcode.cn/problems/move-pieces-to-obtain-a-string/
 * 双指针、题解实现、Queue
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
 */
public class LT2337MovePiecesToObtainAString {
    public boolean canChange(String start, String target) {
        return new Method1.Solution().canChange(start, target);
    }

    public boolean canChangeV2(String start, String target) {
        return new Method2.Solution().canChange(start, target);
    }

    public boolean canChangeV3(String start, String target) {
        return new Method3.Solution().canChange(start, target);
    }

    /**
     * 解法 1 · 双指针
     * `L` 只能左移、`R` 只能右移，且二者不能穿过对方。 $n ≤ 10^5$，模拟逐步移动过慢。去掉空位后，两串的字母序列必须相同。 抽出非 `_` 字符及其下标。对应字母不同则失败；`L` 的起点不能在目标右侧，`R` 不能在目标左侧。 替换操作实际上是将 `L` 往左移动（`L` 左边为 `_` 时才能移动），`R` 往右移动（`R` 右边是 `_` 时才能移动），但 `L` 无法穿过 `R`。所以，如果去掉 `start` 和 `target` 中的所有 `_`，剩下的字符应该是相同的，否则返回 `false`。 我们使用双指针 $i$ 和 $j$ 从头到尾遍历 `start` 和 `target`： - 如果当前字符为 `L` 且 $i\lt j$，那么这个 `L` 无法向右移动，返回 `false`； - 如果当前字符为 `R` 且 $i\gt j$，那么这个 `R` 无法向左移动，返回 `false`。
     * 时间复杂度 O(n)。其中 n 表示字符串 start 或 target 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canChange(String start, String target) {
                // L 只能左移、R 只能右移，且二者不能穿过对方。 n \le 10^5，模拟逐步移动过慢。去掉空位后，两串的字母序列必须相同。 抽出非 _ 字符及其下标。对应字母不同则失败；L 的起点不能在目标右侧，R 不能在目标左侧。
                List<int[]> a = f(start);
                List<int[]> b = f(target);
                if (a.size() != b.size()) {
                    return false;
                }
                for (int i = 0; i < a.size(); ++i) {
                    int[] x = a.get(i);
                    int[] y = b.get(i);
                    if (x[0] != y[0]) {
                        return false;
                    }
                    if (x[0] == 1 && x[1] < y[1]) {
                        return false;
                    }
                    if (x[0] == 2 && x[1] > y[1]) {
                        return false;
                    }
                }
                return true;
            }

            private List<int[]> f(String s) {
                List<int[]> res = new ArrayList<>();
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == 'L') {
                        res.add(new int[] {1, i});
                    } else if (s.charAt(i) == 'R') {
                        res.add(new int[] {2, i});
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 方法一先物化两份位置列表。双指针同步跳过 `_`，在原串上做同一组下标比较，省去额外数组，逻辑不变。
     * 两条读指针单调前进。时间 O(n+m)，辅助 O(1)，n、m 是两路输入规模。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canChange(String start, String target) {
                int n = start.length();
                int i = 0, j = 0;
                while (true) {
                    while (i < n && start.charAt(i) == '_') {
                        ++i;
                    }
                    while (j < n && target.charAt(j) == '_') {
                        ++j;
                    }
                    if (i == n && j == n) {
                        return true;
                    }
                    if (i == n || j == n || start.charAt(i) != target.charAt(j)) {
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
     * 解法 3 · Queue
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canChange(String start, String target) {
                int n = start.length();
                Queue<Integer> startQ = new LinkedList<>();
                Queue<Integer> targetQ = new LinkedList<>();
                for (int i = 0; i < n; i++) {
                    if (start.charAt(i) != '_') {
                        startQ.offer(i);
                    }
                    if (target.charAt(i) != '_') {
                        // 样例 1 中，观察本行执行后 targetQ 的变化（节选）  [0] → [0,7] → [0,7,8]。
                        targetQ.offer(i);
                    }
                }

                if (startQ.size() != targetQ.size()) {
                    return false;
                }

                while (!startQ.isEmpty()) {
                    int i = startQ.poll();
                    int j = targetQ.poll();
                    char c = start.charAt(i);
                    if (c != target.charAt(j)) {
                        return false;
                    }
                    if (c == 'L' && i < j) {
                        return false;
                    }
                    if (c == 'R' && i > j) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2337, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2337,\"name\":\"canChange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"_L__R__R_\",\"L______RR\"],\"expected\":true},{\"inputs\":[\"R_L_\",\"__LR\"],\"expected\":false},{\"inputs\":[\"_R\",\"R_\"],\"expected\":false}]}";
}
