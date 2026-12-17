package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 1167 · 连接木棍的最低费用 / Minimum Cost to Connect Sticks · Medium
 * 配套笔记  ../LT_1167_堆与TopK_连接木棍的最低费用.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,3]] → 14
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #938
 * https://leetcode.cn/problems/minimum-cost-to-connect-sticks/
 * 贪心 + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1167.Minimum%20Cost%20to%20Connect%20Sticks/README.md
 */
public class LT1167MinimumCostToConnectSticks {
    public int connectSticks(int[] sticks) {
        return new Method1.Solution().connectSticks(sticks);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（小根堆）
     * 合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用。 我们可以使用贪心的思路，每次选择最短的两根棍子进行拼接，这样可以保证拼接的代价最小。 因此，我们可以使用优先队列（小根堆）来维护当前棍子的长度，每次从优先队列中取出两根棍子进行拼接，再将拼接后的棍子放回优先队列中，直到优先队列中只剩下一根棍子为止。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 sticks 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1167.Minimum%20Cost%20to%20Connect%20Sticks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int connectSticks(int[] sticks) {
                // 合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用。
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                for (int x : sticks) {
                    // 1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,4] → [2,4,3]。
                    pq.offer(x);
                }
                int ans = 0;
                while (pq.size() > 1) {
                    int z = pq.poll() + pq.poll();
                    // 2. 本轮对 ans 的贡献是 z。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += z;
                    pq.offer(z);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1167, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1167,\"name\":\"connectSticks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,3]],\"expected\":14},{\"inputs\":[[1,8,3,5]],\"expected\":30},{\"inputs\":[[5]],\"expected\":0}]}";
}
