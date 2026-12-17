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
 * LeetCode 2956 · 找到两个数组中的公共元素 / Find Common Elements Between Two Arrays · Easy
 * 配套笔记  ../LT_2956_数组与哈希_找到两个数组中的公共元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2],[1,2]] → [2,1]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1122
 * https://leetcode.cn/problems/find-common-elements-between-two-arrays/
 * 哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
 */
public class LT2956FindCommonElementsBetweenTwoArrays {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        return new Method1.Solution().findIntersectionValues(nums1, nums2);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 先从 s1[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 分别统计「 $nums1$ 中值也出现在 $nums2$」与反向的个数，是成员查询而非下标对应。 $n,m ≤ 100$，先把两侧建成集合，再各扫一遍计数。 值域 $≤ 100$，数组标记与哈希集合等价。返回二元组即可。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findIntersectionValues(int[] nums1, int[] nums2) {
                int[] s1 = new int[101];
                int[] s2 = new int[101];
                for (int x : nums1) {
                    s1[x] = 1;
                }
                for (int x : nums2) {
                    s2[x] = 1;
                }
                int[] ans = new int[2];
                for (int x : nums1) {
                    ans[0] += s2[x];
                }
                for (int x : nums2) {
                    ans[1] += s1[x];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 把数组转成哈希集合，就可以 $O(1)$ 判断元素是否在数组中了。 1. 把 $nums_1$ 中的元素加入哈希集合 $set_1$ 中。 2. 把 $nums_2$ 中的元素加入哈希集合 $set_2$ 中。 3. 遍历 $nums_1$，统计在 $set_2$ 中的元素个数，即为 $answer[0]$。 4. 遍历 $nums_2$，统计在 $set_1$ 中的元素个数，即为 $answer[1]$。
     * 时间复杂度：O(n+m)，其中 n 为 nums_1 的长度，m 为 nums_2 的长度。 空间复杂度：O(n+m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/119/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findIntersectionValues(int[] nums1, int[] nums2) {
                HashSet<Integer> set1 = new HashSet<>();
                for (int x : nums1) {
                    // 1. 样例 1 中，观察本行执行后 set1 的变化（节选）  [2] → [2,3] → [2,3]。
                    set1.add(x);
                }
                HashSet<Integer> set2 = new HashSet<>();
                for (int x : nums2) {
                    set2.add(x);
                }

                int[] ans = new int[2];
                for (int x : nums1) {
                    if (set2.contains(x)) {
                        // 2. ans 以 0 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ans[0]++;
                    }
                }
                for (int x : nums2) {
                    if (set1.contains(x)) {
                        // 3. ans 以 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ans[1]++;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2956, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2956,\"name\":\"findIntersectionValues\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2],[1,2]],\"expected\":[2,1]},{\"inputs\":[[4,3,2,3,1],[2,2,5,2,3,6]],\"expected\":[3,4]},{\"inputs\":[[3,4,2,3],[1,5]],\"expected\":[0,0]}]}";
}
