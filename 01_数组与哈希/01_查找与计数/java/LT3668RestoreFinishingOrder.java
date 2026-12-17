package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 3668 · 重排完成顺序 / Restore Finishing Order · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1767
 * https://leetcode.cn/problems/restore-finishing-order/
 * 自定义排序、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
 */
public class LT3668RestoreFinishingOrder {
    public int[] recoverOrder(int[] order, int[] friends) {
        return new Method1.Solution().recoverOrder(order, friends);
    }

    public int[] recoverOrderV2(int[] order, int[] friends) {
        return new Method2.Solution().recoverOrder(order, friends);
    }

    /**
     * 解法 1 · 自定义排序
     * $friends$ 是 $order$ 的子序列，要按完赛顺序输出这些好友。 $n≤ 100$，可建 ID 到名次的映射再排序。 字典 $d[x]=i$ 记录完赛名次，对 $friends$ 按 $d[x]$ 排序。 映射保证比较只依赖名次而非 ID 大小。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 order 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] recoverOrder(int[] order, int[] friends) {
                int n = order.length;
                int[] d = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    d[order[i]] = i;
                }
                return Arrays.stream(friends)
                    .boxed()
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    .sorted((a, b) -> d[a] - d[b])
                    .mapToInt(Integer::intValue)
                    .toArray();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] recoverOrder(int[] order, int[] friends) {
                int n = order.length;
                boolean[] isFriend = new boolean[n + 1];
                for (int x : friends) {
                    isFriend[x] = true;
                }

                int[] ans = new int[friends.length];
                int idx = 0;
                for (int x : order) {
                    if (isFriend[x]) {
                        ans[idx++] = x;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3668.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] recoverOrder(int[] order, int[] friends) {
            Set<Integer> friendSet = new HashSet<>();
            for (int friend : friends) {
                friendSet.add(friend);
            }
            int[] res = new int[friends.length];
            int i = 0;
            for (int j = 0; j < order.length; j++) {
                if (friendSet.contains(order[j])) {
                    res[i++] = order[j];
                }
            }
            return res;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3668, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3668,\"name\":\"recoverOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2,5,4],[1,3,4]],\"expected\":[3,1,4]},{\"inputs\":[[1,4,5,3,2],[2,5]],\"expected\":[5,2]}]}";
}
