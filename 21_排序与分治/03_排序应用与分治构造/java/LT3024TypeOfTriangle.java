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
 * LeetCode 3024 · 三角形类型 / Type of Triangle · Easy
 * 配套笔记  ../LT_3024_排序与分治_三角形类型.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,3,3]] → "equilateral"
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1308
 * https://leetcode.cn/problems/type-of-triangle/
 * 排序 + 分类讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3024.Type%20of%20Triangle/README.md
 */
public class LT3024TypeOfTriangle {
    public String triangleType(int[] nums) {
        return new Method1.Solution().triangleType(nums);
    }

    /**
     * 解法 1 · 排序 + 分类讨论
     * 三边已给出且范围很小。先判定能否构成三角形，再区分等边、等腰与不等边。 排序后三角形不等式化为 $a+b>c$；等边即最小等于最大；等腰即相邻两边相等。 为此先排序再按上述顺序分支。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3024.Type%20of%20Triangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String triangleType(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                if (nums[0] + nums[1] <= nums[2]) {
                    return "none";
                }
                if (nums[0] == nums[2]) {
                    return "equilateral";
                }
                if (nums[0] == nums[1] || nums[1] == nums[2]) {
                    return "isosceles";
                }
                return "scalene";
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3024_type_of_triangle/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String triangleType(int[] nums) {
                if (nums[0] + nums[1] > nums[2]
                        && nums[1] + nums[2] > nums[0]
                        && nums[2] + nums[0] > nums[1]) {
                    if (nums[0] == nums[1] && nums[1] == nums[2]) {
                        return "equilateral";
                    } else if (nums[0] == nums[1] || nums[0] == nums[2] || nums[2] == nums[1]) {
                        return "isosceles";
                    } else {
                        return "scalene";
                    }
                }
                return "none";
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3024, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3024,\"name\":\"triangleType\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,3,3]],\"expected\":\"equilateral\"},{\"inputs\":[[3,4,5]],\"expected\":\"scalene\"}]}";
}
