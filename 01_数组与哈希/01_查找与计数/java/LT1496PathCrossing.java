package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1496 · 判断路径是否相交 / Path Crossing · Easy
 * 配套笔记  ../LT_1496_数组与哈希_判断路径是否相交.md
 * 手算样例 1（参数列表 → 参考结果）  ["NES"] → false
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1220
 * https://leetcode.cn/problems/path-crossing/
 * 哈希表、哈希集合、哈希集合 (Custom Hash)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1496.Path%20Crossing/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-crossing.md
 */
public class LT1496PathCrossing {
    public boolean isPathCrossing(String path) {
        return new Method1.Solution().isPathCrossing(path);
    }

    public boolean isPathCrossingV2(String path) {
        return new Method2.Solution().isPathCrossing(path);
    }

    public boolean isPathCrossingV3(String path) {
        return new Method3.Solution().isPathCrossing(path);
    }

    /**
     * 解法 1 · 哈希表
     * $|path|≤ 10^4$，模拟行走并把访问过的格点放入集合。若下一步已在集合中则路径相交。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 path 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1496.Path%20Crossing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPathCrossing(String path) {
                int i = 0, j = 0;
                Set<Integer> vis = new HashSet<>();
                vis.add(0);
                for (int k = 0, n = path.length(); k < n; ++k) {
                    switch (path.charAt(k)) {
                        case 'N' -> --i;
                        case 'S' -> ++i;
                        case 'E' -> ++j;
                        case 'W' -> --j;
                    }
                    int t = i * 20000 + j;
                    if (!vis.add(t)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * We start at the origin and follow the path character by character. At each step, we move in the indicated direction. The path crosses itself if we visit a position we've been to before. A hash set provides O(1) lookups to check if a coordinate has been visited.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-crossing.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPathCrossing(String path) {
                Set<String> visit = new HashSet<>();
                int x = 0, y = 0;
                visit.add(x + "," + y);

                for (char c : path.toCharArray()) {
                    if (c == 'N') y++;
                    else if (c == 'S') y--;
                    else if (c == 'E') x++;
                    else if (c == 'W') x--;

                    // 样例 1 中，观察本行执行后 pos 的变化（节选）  "0,1" → "1,1" → "1,0"。
                    String pos = x + "," + y;
                    if (visit.contains(pos)) return true;
                    visit.add(pos);
                }

                return false;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合 (Custom Hash)
     * Instead of storing coordinates as strings or tuples, we can encode them into a single integer. By shifting one coordinate (e.g., `x << 32`) and adding the other, we create a unique hash for each position. This can improve performance by avoiding string concatenation overhead.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-crossing.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isPathCrossing(String path) {
                Set<Long> visit = new HashSet<>();
                int x = 0, y = 0;
                visit.add(hash(x, y));

                for (char c : path.toCharArray()) {
                    if (c == 'N') y++;
                    else if (c == 'S') y--;
                    else if (c == 'E') x++;
                    else if (c == 'W') x--;

                    // 样例 1 中，观察本行执行后 pos 的变化（节选）  1 → 4294967297 → 4294967296。
                    long pos = hash(x, y);
                    if (visit.contains(pos)) return true;
                    visit.add(pos);
                }

                return false;
            }

            private long hash(long x, long y) {
                return (x << 32) + y;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1496, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1496,\"name\":\"isPathCrossing\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"NES\"],\"expected\":false},{\"inputs\":[\"NESWW\"],\"expected\":true}]}";
}
