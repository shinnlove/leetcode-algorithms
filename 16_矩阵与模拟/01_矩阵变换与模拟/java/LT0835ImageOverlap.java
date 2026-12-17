package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 835 · 图像重叠 / Image Overlap · Medium
 * 配套笔记  ../LT_0835_矩阵与模拟_图像重叠.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,0],[0,1,0]],[[0,0,0],[0,1,1],[0,0,1]]] → 3
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #610
 * https://leetcode.cn/problems/image-overlap/
 * 枚举、暴力枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
 */
public class LT0835ImageOverlap {
    public int largestOverlap(int[][] img1, int[][] img2) {
        return new Method1.Solution().largestOverlap(img1, img2);
    }

    public int largestOverlapV2(int[][] img1, int[][] img2) {
        return new Method2.Solution().largestOverlap(img1, img2);
    }

    /**
     * 解法 1 · 枚举
     * 将 $img1$ 平移后与 $img2$ 重叠的 $1$ 的个数取最大。 $n≤ 30$，枚举平移量再逐格比较可行，但可改为只枚举两图中 $1$ 的点对。 一对 $1$ 决定一个平移向量，用计数器统计每个向量出现次数，最大值即最大重叠。全零时计数器为空，返回 $0$。 我们可以枚举 $img1$ 和 $img2$ 的每个 $1$ 的位置，分别记为 $(i, j)$ 和 $(h, k)$。然后我们计算得到偏移量 $(i - h, j - k)$，记为 $(dx, dy)$，用哈希表 $cnt$ 记录每个偏移量出现的次数。最后我们遍历哈希表 $cnt$，找到出现次数最多的偏移量，即为答案。
     * 时间复杂度 O(n^4)，空间复杂度 O(n^2)。其中 n 是 img1 的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestOverlap(int[][] img1, int[][] img2) {
                // 将 img1 平移后与 img2 重叠的 1 的个数取最大。 n\le 30，枚举平移量再逐格比较可行，但可改为只枚举两图中 1 的点对。 一对 1 决定一个平移向量，用计数器统计每个向量出现次数，最大值即最大重叠。全零时计数器为空，返回 0。
                int n = img1.length;
                Map<List<Integer>, Integer> cnt = new HashMap<>();
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (img1[i][j] == 1) {
                            for (int h = 0; h < n; ++h) {
                                for (int k = 0; k < n; ++k) {
                                    if (img2[h][k] == 1) {
                                        List<Integer> t = Arrays.asList(i - h, j - k);
                                        // cnt 用 t 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                                        ans = Math.max(ans, cnt.merge(t, 1, Integer::sum));
                                    }
                                }
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 暴力枚举
     * 为方便描述，把 $img_1$ 简记为 $A$，把 $img_2$ 简记为 $B$。 如果把 $A$ 向下移动 $x$ 个单位，向右移动 $y$ 个单位（向上/向左则 $x,y$ 为负），那么 $A_{i,j}$ 对应着 $B_{i+x,\,j+y}$。例如，把 $A$ 向下移动 $1$ 个单位，向右移动 $1$ 个单位，那么 $A_{0,0}$ 对应 $B_{1,1}$。
     * 枚举位移并对照重叠格子，n×n 图像时间 O(n⁴)，额外空间 O(1)，若存点坐标则占 O(n²)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
     */
    public static class Method2 {
        public static class Solution {
            public int largestOverlap(int[][] img1, int[][] img2) {
                int n = img1.length;
                int ans = 0;
                for (int dx = 1 - n; dx < n; dx++) {
                    for (int dy = 1 - n; dy < n; dy++) {
                        int cnt1 = 0;
                        for (int i = Math.max(-dx, 0); i < Math.min(n - dx, n); i++) {
                            for (int j = Math.max(-dy, 0); j < Math.min(n - dy, n); j++) {
                                // 两个数都是 1，才能让 cnt1 增加 1
                                cnt1 += img1[i][j] * img2[i + dx][j + dy];
                            }
                        }
                        // ans 是滚动维护的历史最大值。新候选 cnt1 不能改进时保留原值。
                        ans = Math.max(ans, cnt1);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 位掩码
     * 枚举位移并对照重叠格子，n×n 图像时间 O(n⁴)，额外空间 O(1)，若存点坐标则占 O(n²)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0835_image_overlap/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int largestOverlap(int[][] img1, int[][] img2) {
                int[] bits1 = bitwise(img1);
                int[] bits2 = bitwise(img2);
                int n = img1.length;
                int res = 0;
                for (int hori = -1 * n + 1; hori < n; hori++) {
                    for (int veti = -1 * n + 1; veti < n; veti++) {
                        int curOverLapping = 0;
                        if (veti < 0) {
                            for (int i = -1 * veti; i < n; i++) {
                                if (hori < 0) {
                                    curOverLapping +=
                                            Integer.bitCount(
                                                    (bits1[i] << -1 * hori) & bits2[i - -1 * veti]);
                                } else {
                                    curOverLapping +=
                                            Integer.bitCount((bits1[i] >> hori) & bits2[i - -1 * veti]);
                                }
                            }
                        } else {
                            for (int i = 0; i < n - veti; i++) {
                                if (hori < 0) {
                                    curOverLapping +=
                                            Integer.bitCount((bits1[i] << -1 * hori) & bits2[veti + i]);
                                } else {
                                    curOverLapping +=
                                            Integer.bitCount((bits1[i] >> hori) & bits2[veti + i]);
                                }
                            }
                        }
                        // 1. res 是滚动维护的历史最大值。新候选 curOverLapping 不能改进时保留原值。
                        res = Math.max(res, curOverLapping);
                    }
                }
                return res;
            }

            private int[] bitwise(int[][] img) {
                int[] bits = new int[img.length];
                for (int i = 0; i < img.length; i++) {
                    int cur = 0;
                    for (int j = 0; j < img[0].length; j++) {
                        // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  1 → 3 → 6 → 0。
                        cur = cur * 2 + img[i][j];
                    }
                    bits[i] = cur;
                }
                return bits;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(835, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":835,\"name\":\"largestOverlap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0],[0,1,0],[0,1,0]],[[0,0,0],[0,1,1],[0,0,1]]],\"expected\":3},{\"inputs\":[[[1]],[[1]]],\"expected\":1},{\"inputs\":[[[0]],[[0]]],\"expected\":0}]}";
}
