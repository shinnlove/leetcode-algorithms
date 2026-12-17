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
 * LeetCode 705 · 设计哈希集合 / Design HashSet · Easy
 * 配套笔记  ../LT_0705_数组与哈希_设计哈希集合.md
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #653
 * https://leetcode.cn/problems/design-hashset/
 * 静态数组实现、数组嵌套链表、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-hashset.md
 */
public class LT0705DesignHashset {
    /**
     * 解法 1 · 静态数组实现
     * 需要实现不含重复键的集合，键的范围是 $[0, 10^6]$，操作次数不超过 $10^4$。用平衡树或哈希表库函数可以完成，但题目意在自行设计底层存储。 键本身已是非负整数且上界固定，可直接作为下标。开辟长度为 $10^6+1$ 的布尔数组，添加、删除、查询都变成对单个位置的读写，均为 $O(1)$。 空间与值域成正比而非与操作次数成正比，在本题限制下可以接受。 直接创建一个大小为 $1000001$ 的数组，初始时数组中的每个元素都为 `false`，表示哈希集合中不存在该元素。 往哈希集合添加元素时，将数组中对应位置的值置为 `true`；删除元素时，将数组中对应位置的值置为 `false`；当查询元素是否存在时，直接返回数组中对应位置的值即可。
     * 以上操作的时间复杂度均为 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
     */
    public static class Method1 {
        public static class MyHashSet {
            private boolean[] data = new boolean[1000001];

            public MyHashSet() {
            }

            public void add(int key) {
                data[key] = true;
            }

            public void remove(int key) {
                data[key] = false;
            }

            public boolean contains(int key) {
                return data[key];
            }
        }
    }

    /**
     * 解法 2 · 数组嵌套链表
     * 方法一用值域大小的数组换取 $O(1)$，当值域远大于实际键数时空间浪费明显。本题操作只有 $10^4$ 次，真正存放的键很少。 将键对较小的模数取余，散列到固定桶中，每个桶用链表存放冲突键。查找、插入、删除先定位桶再线性扫描该桶，期望长度很短。 取 $SIZE=1000$，空间降到与桶数同阶，单次操作期望接近常数。 我们也可以开辟一个大小为 `SIZE=1000` 的数组，数组的每个位置是一个链表。
     * 以上操作的时间复杂度均为 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
     */
    public static class Method2 {
        public static class MyHashSet {
            private static final int SIZE = 1000;
            private LinkedList[] data;

            public MyHashSet() {
                data = new LinkedList[SIZE];
                for (int i = 0; i < SIZE; ++i) {
                    data[i] = new LinkedList<Integer>();
                }
            }

            public void add(int key) {
                if (contains(key)) {
                    return;
                }
                int idx = hash(key);
                data[idx].addFirst(key);
            }

            public void remove(int key) {
                if (!contains(key)) {
                    return;
                }
                int idx = hash(key);
                data[idx].remove(Integer.valueOf(key));
            }

            public boolean contains(int key) {
                // 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 2 → 1 → 3。
                int idx = hash(key);
                Iterator<Integer> it = data[idx].iterator();
                while (it.hasNext()) {
                    Integer e = it.next();
                    if (e == key) {
                        return true;
                    }
                }
                return false;
            }

            private int hash(int key) {
                return key % SIZE;
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * We can compress the boolean array approach by using individual bits instead of booleans. Each integer stores 32 bits, so we need only about 31251 integers to cover 1000000+ keys. We use bit operations to set, clear, and check individual bits. This reduces memory usage by a factor of 32 compared to a boolean array.
     * 时间: O(1) for each function call. 空间: O(k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-hashset.md
     */
    public static class Method3 {
        public static class MyHashSet {
            private int[] set;

            public MyHashSet() {
                // key is in the range [0, 1000000]
                // 31251 * 32 = 1000032
                set = new int[31251];
            }

            public void add(int key) {
                set[key / 32] |= getMask(key);
            }

            public void remove(int key) {
                if (contains(key)) {
                    set[key / 32] ^= getMask(key);
                }
            }

            public boolean contains(int key) {
                return (set[key / 32] & getMask(key)) != 0;
            }

            private int getMask(int key) {
                return 1 << (key % 32);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(705, new Class<?>[]{Method1.MyHashSet.class, Method2.MyHashSet.class, Method3.MyHashSet.class}, CASES);
    }

    private static final String CASES = "{\"id\":705,\"name\":\"MyHashSet\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyHashSet\",\"add\",\"add\",\"contains\",\"contains\",\"add\",\"contains\",\"remove\",\"contains\"],[[],[1],[2],[1],[3],[2],[2],[2],[2]]],\"expected\":[null,null,null,true,false,null,true,null,false]}]}";
}
