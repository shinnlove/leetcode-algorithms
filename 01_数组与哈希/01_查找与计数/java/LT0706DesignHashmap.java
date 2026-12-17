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
 * LeetCode 706 · 设计哈希映射 / Design HashMap · Easy
 * 配套笔记  ../LT_0706_数组与哈希_设计哈希映射.md
 * 从接口设计理解哈希桶与冲突处理。
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #293
 * https://leetcode.cn/problems/design-hashmap/
 * 静态数组实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0706.Design%20HashMap/README.md
 */
public class LT0706DesignHashmap {
    /**
     * 解法 1 · 静态数组实现
     * 需要实现键值映射，键与值均在 $[0, 10^6]$，操作不超过 $10^4$ 次。与哈希集合类似，键可直接当作下标。 开辟长度为 $10^6+1$ 的数组，用 $-1$ 表示缺省。 $put$、 $get$、 $remove$ 分别写成赋值、读取和写回 $-1$，均为 $O(1)$。 值域与键域相同，哨兵 $-1$ 不会与合法值冲突。空间按值域分配，在本题限制下可行。 直接创建一个大小为 $1000001$ 的数组，初始时数组中的每个元素都为 $-1$，表示哈希表中不存在该键值对。 调用 $put$ 方法时，将数组中对应的位置赋值为 `value`；调用 $get$ 方法时，返回数组中对应的位置的值；调用 $remove$ 方法时，将数组中对应的位置赋值为 $-1$。
     * 以上操作，时间复杂度均为 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0706.Design%20HashMap/README.md
     */
    public static class Method1 {
        public static class MyHashMap {
            private int[] data = new int[1000001];

            public MyHashMap() {
                Arrays.fill(data, -1);
            }

            public void put(int key, int value) {
                data[key] = value;
            }

            public int get(int key) {
                return data[key];
            }

            public void remove(int key) {
                data[key] = -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(706, new Class<?>[]{Method1.MyHashMap.class}, CASES);
    }

    private static final String CASES = "{\"id\":706,\"name\":\"MyHashMap\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyHashMap\",\"put\",\"put\",\"get\",\"get\",\"put\",\"get\",\"remove\",\"get\"],[[],[1,1],[2,2],[1],[3],[2,1],[2],[2],[2]]],\"expected\":[null,null,null,1,-1,null,1,null,-1]}]}";
}
