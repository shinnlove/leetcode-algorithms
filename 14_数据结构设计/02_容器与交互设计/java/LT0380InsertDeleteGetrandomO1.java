package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 380 · O(1) 时间插入、删除和获取随机元素 / Insert Delete GetRandom O(1) · Medium
 * 配套笔记  ../LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md
 * 数组支持随机下标，哈希支持定位，删除与末尾交换。
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #69
 * https://leetcode.cn/problems/insert-delete-getrandom-o1/
 * 稠密数组与位置哈希，交换末项删除、留下空槽，拒绝采样并按占用率压紧、哈希集合上的水塘采样
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
 * 本版依据题面独立实现
 */
public class LT0380InsertDeleteGetrandomO1 {
    /**
     * 解法 1 · 稠密数组与位置哈希，交换末项删除
     * 集合支持插入、删除与等概率随机，均须 $O(1)$。仅哈希表无法按下标随机；仅动态数组删除为 $O(n)$。 数组存元素，哈希表存下标。插入追加到末尾；删除时与末尾交换再弹出，并更新被换元素的下标。随机即在数组上 `choice`。 我们定义一个动态列表 $q$，用于存储集合中的元素，定义一个哈希表 $d$，用于存储每个元素在 $q$ 中的下标。 插入元素时，如果元素已经存在于哈希表 $d$ 中，直接返回 `false`；否则，我们将元素插入到动态列表 $q$ 的末尾，同时将元素和其在 $q$ 中的下标插入到哈希表 $d$ 中，最后返回 `true`。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为集合中元素的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
     */
    public static class Method1 {
        public static class RandomizedSet {
            private Map<Integer, Integer> d = new HashMap<>();
            private List<Integer> q = new ArrayList<>();
            private Random rnd = new Random();

            public RandomizedSet() {
            }

            public boolean insert(int val) {
                // 集合支持插入、删除与等概率随机，均须 O(1)。仅哈希表无法按下标随机；仅动态数组删除为 O(n)。 数组存元素，哈希表存下标。插入追加到末尾；删除时与末尾交换再弹出，并更新被换元素的下标。随机即在数组上 choice。
                if (d.containsKey(val)) {
                    return false;
                }
                d.put(val, q.size());
                q.add(val);
                return true;
            }

            public boolean remove(int val) {
                if (!d.containsKey(val)) {
                    return false;
                }
                int i = d.get(val);
                d.put(q.get(q.size() - 1), i);
                q.set(i, q.get(q.size() - 1));
                q.remove(q.size() - 1);
                d.remove(val);
                return true;
            }

            public int getRandom() {
                return q.get(rnd.nextInt(q.size()));
            }
        }
    }

    /**
     * 解法 2 · 留下空槽，拒绝采样并按占用率压紧
     * 删除时留下空槽，随机下标触及空槽便重试。当活跃数不足槽数的一半时重新压紧，保证随机命中概率至少约 1/2。每个活跃槽位被选中的条件概率相同。
     * 插入、删除均摊期望 O(1)，取样期望 O(1)，存储 O(n+1)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class RandomizedSet {
            private final Map<Integer,Integer> pos=new HashMap<>();private List<Integer> slots=new ArrayList<>();
            public boolean insert(int v){if(pos.containsKey(v))return false;pos.put(v,slots.size());slots.add(v);return true;}
            public boolean remove(int v){Integer i=pos.remove(v);if(i==null)return false;slots.set(i,null);
                if(slots.size()>2L*pos.size()+1){slots=new ArrayList<>(pos.keySet());for(int j=0;j<slots.size();j++)pos.put(slots.get(j),j);}
                return true;}
            public int getRandom(){for(;;){Integer v=slots.get(ThreadLocalRandom.current().nextInt(slots.size()));if(v!=null)return v;}}
        }
    }

    /**
     * 解法 3 · 哈希集合上的水塘采样
     * 顺序遇到第 j 个活跃元素时以 1/j 概率替换候选。遍历结束每个元素的保留概率均为 1/n，无需维护随机访问数组。
     * 插入、删除期望 O(1)，取样 O(n)，存储 O(n)。取样时间用于与题面要求的 O(1) 版本作对照。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class RandomizedSet {
            private final Set<Integer> values=new HashSet<>();
            public boolean insert(int v){return values.add(v);}
            public boolean remove(int v){return values.remove(v);}
            public int getRandom(){int count=0,chosen=0;for(int v:values)if(ThreadLocalRandom.current().nextInt(++count)==0)chosen=v;return chosen;}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(380, new Class<?>[]{Method1.RandomizedSet.class, Method2.RandomizedSet.class, Method3.RandomizedSet.class}, CASES);
    }

    private static final String CASES = "{\"id\":380,\"name\":\"RandomizedSet\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"RandomizedSet\",\"insert\",\"remove\",\"insert\",\"getRandom\",\"remove\",\"insert\",\"getRandom\"],[[],[1],[2],[2],[],[1],[2],[]]],\"expected\":[null,true,false,true,2,true,false,2]}]}";
}
