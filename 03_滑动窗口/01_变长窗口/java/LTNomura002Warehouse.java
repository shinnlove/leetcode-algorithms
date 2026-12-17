package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

// Nomura002 · 篮球移入连续箱位的最少次数 · Nomura 笔试复盘
// 配套笔记  ../LT_Nomura002_滑动窗口_篮球移入连续箱位的最少次数.md
import java.util.Arrays;

public class LTNomura002Warehouse {
    // 方法一：把“求连续三个球的最小跨度”推广到任意 k，再二分 k。
    public static int solutionBySpan(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;

        // 至少能保留一个球。能保留 k 个球，就一定能保留更少的球。
        int low = 1, high = n;
        while (low < high) {
            // 取上中位数，确保区间只剩两个值且 k 可行时，low 仍能前进。
            int k = low + (high - low + 1) / 2;
            if (canKeep(positions, k)) {
                low = k;
            } else {
                high = k - 1;
            }
        }
        // 找到最多可留在原地的球数，剩下的球各搬一次即可。
        return n - low;
    }

    private static boolean canKeep(int[] positions, int k) {
        int n = positions.length;
        // 排序后看相邻的 k 个球即可。跳过中间的球只会让跨度更大。
        for (int left = 0; left + k <= n; left++) {
            int right = left + k - 1;
            // 两端都占一个箱子，实际需要的箱子数是跨度加一。
            // 只要发现一组跨度 < n，就知道最小跨度也 < n，可以提前返回。
            if (positions[right] - positions[left] < n) {
                return true;
            }
        }
        return false;
    }

    // 方法二：固定目标箱子数 n，直接找一个窗口最多能保留多少个球。
    public static int solution(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;
        int left = 0, maxKept = 0;
        for (int right = 0; right < n; right++) {
            // 加入最右边的球后，若跨度过大，就逐个移出左端的球。
            // 右端以后只会更远，已经移出的左端不会重新变得可行。
            while (positions[right] - positions[left] >= n) {
                left++;
            }
            // 下标差加一得到球数，箱号差加一得到覆盖的箱子数。
            maxKept = Math.max(maxKept, right - left + 1);
        }
        return n - maxKept;
    }

    // 追问：输出每一步的 {源箱号, 目标箱号}，同样不修改原数组。
    public static int[][] movePlan(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;
        int left = 0, kept = 0, start = 1;
        for (int right = 0; right < n; right++) {
            while (positions[right] - positions[left] >= n) {
                left++;
            }
            // 1. 记录第一个最优窗口。若右端越界，向左平移到合法范围。
            if (right - left + 1 > kept) {
                kept = right - left + 1;
                start = Math.min(positions[left], 1_000_000_000 - n + 1);
            }
        }

        // 2. 窗口内的球不动。先将窗口外的球按源箱号写入计划。
        int[][] plan = new int[n - kept][2];
        int k = 0;
        for (int from : positions) {
            if (from < start || from >= start + n) {
                plan[k++][0] = from;
            }
        }

        // 3. 顺序扫描目标区间，跳过已有球的箱子，每个空位只使用一次。
        int i = 0;
        k = 0;
        for (int to = start; to < start + n; to++) {
            while (i < n && positions[i] < to) {
                i++;
            }
            if (i == n || positions[i] != to) {
                plan[k++][1] = to;
            }
        }
        return plan;
    }

    private static void check(int[] A, int expected) {
        int[] original = A.clone();
        int bySpan = solutionBySpan(A);
        if (!Arrays.equals(A, original)) {
            throw new AssertionError("solutionBySpan 修改了输入");
        }
        int byWindow = solution(A);
        if (!Arrays.equals(A, original)) {
            throw new AssertionError("solution 修改了输入");
        }
        if (bySpan != expected || byWindow != expected) {
            throw new AssertionError(Arrays.toString(A) + " 期望 " + expected
                    + "，二分得到 " + bySpan + "，双指针得到 " + byWindow);
        }
    }

    public static void main(String[] args) {
        int[] sample = {6, 4, 1, 7, 10};
        check(sample, 2);
        check(new int[]{1, 3, 8, 10, 12, 13, 17, 19}, 4);
        check(new int[]{2, 5, 9, 14, 15}, 3);
        check(new int[]{2, 5, 9, 13, 15, 17}, 3);
        check(new int[]{2, 7, 9, 11, 15, 17, 18, 21, 22}, 4);
        check(new int[]{2, 1}, 0);
        check(new int[]{1, 3, 5}, 1);
        check(new int[]{1, 2, 4, 5, 7}, 1);
        check(new int[]{42}, 0);
        check(new int[]{1_000_000_000, 1, 999_999_999}, 1);
        check(new int[]{1, 4, 7}, 2);
        // 两端都有球需要移入、已连续、窗口贴近最大箱号。
        if (!Arrays.deepEquals(movePlan(sample), new int[][]{{1, 5}, {10, 8}})
                || movePlan(new int[]{2, 1}).length != 0
                || !Arrays.deepEquals(movePlan(new int[]{1_000_000_000, 1, 999_999_999}),
                        new int[][]{{1, 999_999_998}})) {
            throw new AssertionError("搬移计划不正确");
        }
        System.out.println("两种解法全部测试通过，示例最少搬动 " + solution(sample) + " 次");
    }
}
