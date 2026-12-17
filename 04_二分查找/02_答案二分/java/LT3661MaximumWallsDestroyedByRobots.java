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
 * LeetCode 3661 · 可以被机器人摧毁的最大墙壁数目 / Maximum Walls Destroyed by Robots · Hard
 * 配套笔记  ../LT_3661_二分查找_可以被机器人摧毁的最大墙壁数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[4],[3],[1,10]] → 1
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1735
 * https://leetcode.cn/problems/maximum-walls-destroyed-by-robots/
 * 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
 */
public class LT3661MaximumWallsDestroyedByRobots {
    public int maxWalls(int[] robots, int[] distance, int[] walls) {
        return new Method1.Solution().maxWalls(robots, distance, walls);
    }

    public int maxWallsV2(int[] robots, int[] distance, int[] walls) {
        return new Method2.Solution().maxWalls(robots, distance, walls);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，不可行。 按位置排序后，第 $i$ 个的选择只与第 $i+1$ 个的方向有关。令 $dfs(i,j)$ 为考虑完 $i$ 且下一个方向为 $j$ 时的最大摧毁数。 向左时左端被上一机器人挡住；向右时右端被下一机器人（及其若向左射出的射程）挡住。墙上二分统计区间内的墙数，记忆化避免重复状态。
     * 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][] f;
            private int[][] arr;
            private int[] walls;
            private int n;

            public int maxWalls(int[] robots, int[] distance, int[] walls) {
                n = robots.length;
                arr = new int[n][2];
                for (int i = 0; i < n; i++) {
                    arr[i][0] = robots[i];
                    arr[i][1] = distance[i];
                }
                Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
                // 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(walls);
                this.walls = walls;
                f = new Integer[n][2];
                return dfs(n - 1, 1);
            }

            private int dfs(int i, int j) {
                if (i < 0) {
                    return 0;
                }
                if (f[i][j] != null) {
                    return f[i][j];
                }

                int left = arr[i][0] - arr[i][1];
                if (i > 0) {
                    // 2. left 是滚动维护的历史最大值。新候选 arr[i - 1][0] + 1 不能改进时保留原值。
                    left = Math.max(left, arr[i - 1][0] + 1);
                }
                int l = lowerBound(walls, left);
                int r = lowerBound(walls, arr[i][0] + 1);
                int ans = dfs(i - 1, 0) + (r - l);

                int right = arr[i][0] + arr[i][1];
                if (i + 1 < n) {
                    if (j == 0) {
                        // 3. right 是滚动维护的历史最小值。新候选 arr[i + 1][0] - arr[i + 1][1] - 1 不能改进时保留原值。
                        right = Math.min(right, arr[i + 1][0] - arr[i + 1][1] - 1);
                    } else {
                        right = Math.min(right, arr[i + 1][0] - 1);
                    }
                }
                l = lowerBound(walls, arr[i][0]);
                r = lowerBound(walls, right + 1);
                ans = Math.max(ans, dfs(i - 1, 1) + (r - l));
                return f[i][j] = ans;
            }

