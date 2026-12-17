package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

// Nomura003 · 平衡双色棋盘的最少替换次数 · Nomura 笔试复盘
// 配套笔记  ../LT_Nomura003_贪心_平衡双色棋盘的最少替换次数.md
public class LTNomura003BalanceBoard {
    // 推荐写法。用必填次数和第一行的差值直接计算最优解。
    public static int solution(String row1, String row2) {
        int forced = 0; // 只有一个问号的列，每列必须填一格
        int free = 0;   // 两格都是问号的列，可以留空
        int diff = 0;   // 按列补完必填格后，第一行的红格数减白格数

        for (int i = 0; i < row1.length(); i++) {
            char top = row1.charAt(i);
            char bottom = row2.charAt(i);

            // 1. 两格都空时，本列已经平衡，先保留给最后调节行差值。
            if (top == '?' && bottom == '?') {
                free++;
                continue;
            }

            // 2. 排除双问号后，两个字符相等只能是 RR 或 WW，无法修改。
            if (top == bottom) {
                return -1;
            }

            // 3. 单问号必须补成另一种颜色。只需推断上格的最终颜色。
            if (top == '?') {
                top = bottom == 'R' ? 'W' : 'R';
                forced++;
            } else if (bottom == '?') {
                forced++;
            }

            // 4. 此列上下颜色相反，第二行的差值始终是第一行的相反数。
            diff += top == 'R' ? 1 : -1;
        }

        // 5. 启用一个空列必须同时填两格，且最多消除 1 点行差值。
        int need = Math.abs(diff);
        return need > free ? -1 : forced + 2 * need;
    }

    // 保留逐行计数的思路。先数原来的问号，再减掉最后可以留下的问号。
    public static int solutionByCounts(String row1, String row2) {
        int initialQuestionsTop = 0, initialQuestionsBottom = 0;
        int topRed = 0, topWhite = 0, bottomRed = 0, bottomWhite = 0;
        int free = 0;

        for (int i = 0; i < row1.length(); i++) {
            char top = row1.charAt(i);
            char bottom = row2.charAt(i);

            // 1. 先统计原始问号，避免漏掉接下来被强制填色的那一格。
            if (top == '?') {
                initialQuestionsTop++;
            }
            if (bottom == '?') {
                initialQuestionsBottom++;
            }

            // 2. 保留空列，拒绝固定同色列，补出单问号列的唯一合法颜色。
            if (top == '?' && bottom == '?') {
                free++;
                continue;
            }
            if (top == bottom) {
                return -1;
            }
            if (top == '?') {
                top = bottom == 'R' ? 'W' : 'R';
            } else if (bottom == '?') {
                bottom = top == 'R' ? 'W' : 'R';
            }

            // 3. 此时两个格子都有颜色，分别记录两行的红白数量。
            if (top == 'R') {
                topRed++;
            } else {
                topWhite++;
            }
            if (bottom == 'R') {
                bottomRed++;
            } else {
                bottomWhite++;
            }
        }

        // 4. 空列在每行各提供一个空格。补齐红白差值后，其余空格可保留。
        int remainingTop = free - Math.abs(topWhite - topRed);
        int remainingBottom = free - Math.abs(bottomWhite - bottomRed);
        if (remainingTop < 0 || remainingBottom < 0) {
            return -1;
        }

        // 5. 每行填色次数 = 该行原有问号数 - 最终保留问号数。
        return (initialQuestionsTop - remainingTop)
                + (initialQuestionsBottom - remainingBottom);
    }

    private static void check(String row1, String row2, int expected) {
        int actual = solution(row1, row2);
        int byCounts = solutionByCounts(row1, row2);
        if (actual != expected || byCounts != expected) {
            throw new AssertionError(row1 + " / " + row2 + " expected "
                    + expected + ", solution=" + actual + ", solutionByCounts=" + byCounts);
        }
    }

    public static void main(String[] args) {
        // 题目给出的五组样例。
        check("W?WR?", "R??W?", 3);
        check("R?R??", "??W??", 5);
        check("RR?", "?R?", -1);
        check("WWW??", "RRR??", -1);
        check("?RW?WR", "?WR?RW", 0);
        System.out.println("Sample: " + solution("W?WR?", "R??W?"));

        // 单列、全部留空、上下各有一格必填、空列刚好够用、固定同色。
        check("?", "?", 0);
        check("R", "W", -1);
        check("???", "???", 0);
        check("?W", "W?", 2);
        check("R?", "W?", 2);
        check("W?", "R?", 2);
        check("W", "W", -1);
        System.out.println("All 12 tests passed for both solutions.");
    }
}
