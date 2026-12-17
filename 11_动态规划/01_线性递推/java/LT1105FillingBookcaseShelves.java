package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 1105 · 填充书架 / Filling Bookcase Shelves · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #1440
 * https://leetcode.cn/problems/filling-bookcase-shelves/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
 */
public class LT1105FillingBookcaseShelves {
    public int minHeightShelves(int[][] books, int shelfWidth) {
        return new Method1.Solution().minHeightShelves(books, shelfWidth);
    }

    /**
     * 解法 1 · 动态规划
     * 每本书可单独开一层，或与前面若干本同层，决策随层划分指数增长。 $n≤ 1000$，可用 $O(n^2)$ 动态规划。 令 $f[i]$ 为摆放前 $i$ 本书的最小总高度。最后一层以 $books[i-1]$ 结尾，自后向前扩张同层书籍并累加宽度，一旦超过 $shelfWidth$ 即可停止；层高取这些书的最大高度，再接上 $f[j-1]$。从后往前枚举同时保证宽度单调增加。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 books 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minHeightShelves(int[][] books, int shelfWidth) {
                int n = books.length;
                int[] f = new int[n + 1];
                for (int i = 1; i <= n; ++i) {
                    int w = books[i - 1][0], h = books[i - 1][1];
                    f[i] = f[i - 1] + h;
                    for (int j = i - 1; j > 0; --j) {
                        w += books[j - 1][0];
                        if (w > shelfWidth) {
                            break;
                        }
                        h = Math.max(h, books[j - 1][1]);
                        f[i] = Math.min(f[i], f[j - 1] + h);
                    }
                }
                return f[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1105, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1105,\"name\":\"minHeightShelves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,3],[2,3],[1,1],[1,1],[1,1],[1,2]],4],\"expected\":6},{\"inputs\":[[[1,3],[2,4],[3,2]],6],\"expected\":4}]}";
}
