package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 414 · 第三大的数 / Third Maximum Number · Easy
 * 配套笔记  ../LT_0414_排序与分治_第三大的数.md
 * 维护三个不同的最大值，小心哨兵与 int 下界。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,1]] → 1
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #469
 * https://leetcode.cn/problems/third-maximum-number/
 * 一次遍历、$O(n)$
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
 */
public class LT0414ThirdMaximumNumber {
    public int thirdMax(int[] nums) {
        return new Method1.Solution().thirdMax(nums);
    }

    public int thirdMaxV2(int[] nums) {
        return new Method2.Solution().thirdMax(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 求第三大且需去重。排序后去重再取下标可行，但题目希望线性时间、常数空间。 维护三个变量 $m_1>m_2>m_3$，遇到已记录的值跳过，插入时整体右移。遍历结束若 $m_3$ 仍为哨兵，说明不足三个不同值，返回最大值。 相等必须跳过，否则同一数字会占满三个槽位。 我们可以使用三个变量 $m_1$, $m_2$, $m_3$ 分别表示数组中的第一大、第二大和第三大的数。初始时，我们将这三个变量都赋值为负无穷大。 然后，我们遍历数组中的每个数，对于每个数，我们将其与 $m_1$, $m_2$, $m_3$ 进行比较，根据比较的结果更新这三个变量。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int thirdMax(int[] nums) {
                long m1 = Long.MIN_VALUE;
                long m2 = Long.MIN_VALUE;
                long m3 = Long.MIN_VALUE;
                for (int num : nums) {
                    if (num == m1 || num == m2 || num == m3) {
                        continue;
                    }
                    // 边界自测  令 num 恰好等于 m1，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (num > m1) {
                        m3 = m2;
                        m2 = m1;
                        m1 = num;
                    } else if (num > m2) {
                        m3 = m2;
                        m2 = num;
                    } else if (num > m3) {
                        m3 = num;
                    }
                }
                return (int) (m3 != Long.MIN_VALUE ? m3 : m1);
            }
        }
    }

    /**
     * 解法 2 · $O(n)$
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
     */
    public static class Method2 {
        public static class Solution {
          public int thirdMax(int[] nums) {
            Queue<Integer> minHeap = new PriorityQueue<>();
            Set<Integer> seen = new HashSet<>();

            for (final int num : nums)
              if (seen.add(num)) {
                // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [3] → [2,3] → [1,3,2]。
                minHeap.offer(num);
                if (minHeap.size() > 3)
                  minHeap.poll();
              }

            if (minHeap.size() == 2)
              minHeap.poll();

            return minHeap.peek();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(414, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":414,\"name\":\"thirdMax\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1]],\"expected\":1},{\"inputs\":[[1,2]],\"expected\":2},{\"inputs\":[[2,2,3,1]],\"expected\":1},{\"inputs\":[[5,-5,-5]],\"expected\":5},{\"inputs\":[[-5,-1,3]],\"expected\":-5},{\"inputs\":[[5,-3,2]],\"expected\":-3},{\"inputs\":[[0,0,-1,-5]],\"expected\":-5},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":-1},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":1},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":-1},{\"inputs\":[[-1]],\"expected\":-1},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":3},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":0},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":1},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":1},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":0},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":2},{\"inputs\":[[-3,5]],\"expected\":5},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":-1},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":1},{\"inputs\":[[1,4,5,5]],\"expected\":1},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":2},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":2},{\"inputs\":[[4,0,0,3]],\"expected\":0},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":0},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":1},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":0},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":-4},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":-4},{\"inputs\":[[-3,1,1,0]],\"expected\":-3},{\"inputs\":[[4,0]],\"expected\":4},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":0},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":-4},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":1},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":1}]}";
}
