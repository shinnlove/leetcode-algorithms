package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1207 · 独一无二的出现次数 / Unique Number of Occurrences · Easy
 * 配套笔记  ../LT_1207_数组与哈希_独一无二的出现次数.md
 * 再对出现次数做一次去重。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1,1,3]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #181
 * https://leetcode.cn/problems/unique-number-of-occurrences/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
 */
public class LT1207UniqueNumberOfOccurrences {
    public boolean uniqueOccurrences(int[] arr) {
        return new Method1.Solution().uniqueOccurrences(arr);
    }

    /**
     * 解法 1 · 哈希表
     * $n ≤ 1000$，统计每个值的出现次数后检查这些次数是否互不相同即可。哈希表一次遍历得到频次，再将频次放入集合：集合大小等于不同数值的个数，当且仅当每个频次只出现一次。 我们用哈希表 $cnt$ 统计数组 $arr$ 中每个数的出现次数，然后用哈希表 $vis$ 统计出现次数的种类，最后判断 $cnt$ 和 $vis$ 的大小是否相等即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean uniqueOccurrences(int[] arr) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : arr) {
                    // cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                return new HashSet<>(cnt.values()).size() == cnt.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1207, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1207,\"name\":\"uniqueOccurrences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1,1,3]],\"expected\":true},{\"inputs\":[[1,2]],\"expected\":false},{\"inputs\":[[-3,0,1,-3,1,1,1,-3,10,0]],\"expected\":true}]}";
}
