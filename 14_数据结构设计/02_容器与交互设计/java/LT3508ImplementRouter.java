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
 * LeetCode 3508 · 设计路由器 / Implement Router · Medium
 * 配套笔记  ../LT_3508_数据结构设计_设计路由器.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1485
 * https://leetcode.cn/problems/implement-router/
 * 哈希表 + 队列 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
 */
public class LT3508ImplementRouter {
    /**
     * 解法 1 · 哈希表 + 队列 + 二分查找
     * 路由器需同时去重、按到达顺序淘汰最旧包，以及按目的地与时间窗口计数。源地址与目的地不超过 $2× 10^5$，时间戳不超过 $10^9$，三元组需要 $18+18+30$ 位，无法装进一个 $64$ 位整数，因此集合直接保存三元组。队列保存当前缓存，长度达到上限时弹出队首。 同一目的地的时间戳单调追加，转发只移动该目的地的左端指针，故 $getCount$ 可在未转发的后缀上二分。三者合用即可满足所有操作的复杂度要求。
     * 对于 addPacket 方法，我们计算数据包的哈希值，如果已经存在于 vis 中，则返回 false；否则将其添加到 vis 中，并检查当前队列的大小是否超过内存限制，如果超过则调用 forwardPacket 方法移除最旧的数据包，然后将新数据包添加到队列中，并将时间戳添加到对应目标地址的时间戳列表中，最后返回 true。时间复杂度为 O(1)。 对于 forwardPacket 方法，如果队列为空则返回空数组；否则移除队列头部的数据包，并从 vis 中删除其哈希值，更新对应目标地址的已转发数据包数量，最后返回该数据包。时间复杂度为 O(1)。 对于 getCount 方法，我们获取对应目标地址的时间戳列表和已转发数据包数量，然后使用二分查找找到时间戳在指定范围内的数量，最后返回该数量。时间复杂度为 O(log n)，其中 n 是时间戳列表的长度。 空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
     */
    public static class Method1 {
        public static class Router {
            private int lim;
            private Set<Key> vis = new HashSet<>();
            private Deque<int[]> q = new ArrayDeque<>();
            private Map<Integer, Integer> idx = new HashMap<>();
            private Map<Integer, List<Integer>> d = new HashMap<>();

            public Router(int memoryLimit) {
                this.lim = memoryLimit;
            }

            public boolean addPacket(int source, int destination, int timestamp) {
                Key x = f(source, destination, timestamp);
                if (vis.contains(x)) {
                    return false;
                }
                vis.add(x);
                if (q.size() >= lim) {
                    forwardPacket();
                }
                q.offer(new int[] {source, destination, timestamp});
                // 1. 只有第一次遇到键 destination 才创建并写入 d，后续操作都复用同一份值。
                d.computeIfAbsent(destination, k -> new ArrayList<>()).add(timestamp);
                return true;
            }

            public int[] forwardPacket() {
                if (q.isEmpty()) {
                    return new int[] {};
                }
                int[] packet = q.poll();
                // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2。
                int s = packet[0], d_ = packet[1], t = packet[2];
                vis.remove(f(s, d_, t));
                // 3. idx 用 d_ 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                idx.merge(d_, 1, Integer::sum);
                return new int[] {s, d_, t};
            }

            private Key f(int a, int b, int c) {
                return new Key(a, b, c);
            }

            private record Key(int a, int b, int c) {}

            public int getCount(int destination, int startTime, int endTime) {
                List<Integer> ls = d.getOrDefault(destination, List.of());
                // 4. 查 idx 时，键 destination 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                int k = idx.getOrDefault(destination, 0);
                int i = lowerBound(ls, startTime, k);
                int j = lowerBound(ls, endTime + 1, k);
                return j - i;
            }

            private int lowerBound(List<Integer> list, int target, int fromIndex) {
                int l = fromIndex, r = list.size();
                while (l < r) {
                    int m = (l + r) >>> 1;
                    if (list.get(m) < target) {
                        l = m + 1;
                    } else {
                        r = m;
                    }
                }
                return l;
            }
        }

        /**
         * Your Router object will be instantiated and called as such:
         * Router obj = new Router(memoryLimit);
         * boolean param_1 = obj.addPacket(source,destination,timestamp);
         * int[] param_2 = obj.forwardPacket();
         * int param_3 = obj.getCount(destination,startTime,endTime);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(3508, new Class<?>[]{Method1.Router.class}, CASES);
    }

    private static final String CASES = "{\"id\":3508,\"name\":\"Router\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Router\",\"addPacket\",\"addPacket\",\"addPacket\",\"addPacket\",\"addPacket\",\"forwardPacket\",\"addPacket\",\"getCount\"],[[3],[1,4,90],[2,5,90],[1,4,90],[3,5,95],[4,5,105],[],[5,2,110],[5,100,110]]],\"expected\":[null,true,true,false,true,true,[2,5,90],true,1]},{\"inputs\":[[\"Router\",\"addPacket\",\"forwardPacket\",\"forwardPacket\"],[[2],[7,4,90],[],[]]],\"expected\":[null,true,[7,4,90],[]]}]}";
}
