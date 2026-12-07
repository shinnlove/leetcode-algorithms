package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 765 · 情侣牵手 / Couples Holding Hands · Hard
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1319
 * https://leetcode.cn/problems/couples-holding-hands/
 * 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
 */
public class LT0765CouplesHoldingHands {
    public int minSwapsCouples(int[] row) {
        return new Method1.Solution().minSwapsCouples(row);
    }

    /**
     * 解法 1 · 并查集
     * 情侣两两相邻入座，求最少交换。 $n$ 对情侣，模拟交换可行，但交换次数等于「错坐」连通块的结构。 把一对座位上的两个人映射成情侣编号后，若两对坐在一起则这两对进入同一置换。大小为 $y$ 的环需要 $y-1$ 次交换。 并查集合并每对座位上的情侣编号，答案为对数减去连通块数。
     * 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 α(n) 为阿克曼函数的反函数，可以认为是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int minSwapsCouples(int[] row) {
                int n = row.length >> 1;
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int i = 0; i < n << 1; i += 2) {
                    int a = row[i] >> 1, b = row[i + 1] >> 1;
                    p[find(a)] = find(b);
                }
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    if (i == find(i)) {
                        --ans;
                    }
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(765, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":765,\"name\":\"minSwapsCouples\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2,1,3]],\"expected\":1},{\"inputs\":[[3,2,0,1]],\"expected\":0}]}";
}
