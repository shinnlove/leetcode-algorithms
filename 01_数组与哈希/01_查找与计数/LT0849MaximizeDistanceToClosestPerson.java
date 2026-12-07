package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.TreeSet;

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
 * LeetCode 849 · 到最近的人的最大距离 / Maximize Distance to Closest Person · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1231
 * https://leetcode.cn/problems/maximize-distance-to-closest-person/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
 */
public class LT0849MaximizeDistanceToClosestPerson {
    public int maxDistToClosest(int[] seats) {
        return new Method1.Solution().maxDistToClosest(seats);
    }

    /**
     * 解法 1 · 一次遍历
     * 在空座位中选一个，最大化到最近有人座位的距离。端点空位的距离是到第一个/最后一个有人座位的距离，中间空段的最佳位置在段中点。 一次遍历记录首尾有人下标及相邻有人座位的最大间隔。答案取「最左空段、最右空段、中间间隔的一半」三者最大。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 seats 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDistToClosest(int[] seats) {
                int first = -1, last = -1;
                int d = 0, n = seats.length;
                for (int i = 0; i < n; ++i) {
                    if (seats[i] == 1) {
                        if (last != -1) {
                            d = Math.max(d, i - last);
                        }
                        if (first == -1) {
                            first = i;
                        }
                        last = i;
                    }
                }
                return Math.max(d / 2, Math.max(first, n - last - 1));
            }
        }
    }


    /**
     * 解法 2 · 有序索引、递归调用实现
     * 代码使用有序索引、递归调用。 完整实现位于本题的 Java 文件。返回处 `return maxDist` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_849.java
     */
    public static class Method2 {
        public static class Solution {
        int maxDist = 0;

        public int maxDistToClosest(int[] seats) {
            for (int i = 0; i < seats.length; i++) {
                if (seats[i] == 0) {
                    extend(seats, i);
                }
            }
            return maxDist;
        }

        private void extend(int[] seats, int position) {
            int left = position - 1;
            int right = position + 1;
            int leftMinDistance = 1;
            while (left >= 0) {
                if (seats[left] == 0) {
                    leftMinDistance++;
                    left--;
                } else {
                    break;
                }
            }
            int rightMinDistance = 1;
            while (right < seats.length) {
                if (seats[right] == 0) {
                    rightMinDistance++;
                    right++;
                } else {
                    break;
                }
            }
            int maxReach = 0;
            if (position == 0) {
                maxReach = rightMinDistance;
            } else if (position == seats.length - 1) {
                maxReach = leftMinDistance;
            } else {
                maxReach = Math.min(leftMinDistance, rightMinDistance);
            }
            maxDist = Math.max(maxDist, maxReach);
        }

        }
    }


    /**
     * 解法 3 · 有序索引实现
     * 代码使用有序索引。 完整实现位于本题的 Java 文件。返回处 `return maxDistance` 给出了这一版最终取值的位置。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_849.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * my completely original solution on 9/13/2021.
         */
        public int maxDistToClosest(int[] seats) {
            int maxDistance = 0;
            TreeSet<Integer> treeMap = new TreeSet<>();
            for (int i = 0; i < seats.length; i++) {
                if (seats[i] == 1) {
                    treeMap.add(i);
                }
            }
            for (int i = 0; i < seats.length; i++) {
                if (seats[i] == 0) {
                    Integer leftNeighbor = treeMap.floor(i);
                    Integer rightNeighbor = treeMap.ceiling(i);
                    if (leftNeighbor != null && rightNeighbor != null) {
                        maxDistance =
                                Math.max(
                                        maxDistance, Math.min(i - leftNeighbor, rightNeighbor - i));
                    } else if (leftNeighbor == null) {
                        maxDistance = Math.max(maxDistance, rightNeighbor - i);
                    } else {
                        maxDistance = Math.max(maxDistance, i - leftNeighbor);
                    }
                }
            }
            return maxDistance;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(849, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":849,\"name\":\"maxDistToClosest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,0,0,1,0,1]],\"expected\":2},{\"inputs\":[[1,0,0,0]],\"expected\":3},{\"inputs\":[[0,1]],\"expected\":1}]}";
}
