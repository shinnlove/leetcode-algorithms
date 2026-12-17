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
 * LeetCode 1801 · 积压订单中的订单总数 / Number of Orders in the Backlog · Medium
 * 配套笔记  ../LT_1801_堆与TopK_积压订单中的订单总数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]] → 6
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #1860
 * https://leetcode.cn/problems/number-of-orders-in-the-backlog/
 * 优先队列（大小根堆） + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
 */
public class LT1801NumberOfOrdersInTheBacklog {
    public int getNumberOfBacklogOrders(int[][] orders) {
        return new Method1.Solution().getNumberOfBacklogOrders(orders);
    }

    /**
     * 解法 1 · 优先队列（大小根堆） + 模拟
     * 每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。 $n ≤ 10^5$，无法接受。 采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。按输入顺序弹出并扣减数量，未成交部分再入堆，最后统计两堆剩余数量并对 $10^9+7$ 取模。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是 orders 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getNumberOfBacklogOrders(int[][] orders) {
                PriorityQueue<int[]> buy = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                PriorityQueue<int[]> sell = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                for (var e : orders) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  10 → 15 → 25 → 30。
                    int p = e[0], a = e[1], t = e[2];
                    if (t == 0) {
                        while (a > 0 && !sell.isEmpty() && sell.peek()[0] <= p) {
                            var q = sell.poll();
                            int x = q[0], y = q[1];
                            if (a >= y) {
                                a -= y;
                            } else {
                                sell.offer(new int[] {x, y - a});
                                a = 0;
                            }
                        }
                        if (a > 0) {
                            buy.offer(new int[] {p, a});
                        }
                    } else {
                        while (a > 0 && !buy.isEmpty() && buy.peek()[0] >= p) {
                            var q = buy.poll();
                            int x = q[0], y = q[1];
                            if (a >= y) {
                                a -= y;
                            } else {
                                buy.offer(new int[] {x, y - a});
                                a = 0;
                            }
                        }
                        if (a > 0) {
                            sell.offer(new int[] {p, a});
                        }
                    }
                }
                long ans = 0;
                final int mod = (int) 1e9 + 7;
                while (!buy.isEmpty()) {
                    // 2. 本轮对 ans 的贡献是 buy.poll()[1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += buy.poll()[1];
                }
                while (!sell.isEmpty()) {
                    // 3. 本轮对 ans 的贡献是 sell.poll()[1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += sell.poll()[1];
                }
                return (int) (ans % mod);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1801, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1801,\"name\":\"getNumberOfBacklogOrders\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]],\"expected\":6},{\"inputs\":[[[7,1000000000,1],[15,3,0],[5,999999995,0],[5,1,1]]],\"expected\":999999984}]}";
}
