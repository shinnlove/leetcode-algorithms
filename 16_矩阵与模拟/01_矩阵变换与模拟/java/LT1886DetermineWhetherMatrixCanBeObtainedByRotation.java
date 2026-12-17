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
 * LeetCode 1886 · 判断矩阵经轮转后是否一致 / Determine Whether Matrix Can Be Obtained By Rotation · Easy
 * 配套笔记  ../LT_1886_矩阵与模拟_判断矩阵经轮转后是否一致.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]],[[1,0],[0,1]]] → true
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #786
 * https://leetcode.cn/problems/determine-whether-matrix-can-be-obtained-by-rotation/
 * 原地比较、直接比较
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1886.Determine%20Whether%20Matrix%20Can%20Be%20Obtained%20By%20Rotation/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/244/a/1886.md
 */
public class LT1886DetermineWhetherMatrixCanBeObtainedByRotation {
    public boolean findRotation(int[][] mat, int[][] target) {
        return new Method1.Solution().findRotation(mat, target);
    }

    public boolean findRotationV2(int[][] mat, int[][] target) {
        return new Method2.Solution().findRotation(mat, target);
    }

    /**
     * 解法 1 · 原地比较
     * 判断 $mat$ 旋转 $0/90/180/270$ 度后是否能得到 $target$。可生成四份新矩阵再比较，但 $n≤ 10$，原地对照即可。 四种旋转把 $(i,j)$ 分别映到 $(i,j)$、 $(j,n-1-i)$、 $(n-1-i,n-1-j)$、 $(n-1-j,i)$。用四位掩码同时检验，某格不匹配则关掉对应位，全部关掉即可提前失败。 我们观察矩阵的轮转规律，发现对于矩阵中的元素 $mat[i][j]$，它在轮转 90 度后会出现在 $mat[j][n-1-i]$ 的位置，在轮转 180 度后会出现在 $mat[n-1-i][n-1-j]$ 的位置，在轮转 270 度后会出现在 $mat[n-1-j][i]$ 的位置。 因此，我们可以用一个整数 $ok$ 来记录当前轮转的状态，初始值为 `0b1111`，表示四种轮转状态都可能。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1886.Determine%20Whether%20Matrix%20Can%20Be%20Obtained%20By%20Rotation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean findRotation(int[][] mat, int[][] target) {
                int n = mat.length;
                int ok = 0b1111;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (mat[i][j] != target[i][j]) {
                            // 样例 1 中，观察本行执行后 ok 的变化（节选）  14 → 10 → 10 → 10。
                            ok &= ~0b0001;
                        }
                        if (mat[j][n - 1 - i] != target[i][j]) {
                            ok &= ~0b0010;
                        }
                        if (mat[n - 1 - i][n - 1 - j] != target[i][j]) {
                            ok &= ~0b0100;
                        }
                        if (mat[n - 1 - j][i] != target[i][j]) {
                            ok &= ~0b1000;
                        }
                        if (ok == 0) {
                            return false;
                        }
                    }
                }
                return ok != 0;
            }
        }
    }

    /**
     * 解法 2 · 直接比较
     * - 时间复杂度：$O(n^2)$，其中 $n$ 是 $mat$ 的行数和列数。 - 空间复杂度：$O(1)$。 顺时针旋转 $90^\circ$ 后，位于 $(i,j)$ 的元素去哪了？ 根据 48 题 我的题解，结论如下： $$ (i,j)\xrightarrow{旋转\ 90^\circ} (j,n-1-i) \xrightarrow{旋转\ 90^\circ} (n-1-i,n-1-j) \xrightarrow{旋转\ 90^\circ} (n-1-j,i) $$ 所以对于 $mat[i][j]$，它需要比较四个位置上的值： - 旋转 $0$ 次：比较 $target[i][j]$。 - 旋转 $1$ 次：比较 $target[j][n-1-i]$。 - 旋转 $2$ 次：比较 $target[n-1-i][n-1-j]$。 - 旋转 $3$ 次：比较 $target[n-1-j][i]$。
     * 每个格子进行常数次邻域检查或旋转映射。时间 O(mn)，直接比较时辅助 O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/244/a/1886.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean findRotation(int[][] mat, int[][] target) {
                int n = mat.length;
                int ok = (1 << 4) - 1; // boolean[] ok = {true, true, true, true};
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        int x = mat[i][j];
                        if (x != target[i][j]) {
                            ok &= ~(1 << 0); // ok[0] = false
                        }
                        if (x != target[j][n - 1 - i]) {
                            ok &= ~(1 << 1); // ok[1] = false
                        }
                        if (x != target[n - 1 - i][n - 1 - j]) {
                            ok &= ~(1 << 2); // ok[2] = false
                        }
                        if (x != target[n - 1 - j][i]) {
                            ok &= ~(1 << 3); // ok[3] = false
                        }
                        if (ok == 0) { // 所有的 ok[i] 都是 false
                            return false;
                        }
                    }
                }
                return true; // 至少有一个 ok[i] 是 true
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(n^2)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1886.%20Determine%20Whether%20Matrix%20Can%20Be%20Obtained%20By%20Rotation
     */
    public static class Method3 {
        public static class Solution {
          public boolean findRotation(int[][] mat, int[][] target) {
            for (int i = 0; i < 4; ++i) {
              if (Arrays.deepEquals(mat, target))
                return true;
              rotate(mat);
            }
            return false;
          }

          private void rotate(int[][] mat) {
            for (int i = 0, j = mat.length - 1; i < j; ++i, --j) {
              int[] temp = mat[i];
              mat[i] = mat[j];
              mat[j] = temp;
            }
            for (int i = 0; i < mat.length; ++i)
              // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
              for (int j = i + 1; j < mat.length; ++j) {
                final int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
              }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1886, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1886,\"name\":\"findRotation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]],[[1,0],[0,1]]],\"expected\":true},{\"inputs\":[[[0,1],[1,1]],[[1,0],[0,1]]],\"expected\":false},{\"inputs\":[[[0,0,0],[0,1,0],[1,1,1]],[[1,1,1],[0,1,0],[0,0,0]]],\"expected\":true}]}";
}
