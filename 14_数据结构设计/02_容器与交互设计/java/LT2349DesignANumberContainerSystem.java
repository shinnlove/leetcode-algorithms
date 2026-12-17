package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 2349 · 设计数字容器系统 / Design a Number Container System · Medium
 * 配套笔记  ../LT_2349_数据结构设计_设计数字容器系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1489
 * https://leetcode.cn/problems/design-a-number-container-system/
 * 哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2349.Design%20a%20Number%20Container%20System/README.md
 */
public class LT2349DesignANumberContainerSystem {
    /**
     * 解法 1 · 哈希表 + 有序集合
     * 需要改下标上的数，并查询某数出现的最小下标。操作达 $10^5$，线性扫描不可行。 哈希表 $d$ 记每个下标的当前值，有序集合 $g[number]$ 记该值的全部下标。修改时先从旧集合删除再插入新集合； $find$ 取有序集合首元。
     * 调用 change 方法时，我们先判断下标是否已经存在，如果存在，我们就将原来的数字从对应的下标集合中删除，然后将新的数字添加到对应的下标集合中。时间复杂度 O(log n)。 调用 find 方法时，我们直接返回对应数字的下标集合的第一个元素即可。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 为数字的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2349.Design%20a%20Number%20Container%20System/README.md
     */
    public static class Method1 {
        public static class NumberContainers {
            private Map<Integer, Integer> d = new HashMap<>();
            private Map<Integer, TreeSet<Integer>> g = new HashMap<>();

            public NumberContainers() {
            }

            public void change(int index, int number) {
                if (d.containsKey(index)) {
                    int oldNumber = d.get(index);
                    g.get(oldNumber).remove(index);
                }
                d.put(index, number);
                // 1. 只有第一次遇到键 number 才创建并写入 g，后续操作都复用同一份值。
                g.computeIfAbsent(number, k -> new TreeSet<>()).add(index);
            }

            public int find(int number) {
                // 2. 样例 1 中，观察本行执行后 ids 的变化（节选）  null → [1,2,3,5] → [2,3,5]。
                var ids = g.get(number);
                return ids == null || ids.isEmpty() ? -1 : ids.first();
            }
        }

        /**
         * Your NumberContainers object will be instantiated and called as such:
         * NumberContainers obj = new NumberContainers();
         * obj.change(index,number);
         * int param_2 = obj.find(number);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(2349, new Class<?>[]{Method1.NumberContainers.class}, CASES);
    }

    private static final String CASES = "{\"id\":2349,\"name\":\"NumberContainers\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"NumberContainers\",\"find\",\"change\",\"change\",\"change\",\"change\",\"find\",\"change\",\"find\"],[[],[10],[2,10],[1,10],[3,10],[5,10],[10],[1,20],[10]]],\"expected\":[null,-1,null,null,null,null,1,null,2]}]}";
}
