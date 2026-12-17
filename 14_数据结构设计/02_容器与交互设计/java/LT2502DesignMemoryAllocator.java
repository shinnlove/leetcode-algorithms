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
 * LeetCode 2502 · 设计内存分配器 / Design Memory Allocator · Medium
 * 配套笔记  ../LT_2502_数据结构设计_设计内存分配器.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #514
 * https://leetcode.cn/problems/design-memory-allocator/
 * 模拟、哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
 */
public class LT2502DesignMemoryAllocator {
    /**
     * 解法 1 · 模拟
     * 分配需在下标最小的连续空闲段中放入 $size$ 个单元，释放则回收某一 $mID$ 占据的全部单元。 $n,q≤ 10^3$，即便每次扫描整段内存也只需 $O(nq)$。 为此用长度为 $n$ 的数组标记占用：空闲记 $0$，分配时累计连续 $0$ 的个数，凑满 $size$ 后写入 $mID$；释放时扫一遍把等于 $mID$ 的位置清零并计数。 题目数据范围不大，可以直接用数组模拟内存空间。 初始化时，将数组中的每个元素置为 $0$，表示空闲。 当调用 `allocate` 方法时，遍历数组，找到连续的 $size$ 个空闲内存单元，将其置为 $mID$，并返回第一个下标。 当调用 `free` 方法时，遍历数组，将所有等于 $mID$ 的内存单元置为 $0$，表示空闲。
     * 时间复杂度 O(nq)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
     */
    public static class Method1 {
        public static class Allocator {
            private int[] m;

            public Allocator(int n) {
                m = new int[n];
            }

            public int allocate(int size, int mID) {
                // 分配需在下标最小的连续空闲段中放入 size 个单元，释放则回收某一 mID 占据的全部单元。 n,q\le 10^3，即便每次扫描整段内存也只需 O(nq)。 为此用长度为 n 的数组标记占用：空闲记 0，分配时累计连续 0 的个数，凑满 size 后写入 mID；释放时扫一遍把等于 mID 的位置清零并计数。
                int cnt = 0;
                for (int i = 0; i < m.length; ++i) {
                    if (m[i] > 0) {
                        cnt = 0;
                    } else if (++cnt == size) {
                        Arrays.fill(m, i - size + 1, i + 1, mID);
                        return i - size + 1;
                    }
                }
                return -1;
            }

            public int freeMemory(int mID) {
                int ans = 0;
                for (int i = 0; i < m.length; ++i) {
                    if (m[i] == mID) {
                        m[i] = 0;
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + 有序集合
     * 方法一对每次调用都线性扫描整段内存。若只维护已占用区间，则空闲段是相邻占用块之间的空隙。 用有序集合保存占用区间并在两端各放哨兵 $(-1,-1)$ 与 $(n,n)$，分配时按空隙长度做首次适配；再用哈希表记录每个 $mID$ 对应的若干区间，释放时按块删除。单次代价降为对占用块数量的对数。 我们可以用有序集合维护所有已分配的内存单元的起始下标和结束下标，其中起始下标为键，结束下标为值；另外用哈希表维护 $mID$ 和其对应的内存单元的起始下标。 当调用 `allocate` 方法时，遍历有序集合，找到第一个长度大于等于 `size` 的空闲区间，将其分配给 $mID$，并更新有序集合。然后将 $mID$ 和其对应的内存单元的起始下标加入哈希表。 当调用 `free` 方法时，从哈希表中找到 $mID$ 对应的内存单元的起始下标，然后将其从有序集合中删除，再将 $mID$ 从哈希表中删除。
     * 时间复杂度 O(q log n)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
     */
    public static class Method2 {
        public static class Allocator {
            private TreeMap<Integer, Integer> tm = new TreeMap<>();
            private Map<Integer, List<Integer>> d = new HashMap<>();

            public Allocator(int n) {
                tm.put(-1, -1);
                tm.put(n, n);
            }

            public int allocate(int size, int mID) {
                // 方法一对每次调用都线性扫描整段内存。若只维护已占用区间，则空闲段是相邻占用块之间的空隙。 用有序集合保存占用区间并在两端各放哨兵 (-1,-1) 与 (n,n)，分配时按空隙长度做首次适配；再用哈希表记录每个 mID 对应的若干区间，释放时按块删除。单次代价降为对占用块数量的对数。
                int s = -1;
                for (Map.Entry<Integer,Integer> entry : tm.entrySet()) {
                    int v = entry.getKey();
                    if (s != -1) {
                        int e = v - 1;
                        if (e - s + 1 >= size) {
                            tm.put(s, s + size - 1);
                            // 1. 只有第一次遇到键 mID 才创建并写入 d，后续操作都复用同一份值。
                            d.computeIfAbsent(mID, k -> new ArrayList<>()).add(s);
                            return s;
                        }
                    }
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  0 → 0 → 1 → 0。
                    s = entry.getValue() + 1;
                }
                return -1;
            }

            public int freeMemory(int mID) {
                int ans = 0;
                for (int s : d.getOrDefault(mID, Arrays.asList())) {
                    int e = tm.remove(s);
                    ans += e - s + 1;
                }
                d.remove(mID);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2502, new Class<?>[]{Method1.Allocator.class, Method2.Allocator.class}, CASES);
    }

    private static final String CASES = "{\"id\":2502,\"name\":\"Allocator\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Allocator\",\"allocate\",\"allocate\",\"allocate\",\"freeMemory\",\"allocate\",\"allocate\",\"allocate\",\"freeMemory\",\"allocate\",\"freeMemory\"],[[10],[1,1],[1,2],[1,3],[2],[3,4],[1,1],[1,1],[1],[10,2],[7]]],\"expected\":[null,0,1,2,1,3,1,6,3,-1,0]}]}";
}
