package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.TreeSet;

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
 * LeetCode 2357 · 使数组中所有元素都等于零 / Make Array Zero by Subtracting Equal Amounts · Easy
 * 配套笔记  ../LT_2357_数组与哈希_使数组中所有元素都等于零.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,0,3,5]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1102
 * https://leetcode.cn/problems/make-array-zero-by-subtracting-equal-amounts/
 * 哈希表或数组、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2357.Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2357.%20Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts
 */
public class LT2357MakeArrayZeroBySubtractingEqualAmounts {
    public int minimumOperations(int[] nums) {
        return new Method1.Solution().minimumOperations(nums);
    }

    public int minimumOperationsV2(int[] nums) {
        return new Method2.Solution().minimumOperations(nums);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 先从 s[0] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 每次选一个正数 $x$ 并从所有 $≥ x$ 的元素中减去 $x$，等价于消去一种正值。 $n ≤ 100$，统计不同正数即可。 零不被操作改变，也不产生新的正值种类。答案等于集合 $\{x \in nums: x>0\}$ 的大小。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2357.Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumOperations(int[] nums) {
                boolean[] s = new boolean[101];
                s[0] = true;
                int ans = 0;
                for (int x : nums) {
                    if (!s[x]) {
                        ++ans;
                        s[x] = true;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2357.%20Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts
     */
    public static class Method2 {
        public static class Solution {
          public int minimumOperations(int[] nums) {
            Set<Integer> seen = Arrays.stream(nums).boxed().collect(Collectors.toSet());
            return seen.size() - (seen.contains(0) ? 1 : 0);
          }
        }
    }


    /**
     * 解法 3 · 有序索引实现
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2357.java
     */
    public static class Method3 {
        public static class Solution {
        public int minimumOperations(int[] nums) {
            TreeSet<Integer> treeSet = new TreeSet<>();
            for (int num : nums) {
                // 1. 边界自测  令 num 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (num > 0) {
                    treeSet.add(num);
                }
            }
            int ops = 0;
            while (!treeSet.isEmpty()) {
                // 2. 样例 1 中，观察本行执行后 min 的变化（节选）  1 → 2 → 2。
                int min = treeSet.pollFirst();
                ops++;
                TreeSet<Integer> tmp = new TreeSet<>();
                while (!treeSet.isEmpty()) {
                    tmp.add(treeSet.pollFirst() - min);
                }
                treeSet.addAll(tmp);
            }
            return ops;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2357, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2357,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,0,3,5]],\"expected\":3},{\"inputs\":[[0]],\"expected\":0}]}";
}
