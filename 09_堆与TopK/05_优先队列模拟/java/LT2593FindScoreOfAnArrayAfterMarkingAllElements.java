package com.shinnlove.springall.algorithm.leetcode.heap_09.simulation;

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
 * LeetCode 2593 · 标记所有元素后数组的分数 / Find Score of an Array After Marking All Elements · Medium
 * 配套笔记  ../LT_2593_堆与TopK_标记所有元素后数组的分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3,4,5,2]] → 7
 * 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
 * 09_堆与TopK / 05_优先队列模拟 · 全局 #988
 * https://leetcode.cn/problems/find-score-of-an-array-after-marking-all-elements/
 * 优先队列（小根堆）、排序、转换 + 分组循环
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/c/README.md
 */
public class LT2593FindScoreOfAnArrayAfterMarkingAllElements {
    public long findScore(int[] nums) {
        return new Method1.Solution().findScore(nums);
    }

    public long findScoreV2(int[] nums) {
        return new Method2.Solution().findScore(nums);
    }

    public long findScoreV3(int[] nums) {
        return new Method3.Solution().findScore(nums);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。 小根堆按 $(\text{值},\text{下标})$ 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次。 我们用一个优先队列维护数组中未被标记的元素，队列中每一项为一个二元组 $(x, i)$，其中 $x$ 和 $i$ 分别表示数组中的元素值和下标，用一个数组 $vis$ 记录数组中的元素是否被标记。 每次从队列中取出最小的元素 $(x, i)$，我们将 $x$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。接下来判断堆顶元素是否被标记，如果被标记则弹出堆顶元素，直到堆顶元素未被标记，或者堆为空。 最后返回答案即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long findScore(int[] nums) {
                // 反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。 小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次。
                int n = nums.length;
                boolean[] vis = new boolean[n];
                PriorityQueue<int[]> q
                    = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
                for (int i = 0; i < n; ++i) {
                    q.offer(new int[] {nums[i], i});
                }
                long ans = 0;
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    // 本轮对 ans 的贡献是 p[0]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += p[0];
                    vis[p[1]] = true;
                    for (int j : Arrays.asList(p[1] - 1, p[1] + 1)) {
                        if (j >= 0 && j < n) {
                            vis[j] = true;
                        }
                    }
                    while (!q.isEmpty() && vis[q.peek()[1]]) {
                        q.poll();
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 方法一用堆动态取最小。操作顺序其实就是按 $(\text{值},\text{下标})$ 的静态序，事先排序后依次检查：未被邻域波及则计入并标记左右。避免堆的弹出循环。 我们可以创建一个下标数组 $idx$，其中 $idx[i]=i$，然后我们对数组 $idx$ 按照数组 $nums$ 中的元素值进行排序，如果元素值相同，则按照下标值进行排序。 接下来创建一个长度为 $n+2$ 的数组 $vis$，其中 $vis[i]=false$，表示数组中的元素是否被标记。 我们遍历下标数组 $idx$，对于数组中的每一个下标 $i$，如果 $vis[i + 1]$ 为 $false$，则表示 $i$ 位置的元素未被标记，我们将 $nums[i]$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。继续遍历下标数组 $idx$，直到遍历结束。 最后返回答案即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long findScore(int[] nums) {
                // 方法一用堆动态取最小。操作顺序其实就是按 (值,下标) 的静态序，事先排序后依次检查：未被邻域波及则计入并标记左右。避免堆的弹出循环。
                int n = nums.length;
                boolean[] vis = new boolean[n + 2];
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                Arrays.sort(idx, (i, j) -> nums[i] - nums[j]);
                long ans = 0;
                for (int i : idx) {
                    if (!vis[i + 1]) {
                        // 本轮对 ans 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += nums[i];
                        vis[i] = true;
                        vis[i + 2] = true;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 转换 + 分组循环
     * - 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。 - 空间复杂度：$O(n)$。 把 $nums$ 视作由若干严格递减子段组成的数组。 例如示例 1 可以看成 $[2,1]+[3]+[4]+[5,2]$，示例 2 可以看成 $[2]+[3]+[5,1]+[3,2]$。 从左到右遍历 $nums$，严格递减子段的最小值 $nums[i]$ 一定可以选，因为它比 $nums[i-1]$ 小，且不会超过 $nums[i+1]$。如果等于 $nums[i+1]$，由于我们是从左到右遍历的，下标也是最小的。 $nums[i]$ 选了，那么这一段左侧的 $nums[i-2],nums[i-4],…$ 就可以一起选了（因为不能选相邻的），且 $nums[i+1]$ 不能选。 于是遍历 $nums$ 就可以算出答案了。
     * 时间复杂度：O(n)，其中 n 为 nums 的长度。注意代码中的 i 只增不减，所以整个二重循环是 O(n) 的。 空间复杂度：O(1)。仅用到若干额外变量。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long findScore(int[] nums) {
                long ans = 0;
                for (int i = 0, n = nums.length; i < n; i += 2) { // i 选了 i+1 不能选
                    int i0 = i;
                    while (i + 1 < n && nums[i] > nums[i + 1]) // 找到下坡的坡底
                        ++i;
                    for (int j = i; j >= i0; j -= 2) // 从坡底 i 到坡顶 i0，每隔一个累加
                        // 本轮对 ans 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += nums[j];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2593, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2593,\"name\":\"findScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3,4,5,2]],\"expected\":7},{\"inputs\":[[2,3,5,1,3,2]],\"expected\":5}]}";
}
