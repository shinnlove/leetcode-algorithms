package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3731 · 找出缺失的元素 / Find Missing Elements · Easy
 * 配套笔记  ../LT_3731_数组与哈希_找出缺失的元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,2,5]] → [3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #715
 * https://leetcode.cn/problems/find-missing-elements/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
 */
public class LT3731FindMissingElements {
    public List<Integer> findMissingElements(int[] nums) {
        return new Method1.Solution().findMissingElements(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 范围由数组最小、最大值确定，缺失值即该闭区间中未出现者。 $n≤ 100$，放入集合后扫描 $(mn,mx)$ 即可按升序列出。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findMissingElements(int[] nums) {
                int mn = 100, mx = 0;
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    // 1. mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    mn = Math.min(mn, x);
                    mx = Math.max(mx, x);
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,4] → [1,2,4] → [1,2,4,5]。
                    s.add(x);
                }
                List<Integer> ans = new ArrayList<>();
                for (int x = mn + 1; x < mx; ++x) {
                    if (!s.contains(x)) {
                        ans.add(x);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3731_find_missing_elements/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findMissingElements(int[] nums) {
                int maxi = 0;
                int mini = 101;
                List<Integer> list = new ArrayList<>();
                boolean[] array = new boolean[101];
                for (int num : nums) {
                    array[num] = true;
                    // 边界自测  令 maxi 恰好等于 num，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (maxi < num) {
                        maxi = num;
                    }
                    if (mini > num) {
                        mini = num;
                    }
                }
                for (int index = mini + 1; index < maxi; index++) {
                    if (array[index]) {
                        continue;
                    }
                    list.add(index);
                }
                return list;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3731, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3731,\"name\":\"findMissingElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,2,5]],\"expected\":[3]},{\"inputs\":[[7,8,6,9]],\"expected\":[]},{\"inputs\":[[5,1]],\"expected\":[2,3,4]}]}";
}
