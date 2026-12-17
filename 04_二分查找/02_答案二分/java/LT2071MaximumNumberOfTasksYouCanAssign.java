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
 * LeetCode 2071 · 你可以安排的最多任务数目 / Maximum Number of Tasks You Can Assign · Hard
 * 配套笔记  ../LT_2071_二分查找_你可以安排的最多任务数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,1],[0,3,3],1,1] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1120
 * https://leetcode.cn/problems/maximum-number-of-tasks-you-can-assign/
 * 贪心 + 二分查找、二分查找、排序、有序集合、BFS、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
 */
public class LT2071MaximumNumberOfTasksYouCanAssign {
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        return new Method1.Solution().maxTaskAssign(tasks, workers, pills, strength);
    }

    public int maxTaskAssignV2(int[] tasks, int[] workers, int pills, int strength) {
        return new Method2.Solution().maxTaskAssign(tasks, workers, pills, strength);
    }

    public int maxTaskAssignV3(int[] tasks, int[] workers, int pills, int strength) {
        return new Method3.Solution().maxTaskAssign(tasks, workers, pills, strength);
    }

    /**
     * 解法 1 · 贪心 + 二分查找
     * 完成任务数 $x$ 具有单调性： $x$ 能完成则更少也能。 $n,m ≤ 5 × 10^4$，检验须近似线性。应把最难的 $x$ 个任务交给最强的 $x$ 个工人。 工人从弱到强（在这 $x$ 人内部）尝试：能不吃药则吃掉最易任务；否则对当前最难任务用药。用双端队列维护当前力所能及的任务。 二分最大可行 $x$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为任务数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] tasks;
            private int[] workers;
            private int strength;
            private int pills;
            private int m;
            private int n;

            public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
                // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(tasks);
                Arrays.sort(workers);
                this.tasks = tasks;
                this.workers = workers;
                this.strength = strength;
                this.pills = pills;
                n = tasks.length;
                m = workers.length;
                int left = 0, right = Math.min(m, n);
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right + 1) >> 1;
                    if (check(mid)) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }
                return left;
            }

            private boolean check(int x) {
                int i = 0;
                Deque<Integer> q = new ArrayDeque<>();
                int p = pills;
                for (int j = m - x; j < m; ++j) {
                    while (i < x && tasks[i] <= workers[j] + strength) {
                        // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,2] → [1] → [2]。
                        q.offer(tasks[i++]);
                    }
                    if (q.isEmpty()) {
                        return false;
                    }
                    if (q.peekFirst() <= workers[j]) {
                        q.pollFirst();
                    } else if (p == 0) {
                        return false;
                    } else {
                        --p;
                        q.pollLast();
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、排序、有序集合
     * n 个任务、m 名工人。排序 O((n+m)log(n+m))，二分分配数并在线性或对数时间维护候选，保守 O((n+m)log²(n+m)) 时间，辅助 O(n+m)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
     */
    public static class Method2 {
        public static class Solution {
          public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
            int ans = 0;
            int l = 0;
            int r = Math.min(tasks.length, workers.length);

            // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(tasks);
            Arrays.sort(workers);

            while (l <= r) {
              final int m = (l + r) / 2;
              if (canComplete(tasks, workers, pills, strength, m)) {
                ans = m;
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;

              } else {
                r = m - 1;
              }
            }

            return ans;
          }

          // Returns true if we can finish k tasks.
          private boolean canComplete(int[] tasks, int[] workers, int pillsLeft, int strength, int k) {
            // k strongest workers
            TreeMap<Integer, Integer> sortedWorkers = new TreeMap<>();
            for (int i = workers.length - k; i < workers.length; ++i)
              // 3. sortedWorkers 用 workers[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              sortedWorkers.merge(workers[i], 1, Integer::sum);

            // Out of the k smallest tasks, start from the biggest one.
            for (int i = k - 1; i >= 0; --i) {
              // Find the first worker that has strength >= tasks[i].
              Integer lo = sortedWorkers.ceilingKey(tasks[i]);
              if (lo != null) {
                // 4. 样例 1 中，观察本行执行后 sortedWorkers 的变化（节选）  {3:0} → {3:1} → {3:0} → {0:1,3:1}。
                sortedWorkers.merge(lo, -1, Integer::sum);
                if (sortedWorkers.get(lo) == 0) {
                  sortedWorkers.remove(lo);
                }
              } else if (pillsLeft > 0) {
                // Find the first worker that has strength >= tasks[i] - strength.
                lo = sortedWorkers.ceilingKey(tasks[i] - strength);
                if (lo != null) {
                  sortedWorkers.merge(lo, -1, Integer::sum);
                  if (sortedWorkers.get(lo) == 0) {
                    sortedWorkers.remove(lo);
                  }
                  --pillsLeft;
                } else {
                  return false;
                }
              } else {
                return false;
              }
            }

            return true;
          }
        }
    }

    /**
     * 解法 3 · BFS、二分查找、排序
     * n 个任务、m 名工人。排序 O((n+m)log(n+m))，二分分配数并在线性或对数时间维护候选，保守 O((n+m)log²(n+m)) 时间，辅助 O(n+m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
                // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(tasks);
                Arrays.sort(workers);

                int left = 0;
                int right = Math.min(tasks.length, workers.length) + 1;
                while (left + 1 < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (check(tasks, workers, pills, strength, mid)) {
                        // 3. 样例 1 中，观察本行执行后 left 的变化（节选）  2 → 3。
                        left = mid;
                    } else {
                        // 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    }
                }
                return left;
            }

            private boolean check(int[] tasks, int[] workers, int pills, int strength, int k) {
                // 贪心：用最强的 k 名工人，完成最简单的 k 个任务
                Deque<Integer> validTasks = new ArrayDeque<>();
                int i = 0;
                for (int j = workers.length - k; j < workers.length; j++) { // 枚举工人
                    int w = workers[j];
                    // 在吃药的情况下，把能完成的任务记录到 validTasks 中
                    while (i < k && tasks[i] <= w + strength) {
                        validTasks.addLast(tasks[i]);
                        i++;
                    }
                    // 即使吃药也无法完成任务
                    if (validTasks.isEmpty()) {
                        return false;
                    }
                    // 无需吃药就能完成（最简单的）任务
                    if (w >= validTasks.peekFirst()) {
                        validTasks.pollFirst();
                        continue;
                    }
                    // 必须吃药
                    if (pills == 0) { // 没药了
                        return false;
                    }
                    pills--;
                    // 完成（能完成的）最难的任务
                    validTasks.pollLast();
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2071, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2071,\"name\":\"maxTaskAssign\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1],[0,3,3],1,1],\"expected\":3},{\"inputs\":[[5,4],[0,0,0],1,5],\"expected\":1},{\"inputs\":[[10,15,30],[0,10,10,10,10],3,10],\"expected\":2},{\"inputs\":[[5,9,8,5,9],[1,6,4,2,6],1,5],\"expected\":3}]}";
}
