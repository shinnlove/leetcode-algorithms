package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 1774 · 最接近目标价格的甜点成本 / Closest Dessert Cost · Medium
 * 配套笔记  ../LT_1774_二分查找_最接近目标价格的甜点成本.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,7],[3,4],10] → 10
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1799
 * https://leetcode.cn/problems/closest-dessert-cost/
 * 枚举子集和 + 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
 */
public class LT1774ClosestDessertCost {
    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        return new Method1.Solution().closestCost(baseCosts, toppingCosts, target);
    }

    /**
     * 解法 1 · 枚举子集和 + 排序 + 二分查找
     * 基料必选一种，每种配料 $0/1/2$ 份，成本和尽量接近 $target$。配料种数很小，可枚举配料子集和。 把配料复制一份后 DFS 得到所有可达和并排序。枚举基料与一半子集和，在另一半里二分最接近 $target$ 的补齐，并列时取较小成本。
     * 时间复杂度 O(n 2^m log {2^m})。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> arr = new ArrayList<>();
            private int[] ts;
            private int inf = 1 << 30;

            public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
                ts = toppingCosts;
                dfs(0, 0);
                Collections.sort(arr);
                int d = inf, ans = inf;

                for (int x : baseCosts) {
                    for (int y : arr) {
                        int i = search(target - x - y);
                        for (int j : new int[] {i, i - 1}) {
                            if (j >= 0 && j < arr.size()) {
                                int t = Math.abs(x + y + arr.get(j) - target);
                                if (d > t || (d == t && ans > x + y + arr.get(j))) {
                                    d = t;
                                    ans = x + y + arr.get(j);
                                }
                            }
                        }
                    }
                }
                return ans;
            }

            private int search(int x) {
                int left = 0, right = arr.size();
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (arr.get(mid) >= x) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }

            private void dfs(int i, int t) {
                if (i >= ts.length) {
                    // 4. 样例 1 中，观察本行执行后 arr 的变化（节选）  [0] → [0,4] → [0,4,3] → [0,4,3,7]。
                    arr.add(t);
                    return;
                }
                dfs(i + 1, t);
                dfs(i + 1, t + ts[i]);
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1774_closest_dessert_cost/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("java:S1871")
        public static class Solution {
            // 1. 给 finalValue 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int finalValue = Integer.MAX_VALUE;

            public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
                for (int baseCost : baseCosts) {
                    closestCost(baseCost, toppingCosts, target, 0);
                }
                return finalValue;
            }

            private void closestCost(int curCost, int[] toppingCosts, int target, int index) {
                if (index >= toppingCosts.length || curCost >= target) {
                    if (Math.abs(target - curCost) < Math.abs(target - finalValue)) {
                        // 2. 样例 1 中，观察本行执行后 finalValue 的变化（节选）  1 → 5 → 9 → 10。
                        finalValue = curCost;
                    } else if (Math.abs(target - curCost) == Math.abs(target - finalValue)
                            && target < finalValue) {
                        finalValue = curCost;
                    }
                    return;
                }
                closestCost(curCost, toppingCosts, target, index + 1);
                closestCost(curCost + toppingCosts[index], toppingCosts, target, index + 1);
                closestCost(curCost + toppingCosts[index] * 2, toppingCosts, target, index + 1);
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1774.java
     */
    public static class Method3 {
        public static class Solution {
        int result = 0;

        public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
            result = baseCosts[0];
            for (int i = 0; i < baseCosts.length; i++) {
                recursion(baseCosts[i], toppingCosts, 0, target);
            }
            return result;
        }

        private void recursion(int currentCost, int[] toppingCosts, int index, int target) {
            if (Math.abs(currentCost - target) < Math.abs(result - target)
                    || (Math.abs(currentCost - target) < Math.abs(result - target)
                            && currentCost == result)) {
                // 样例 1 中，观察本行执行后 result 的变化（节选）  5 → 9 → 10。
                result = currentCost;
            }
            if (index == toppingCosts.length || currentCost == target) {
                return;
            }
            recursion(currentCost, toppingCosts, index + 1, target);
            recursion(currentCost + toppingCosts[index], toppingCosts, index + 1, target);
            recursion(currentCost + toppingCosts[index] * 2, toppingCosts, index + 1, target);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1774, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1774,\"name\":\"closestCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,7],[3,4],10],\"expected\":10},{\"inputs\":[[2,3],[4,5,100],18],\"expected\":17},{\"inputs\":[[3,10],[2,5],9],\"expected\":8},{\"inputs\":[[10],[1],1],\"expected\":10}]}";
}
