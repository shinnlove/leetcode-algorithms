package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.List;
import java.util.PriorityQueue;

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
 * LeetCode 1282 · 用户分组 / Group the People Given the Group Size They Belong To · Medium
 * 配套笔记  ../LT_1282_数组与哈希_用户分组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,3,3,3,3,1,3]] → [[5],[0,1,2],[3,4,6]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1561
 * https://leetcode.cn/problems/group-the-people-given-the-group-size-they-belong-to/
 * 哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
 */
public class LT1282GroupThePeopleGivenTheGroupSizeTheyBelongTo {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        return new Method1.Solution().groupThePeople(groupSizes);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 同一组大小的人必须恰好填满若干组。 $n ≤ 500$，按 $groupSize$ 把人收集到哈希表，再把每张名单切成该大小的连续片段。题目保证有解，切分即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 groupSizes 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> groupThePeople(int[] groupSizes) {
                int n = groupSizes.length;
                List<Integer>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    g[groupSizes[i]].add(i);
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < g.length; ++i) {
                    List<Integer> v = g[i];
                    for (int j = 0; j < v.size(); j += i) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[5]] → [[5],[0,1,2]] → [[5],[0,1,2],[3,4,6]]。
                        ans.add(v.subList(j, j + i));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1282.%20Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> groupThePeople(int[] groupSizes) {
            List<List<Integer>> ans = new ArrayList<>();
            Map<Integer, List<Integer>> groupSizeToIndices = new HashMap<>();

            for (int i = 0; i < groupSizes.length; ++i) {
              final int groupSize = groupSizes[i];
              groupSizeToIndices.putIfAbsent(groupSize, new ArrayList<>());
              groupSizeToIndices.get(groupSize).add(i);
            }

            for (Map.Entry<Integer, List<Integer>> entry : groupSizeToIndices.entrySet()) {
              final int groupSize = entry.getKey();
              List<Integer> indices = entry.getValue();
              List<Integer> groupIndices = new ArrayList<>();
              for (final int index : indices) {
                // 样例 1 中，观察本行执行后 groupIndices 的变化（节选）  [5] → [0] → [0,1] → [0,1,2]。
                groupIndices.add(index);
                if (groupIndices.size() == groupSize) {
                  ans.add(new ArrayList<>(groupIndices));
                  groupIndices.clear();
                }
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1282, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1282,\"name\":\"groupThePeople\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,3,3,3,3,1,3]],\"expected\":[[5],[0,1,2],[3,4,6]]},{\"inputs\":[[2,1,3,3,3,2]],\"expected\":[[1],[0,5],[2,3,4]]}]}";
}
