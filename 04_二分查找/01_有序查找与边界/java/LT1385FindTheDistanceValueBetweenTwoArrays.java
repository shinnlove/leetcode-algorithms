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
 * LeetCode 1385 · 两个数组间的距离值 / Find the Distance Value Between Two Arrays · Easy
 * 配套笔记  ../LT_1385_二分查找_两个数组间的距离值.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,5,8],[10,9,1,8],2] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1996
 * https://leetcode.cn/problems/find-the-distance-value-between-two-arrays/
 * 排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1385.Find%20the%20Distance%20Value%20Between%20Two%20Arrays/README.md
 */
public class LT1385FindTheDistanceValueBetweenTwoArrays {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        return new Method1.Solution().findTheDistanceValue(arr1, arr2, d);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 统计 $arr1$ 中与 $arr2$ 所有元素距离都大于 $d$ 的个数。双重扫描为 $O(mn)$。对 $arr2$ 排序后，每个 $x$ 只需看是否存在落在 $[x-d,x+d]$ 内的值：二分第一个 $≥ x-d$ 的位置，若越界或该值已大于 $x+d$，则 $x$ 合法。
     * 时间复杂度 O((m + n) log n)，空间复杂度 O(log n)。其中 m 和 n 分别是数组 arr1 和 arr2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1385.Find%20the%20Distance%20Value%20Between%20Two%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
                // 先使 arr2 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(arr2);
                int ans = 0;
                for (int x : arr1) {
                    int i = Arrays.binarySearch(arr2, x - d);
                    i = i < 0 ? -i - 1 : i;
                    if (i == arr2.length || arr2[i] > x + d) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1385_find_the_distance_value_between_two_arrays/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
                int count = 0;
                for (int k : arr1) {
                    int j = 0;
                    for (; j < arr2.length; j++) {
                        if (Math.abs(k - arr2[j]) <= d) {
                            break;
                        }
                    }
                    if (j == arr2.length) {
                        // 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2。
                        count++;
                    }
                }
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1385, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1385,\"name\":\"findTheDistanceValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,5,8],[10,9,1,8],2],\"expected\":2},{\"inputs\":[[1,4,2,3],[-4,-3,6,10,20,30],3],\"expected\":2},{\"inputs\":[[2,1,100,3],[-5,-2,10,-3,7],6],\"expected\":1}]}";
}
