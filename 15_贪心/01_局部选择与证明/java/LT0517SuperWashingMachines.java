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
 * LeetCode 517 · 超级洗衣机 / Super Washing Machines · Hard
 * 配套笔记  ../LT_0517_贪心_超级洗衣机.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,5]] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1382
 * https://leetcode.cn/problems/super-washing-machines/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0517.Super%20Washing%20Machines/README.md
 */
public class LT0517SuperWashingMachines {
    public int findMinMoves(int[] machines) {
        return new Method1.Solution().findMinMoves(machines);
    }

    /**
     * 解法 1 · 贪心
     * 衣服总数若不能均分则无解。能均分时，平均每台应为 $k$。一次移动只能把一件衣服送到相邻机器，目标是最少移动次数。 将每台衣服数减去 $k$ 得到盈亏。前缀和 $s$ 表示需要净穿过当前边界的衣服件数，这些净流量必须发生。单台若超量 $x>0$，这些衣服也必须在该台各移出一次。答案取 $|s|$ 与单台超量的最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为洗衣机的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0517.Super%20Washing%20Machines/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMinMoves(int[] machines) {
                int n = machines.length;
                int s = 0;
                for (int x : machines) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                if (s % n != 0) {
                    return -1;
                }
                int k = s / n;
                s = 0;
                int ans = 0;
                for (int x : machines) {
                    x -= k;
                    s += x;
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, Math.max(Math.abs(s), x));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(517, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":517,\"name\":\"findMinMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,5]],\"expected\":3},{\"inputs\":[[0,3,0]],\"expected\":2},{\"inputs\":[[0,2,0]],\"expected\":-1}]}";
}