            private int lowerBound(int[] arr, int target) {
                // 4. 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → -2 → -2 → -2。
                int idx = Arrays.binarySearch(arr, target);
                if (idx < 0) {
                    return -idx - 1;
                }
                return idx;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，在 $n≤ 10^5$ 时不可行。 按位置排序后，第 $i$ 个机器人的可达区间只与第 $i+1$ 个的方向有关。 $f[i][j]$ 表示处理到第 $i$ 个、且下一个方向为 $j$ 时的最大摧毁数，它取向左一枪加上 $f[i-1][0]$ 与向右一枪加上 $f[i-1][1]$ 中的较大值。 按这个递推做深度优先搜索仍会连成 $n$ 层调用，栈放不下。我们从 $i=0$ 起依次填这两列状态，并用二分统计被截断区间里的墙数。
     * 时间复杂度 O(n log n + m log m + n log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxWalls(int[] robots, int[] distance, int[] walls) {
                int n = robots.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; i++) {
                    arr[i][0] = robots[i];
                    arr[i][1] = distance[i];
                }
                Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
                // 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(walls);
                int[][] f = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < 2; ++j) {
                        int left = arr[i][0] - arr[i][1];
                        if (i > 0) {
                            // 2. left 是滚动维护的历史最大值。新候选 arr[i - 1][0] + 1 不能改进时保留原值。
                            left = Math.max(left, arr[i - 1][0] + 1);
                        }
                        int l = lowerBound(walls, left);
                        int r = lowerBound(walls, arr[i][0] + 1);
                        int ans = (i > 0 ? f[i - 1][0] : 0) + (r - l);
                        int right = arr[i][0] + arr[i][1];
                        if (i + 1 < n) {
                            if (j == 0) {
                                // 3. right 是滚动维护的历史最小值。新候选 arr[i + 1][0] - arr[i + 1][1] - 1 不能改进时保留原值。
                                right = Math.min(right, arr[i + 1][0] - arr[i + 1][1] - 1);
                            } else {
                                right = Math.min(right, arr[i + 1][0] - 1);
                            }
                        }
                        l = lowerBound(walls, arr[i][0]);
                        r = lowerBound(walls, right + 1);
                        ans = Math.max(ans, (i > 0 ? f[i - 1][1] : 0) + (r - l));
                        f[i][j] = ans;
                    }
                }
                return f[n - 1][1];
            }

            private int lowerBound(int[] arr, int target) {
                // 4. 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → -2 → -2 → -2。
                int idx = Arrays.binarySearch(arr, target);
                if (idx < 0) {
                    return -idx - 1;
                }
                return idx;
            }
        }
    }


    /**
     * 解法 3 · 优化前
     * 先把机器人和墙壁从小到大排序。 考虑最右边的机器人。分类讨论： - 如果它往左射击，那么需要解决的子问题为：对于前 $n-1$ 个机器人，在第 $n$ 个机器人往左射击的前提下，能摧毁的最大墙壁数量。 - 如果它往右射击，那么需要解决的子问题为：对于前 $n-1$ 个机器人，在第 $n$ 个机器人往右射击的前提下，能摧毁的最大墙壁数量。 这些问题都是和原问题相似的、规模更小的子问题，可以用递归解决。 根据上面的讨论，定义状态为 $dfs(i,j)$，表示对于（排序后）下标在 $[0,i]$ 中的机器人，在机器人 $i+1$ 往左/右射击的前提下，能摧毁的最大墙壁数量。其中 $j=0$ 表示机器人 $i+1$ 往左射击，$j=1$ 表示机器人 $i+1$ 往右射击。 考虑机器人 $i$ 往哪个方向射击： - 往左，那么接下来要解决的问题是，下标在 $[0,i-1]$ 中的机器人，在机器人 $i$ 往左射击的前提下，能摧毁的最大墙壁数量。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/464/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxWalls(int[] robots, int[] distance, int[] walls) {
                int n = robots.length;
                int[][] a = new int[n][2];
                for (int i = 0; i < n; i++) {
                    a[i][0] = robots[i];
                    a[i][1] = distance[i];
                }
                Arrays.sort(a, (p, q) -> p[0] - q[0]);
                // 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(walls);

                int[][] memo = new int[n][2];
                for (int[] row : memo) {
                    Arrays.fill(row, -1); // -1 表示没有计算过
                }
                return dfs(n - 1, 1, a, walls, memo);
            }

            private int dfs(int i, int j, int[][] a, int[] walls, int[][] memo) {
                if (i < 0) {
                    return 0;
                }
                if (memo[i][j] != -1) { // 之前计算过
                    return memo[i][j];
                }
      
                int x = a[i][0], d = a[i][1];
                // 往左射，墙的坐标范围为 [leftX, x]
                int leftX = x - d;
                if (i > 0) {
                    leftX = Math.max(leftX, a[i - 1][0] + 1); // +1 表示不能射到左边那个机器人
                }
                int left = lowerBound(walls, leftX);
                int cur = lowerBound(walls, x + 1);
                int resLeft = dfs(i - 1, 0, a, walls, memo) + cur - left; // 下标在 [left, cur-1] 中的墙都能摧毁

                // 往右射，墙的坐标范围为 [x, rightX]
                int rightX = x + d;
                if (i + 1 < a.length) {
                    int x2 = a[i + 1][0];
                    if (j == 0) { // 右边那个机器人往左射
                        x2 -= a[i + 1][1];
                    }
                    rightX = Math.min(rightX, x2 - 1); // -1 表示不能射到右边那个机器人（或者它往左射到的墙）
                }
                int right = lowerBound(walls, rightX + 1);
                cur = lowerBound(walls, x);
                int resRight = dfs(i - 1, 1, a, walls, memo) + right - cur; // 下标在 [cur, right-1] 中的墙都能摧毁

                // 2. 写入 memo[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return memo[i][j] = Math.max(resLeft, resRight); // 记忆化
            }

            // 见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(int[] nums, int target) {
                int left = -1;
                int right = nums.length;
                while (left + 1 < right) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = left + (right - left) / 2;
                    if (nums[mid] >= target) {
                        // 4. 样例 1 中，观察本行执行后 right 的变化（节选）  0 → 1 → 1 → 1。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3661, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3661,\"name\":\"maxWalls\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4],[3],[1,10]],\"expected\":1},{\"inputs\":[[10,2],[5,1],[5,2,7]],\"expected\":3},{\"inputs\":[[1,2],[100,1],[10]],\"expected\":0}]}";
}
