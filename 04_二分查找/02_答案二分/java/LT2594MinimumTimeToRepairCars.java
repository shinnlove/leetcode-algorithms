package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2594 · 修车的最少时间 / Minimum Time to Repair Cars · Medium
 * 配套笔记  ../LT_2594_二分查找_修车的最少时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,3,1],10] → 16
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #688
 * https://leetcode.cn/problems/minimum-time-to-repair-cars/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
 */
public class LT2594MinimumTimeToRepairCars {
    public long repairCars(int[] ranks, int cars) {
        return new Method1.Solution().repairCars(ranks, cars);
    }

    /**
     * 解法 1 · 二分查找
     * 第 $i$ 名工人修 $x$ 辆车耗时 $r_i x^2$，工人并行，求修完 $cars$ 辆的最短时间。分配方案很多，时间范围达 $r· cars^2$。 时间越长能修的车越多，故对 $t$ 二分。时刻 $t$ 时工人 $r$ 能修 $⌊\sqrt{t/r}⌋$ 辆，总和达到 $cars$ 则可行。 $bisect\_left$ 给出最小 $t$。 我们注意到，修车时间越长，修理的汽车数目也越多。因此，我们可以将修车时间作为二分查找的目标，二分查找修车时间的最小值。 我们定义二分查找的左右边界分别为 $left=0$, $right=ranks[0] × cars × cars$。接下来二分枚举修车时间 $mid$，每个机械工可以修理的汽车数目为 $⌊ \sqrt{\frac{mid}{r}} ⌋$，其中 $⌊ x ⌋$ 表示向下取整。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为机械工的数量，而 M 为二分查找的上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long repairCars(int[] ranks, int cars) {
                // 第 i 名工人修 x 辆车耗时 r_i x^2，工人并行，求修完 cars 辆的最短时间。分配方案很多，时间范围达 r\cdot cars^2。 时间越长能修的车越多，故对 t 二分。时刻 t 时工人 r 能修 \lfloor\sqrt{t/r}\rfloor 辆，总和达到 cars 则可行。 bisect\_left 给出最小 t。
                long left = 0, right = 1L * ranks[0] * cars * cars;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (left + right) >> 1;
                    long cnt = 0;
                    for (int r : ranks) {
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  7 → 17 → 25 → 39。
                        cnt += Math.sqrt(mid / r);
                    }
                    if (cnt >= cars) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、哈希计数
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long repairCars(int[] ranks, int cars) {
                int[] cnt = new int[101]; // 数组比哈希表更快
                int minR = ranks[0];
                for (int r : ranks) {
                    cnt[r]++;
                    // 1. minR 是滚动维护的历史最小值。新候选 r 不能改进时保留原值。
                    minR = Math.min(minR, r);
                }
                long left = 0;
                long right = (long) minR * cars * cars;
                while (left + 1 < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (left + right) >> 1;
                    long s = 0;
                    for (int r = minR; r <= 100 && s < cars; r++) { // 至多循环 100 次
                        s += (long) Math.sqrt(mid / r) * cnt[r];
                    }
                    if (s >= cars) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 4. 样例 1 中，观察本行执行后 left 的变化（节选）  12 → 15。
                        left = mid;
                    }
                }
                return right;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(log (min(ranks) · cars^2))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2594.%20Minimum%20Time%20to%20Repair%20Cars
     */
    public static class Method3 {
        public static class Solution {
          public long repairCars(int[] ranks, int cars) {
            long l = 0;
            long r = (long) Arrays.stream(ranks).min().getAsInt() * cars * cars;

            while (l < r) {
              final long m = (l + r) / 2;
              if (numCarsFixed(ranks, m) >= cars)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          private long numCarsFixed(int[] ranks, long minutes) {
            long carsFixed = 0;
            //    r * n^2 = minutes
            // -> n = sqrt(minutes / r)
            for (final int rank : ranks)
              carsFixed += Math.sqrt(minutes / rank);
            return carsFixed;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2594, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2594,\"name\":\"repairCars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,3,1],10],\"expected\":16},{\"inputs\":[[5,1,8],6],\"expected\":16}]}";
}
