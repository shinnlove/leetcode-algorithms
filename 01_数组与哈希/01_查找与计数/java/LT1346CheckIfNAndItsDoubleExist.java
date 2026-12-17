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
 * LeetCode 1346 · 检查整数及其两倍数是否存在 / Check If N and Its Double Exist · Easy
 * 配套笔记  ../LT_1346_数组与哈希_检查整数及其两倍数是否存在.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,2,5,3]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #510
 * https://leetcode.cn/problems/check-if-n-and-its-double-exist/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1346.Check%20If%20N%20and%20Its%20Double%20Exist/README.md
 */
public class LT1346CheckIfNAndItsDoubleExist {
    public boolean checkIfExist(int[] arr) {
        return new Method1.Solution().checkIfExist(arr);
    }

    /**
     * 解法 1 · 哈希表
     * 是否存在 $i \neq j$ 使 $arr[i]=2\,arr[j]$。双重循环在 $n ≤ 500$ 可过，但一遍哈希即可：扫描时若 $2x$ 或（偶数时） $x/2$ 已出现则成功，否则把 $x$ 放入集合。集合只含左侧元素，自然保证下标不同。 我们定义一个哈希表 $s$，用于记录访问过的元素。 遍历数组 $arr$，对于每个元素 $x$，如果 $x$ 的两倍或者 $x$ 的一半在哈希表 $s$ 中，那么返回 `true`。否则将 $x$ 加入哈希表 $s$。 若遍历结束后没有找到满足条件的元素，返回 `false`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1346.Check%20If%20N%20and%20Its%20Double%20Exist/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkIfExist(int[] arr) {
                Set<Integer> s = new HashSet<>();
                for (int x : arr) {
                    if (s.contains(x * 2) || ((x % 2 == 0 && s.contains(x / 2)))) {
                        return true;
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  [10] → [2,10]。
                    s.add(x);
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1346_check_if_n_and_its_double_exist/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean checkIfExist(int[] arr) {
                for (int i = 0; i < arr.length; i++) {
                    for (int j = 0; j < arr.length; j++) {
                        if (i != j && (arr[i] * 2 == arr[j] || arr[i] == arr[j] * 2)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1346, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1346,\"name\":\"checkIfExist\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,2,5,3]],\"expected\":true},{\"inputs\":[[3,1,7,11]],\"expected\":false}]}";
}
