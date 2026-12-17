package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

// Nomura001 · 修补道路的最少次数 · Nomura 笔试复盘
// 配套笔记  ../LT_Nomura001_贪心_修补道路的最少次数.md
public class LTNomura001RepairRoad {
    // 方案一，沿用模拟修路的思路。只复制一次，时间 O(n)，额外空间 O(n)。
    public static int solutionByPainting(String s) {
        char[] road = s.toCharArray();
        int n = road.length;
        int patches = 0;
        for (int i = 0; i < n; i++) {
            if (road[i] != 'X') {
                continue;
            }

            // 起点最晚是 n - 3，保证每次实际改写路面内连续三格。
            int start = Math.min(i, n - 3);
            for (int j = start; j < start + 3; j++) {
                road[j] = '.';
            }
            patches++;
        }
        return patches;
    }

    // 方案二，直接跳过修好的路段。时间 O(n)，额外空间 O(1)。
    public static int solution(String s) {
        int n = s.length();
        int patches = 0;
        int i = 0;

        // 每轮开始时，下标 i 左边的所有坑都已修好。
        while (i < n) {
            if (s.charAt(i) == '.') {
                // 好路不需要补丁，继续检查下一格。
                i++;
            } else {
                // 当前是最左边未修的坑。补丁向右尽量多覆盖两格。
                patches++;
                // 若不足三格，实际补丁贴着路尾铺。跳出范围即可结束扫描。
                i += 3;
            }
        }
        return patches;
    }

    private static void check(String road, int expected) {
        int painted = solutionByPainting(road);
        int actual = solution(road);
        if (painted != expected || actual != expected) {
            throw new AssertionError("length " + road.length()
                    + ", expected " + expected
                    + ", painting " + painted + ", jump " + actual);
        }
    }

    public static void main(String[] args) {
        check(".X..X", 2);
        check("X.XXXXX.X.", 3);
        check("XX.XXX..", 2);
        check("XXXX", 2);
        check("...", 0);
        check("..X", 1);
        check("X.X", 1);
        check("...XX", 1);
        check("XXX", 1);

        // 十万格全是坑，前 33333 块覆盖 99999 格，还剩一格。
        char[] road = new char[100000];
        java.util.Arrays.fill(road, 'X');
        check(new String(road), 33334);
        System.out.println("Nomura001 OK | .X..X -> painting " + solutionByPainting(".X..X")
                + ", jump " + solution(".X..X"));
    }
}
