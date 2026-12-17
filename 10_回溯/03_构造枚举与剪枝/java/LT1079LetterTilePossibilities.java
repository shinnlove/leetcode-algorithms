package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.Arrays;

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
 * LeetCode 1079 · 活字印刷 / Letter Tile Possibilities · Medium
 * 配套笔记  ../LT_1079_回溯_活字印刷.md
 * 手算样例 1（参数列表 → 参考结果）  ["AAB"] → 8
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1134
 * https://leetcode.cn/problems/letter-tile-possibilities/
 * 计数 + 回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1079.Letter%20Tile%20Possibilities/README.md
 */
public class LT1079LetterTilePossibilities {
    public int numTilePossibilities(String tiles) {
        return new Method1.Solution().numTilePossibilities(tiles);
    }

    /**
     * 解法 1 · 计数 + 回溯
     * 以 dfs(cnt) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 不同序列由字母的可重排列组成， $n≤ 7$，全排列规模可接受，但相同字母会重复计数。应按剩余次数搜索而非按位置。 $dfs(cnt)$ 枚举当前还剩正数的字母，选用一次后递归，每次选用都对应一个非空序列。 回溯加减计数，入口对整袋字母的频次调用一次。
     * 时间复杂度 O(nn!)，空间复杂度 O(n)。其中 n 为字母种类数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1079.Letter%20Tile%20Possibilities/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numTilePossibilities(String tiles) {
                int[] cnt = new int[26];
                for (char c : tiles.toCharArray()) {
                    ++cnt[c - 'A'];
                }
                return dfs(cnt);
            }

            private int dfs(int[] cnt) {
                int res = 0;
                for (int i = 0; i < cnt.length; ++i) {
                    if (cnt[i] > 0) {
                        ++res;
                        --cnt[i];
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 1 → 4。
                        res += dfs(cnt);
                        ++cnt[i];
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 2 · 排序、递归
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1079_letter_tile_possibilities/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int count;

            public int numTilePossibilities(String tiles) {
                count = 0;
                char[] chars = tiles.toCharArray();
                // 1. 直接重排 chars 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(chars);
                boolean[] visited = new boolean[chars.length];
                dfs(chars, 0, visited);
                return count;
            }

            private void dfs(char[] chars, int length, boolean[] visited) {
                if (length == chars.length) {
                    return;
                }
                for (int i = 0; i < chars.length; i++) {
                    if (visited[i] || i - 1 >= 0 && chars[i] == chars[i - 1] && !visited[i - 1]) {
                        continue;
                    }
                    count++;
                    // 2. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    visited[i] = true;
                    dfs(chars, length + 1, visited);
                    visited[i] = false;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1079, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1079,\"name\":\"numTilePossibilities\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"AAB\"],\"expected\":8},{\"inputs\":[\"AAABBC\"],\"expected\":188},{\"inputs\":[\"V\"],\"expected\":1}]}";
}
