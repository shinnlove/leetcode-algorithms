package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Set;
import java.util.HashSet;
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
 * LeetCode 1441 · 用栈操作构建数组 / Build an Array With Stack Operations · Medium
 * 配套笔记  ../LT_1441_栈与队列_用栈操作构建数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3],3] → ["Push","Push","Pop","Push"]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1354
 * https://leetcode.cn/problems/build-an-array-with-stack-operations/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
 */
public class LT1441BuildAnArrayWithStackOperations {
    public List<String> buildArray(int[] target, int n) {
        return new Method1.Solution().buildArray(target, n);
    }

    /**
     * 解法 1 · 模拟
     * 流是 $1,2,\ldots,n$， $target$ 严格递增。对 $target$ 中未出现的数必须 $Push$ 再立刻 $Pop$，出现的数只 $Push$。 用指针 $cur$ 表示下一个读入的数，对每个目标值 $x$，先把空隙填成 Push/Pop，再 Push $x$。 $n≤ 100$，模拟即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 target 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> buildArray(int[] target, int n) {
                List<String> ans = new ArrayList<>();
                int cur = 1;
                for (int x : target) {
                    // 1. 边界自测  令 cur 恰好等于 x，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (cur < x) {
                        ans.addAll(List.of("Push", "Pop"));
                        ++cur;
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["Push"] → ["Push","Push","Pop","Push"]。
                    ans.add("Push");
                    ++cur;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1441_build_an_array_with_stack_operations/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<String> buildArray(int[] target, int n) {
                List<String> result = new ArrayList<>();
                Set<Integer> set = new HashSet<>();
                for (int i : target) {
                    // 样例 1 中，观察本行执行后 set 的变化（节选）  [1] → [1,3]。
                    set.add(i);
                }
                int max = target[target.length - 1];
                for (int i = 1; i <= n; i++) {
                    if (!set.contains(i)) {
                        result.add("Push");
                        result.add("Pop");
                    } else {
                        result.add("Push");
                    }
                    if (i == max) {
                        break;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1441, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1441,\"name\":\"buildArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3],3],\"expected\":[\"Push\",\"Push\",\"Pop\",\"Push\"]},{\"inputs\":[[1,2,3],3],\"expected\":[\"Push\",\"Push\",\"Push\"]},{\"inputs\":[[1,2],4],\"expected\":[\"Push\",\"Push\"]}]}";
}
