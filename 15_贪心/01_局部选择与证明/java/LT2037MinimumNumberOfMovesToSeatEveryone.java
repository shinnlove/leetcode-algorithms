package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2037 · 使每位学生都有座位的最少移动次数 / Minimum Number of Moves to Seat Everyone · Easy
 * 配套笔记  ../LT_2037_贪心_使每位学生都有座位的最少移动次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,5],[2,7,4]] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1305
 * https://leetcode.cn/problems/minimum-number-of-moves-to-seat-everyone/
 * 排序、计数 Sort、计数 Sort (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
 */
public class LT2037MinimumNumberOfMovesToSeatEveryone {
    public int minMovesToSeat(int[] seats, int[] students) {
        return new Method1.Solution().minMovesToSeat(seats, students);
    }

    public int minMovesToSeatV2(int[] seats, int[] students) {
        return new Method2.Solution().minMovesToSeat(seats, students);
    }

    public int minMovesToSeatV3(int[] seats, int[] students) {
        return new Method3.Solution().minMovesToSeat(seats, students);
    }

    /**
     * 解法 1 · 排序
     * 座位与学生一一匹配，总移动为对应位置差的绝对值和。交叉匹配不会更优：排序后第 $i$ 小座位配第 $i$ 小学生。 $n ≤ 100$，排序后对应相减求和即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 seats 和 students 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMovesToSeat(int[] seats, int[] students) {
                // 1. 直接重排 seats 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(seats);
                Arrays.sort(students);
                int ans = 0;
                for (int i = 0; i < seats.length; ++i) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 4。
                    ans += Math.abs(seats[i] - students[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数 Sort
     * When the range of positions is bounded, counting sort can be faster than comparison-based sorting. We create frequency arrays for both seats and students, then simulate the sorted pairing by walking through positions from smallest to largest. Two pointers traverse the count arrays, finding the next available seat and next waiting student. Each match contributes its distance to the `res`.
     * 时间: O(n + m1 + m2) 空间: O(m1 + m2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
     */
    public static class Method2 {
        public static class Solution {
            public int minMovesToSeat(int[] seats, int[] students) {
                int max_index = 0;
                // 1. max_index 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
                for (int s : seats) max_index = Math.max(max_index, s);
                for (int s : students) max_index = Math.max(max_index, s);
                max_index++;

                int[] count_seats = new int[max_index];
                int[] count_students = new int[max_index];

                for (int seat : seats) count_seats[seat]++;
                for (int student : students) count_students[student]++;

                int i = 0, j = 0, res = 0, remain = seats.length;
                while (remain > 0) {
                    if (count_seats[i] == 0) {
                        i++;
                        continue;
                    }
                    if (count_students[j] == 0) {
                        j++;
                        continue;
                    }
                    // 2. 本轮对 res 的贡献是 Math.abs(i - j)。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += Math.abs(i - j);
                    count_seats[i]--;
                    // 3. count_students 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    count_students[j]--;
                    remain--;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 计数 Sort (优化)
     * When multiple students are at the same position or multiple seats are at the same position, we can batch process them. Instead of matching one pair at a time, we match `min(count_seats[i], count_students[j])` pairs at once, multiplying the distance by the batch `size`. This optimization reduces iterations when there are many duplicates, though the asymptotic complexity remains the same.
     * 时间: O(n + m1 + m2) 空间: O(m1 + m2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
     */
    public static class Method3 {
        public static class Solution {
            public int minMovesToSeat(int[] seats, int[] students) {
                int maxSeat = 0, maxStudent = 0;
                // 1. maxSeat 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
                for (int s : seats) maxSeat = Math.max(maxSeat, s);
                for (int s : students) maxStudent = Math.max(maxStudent, s);

                int[] count_seats = new int[maxSeat + 1];
                int[] count_students = new int[maxStudent + 1];

                for (int s : seats) count_seats[s]++;
                for (int s : students) count_students[s]++;

                int remain = seats.length, i = 0, j = 0, res = 0;
                while (remain > 0) {
                    if (count_seats[i] == 0) {
                        i++;
                        continue;
                    }
                    if (count_students[j] == 0) {
                        j++;
                        continue;
                    }
                    int tmp = Math.min(count_seats[i], count_students[j]);
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 4。
                    res += Math.abs(i - j) * tmp;
                    count_seats[i] -= tmp;
                    count_students[j] -= tmp;
                    remain -= tmp;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2037, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2037,\"name\":\"minMovesToSeat\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,5],[2,7,4]],\"expected\":4},{\"inputs\":[[4,1,5,9],[1,3,2,6]],\"expected\":7},{\"inputs\":[[2,2,6,6],[1,3,2,6]],\"expected\":4}]}";
}
