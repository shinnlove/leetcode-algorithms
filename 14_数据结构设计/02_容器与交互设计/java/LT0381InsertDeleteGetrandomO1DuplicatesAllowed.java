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
 * LeetCode 381 · O(1) 时间插入、删除和获取随机元素 - 允许重复 / Insert Delete GetRandom O(1) - Duplicates allowed · Hard
 * 配套笔记  ../LT_0381_数据结构设计_O(1)_时间插入、删除和获取随机元素_-_允许重复.md
 * 允许重复值时索引映射改为索引集合。
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #491
 * https://leetcode.cn/problems/insert-delete-getrandom-o1-duplicates-allowed/
 * 哈希计数
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/381.%20Insert%20Delete%20GetRandom%20O%281%29%20-%20Duplicates%20allowed
 */
public class LT0381InsertDeleteGetrandomO1DuplicatesAllowed {
    /**
     * 解法 1 · 哈希计数
     * 时间 O(1)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/381.%20Insert%20Delete%20GetRandom%20O%281%29%20-%20Duplicates%20allowed
     */
    public static class Method1 {
        public static class RandomizedCollection {
          public boolean insert(int val) {
            valToIndices.putIfAbsent(val, new ArrayList<>());
            valToIndices.get(val).add(items.size());
            items.add(new Item(val, valToIndices.get(val).size() - 1));
            return valToIndices.get(val).size() == 1;
          }

          public boolean remove(int val) {
            if (!valToIndices.containsKey(val))
              return false;

            final int index = lastIndex(valToIndices.get(val));
            valToIndices.get(last(items).val).set(last(items).indexInMap, index);
            final int indicesSize = valToIndices.get(val).size();
            valToIndices.get(val).remove(indicesSize - 1);
            if (valToIndices.get(val).isEmpty())
              valToIndices.remove(val);
            items.set(index, last(items));
            items.remove(items.size() - 1);
            return true;
          }

          public int getRandom() {
            final int index = rand.nextInt(items.size());
            return items.get(index).val;
          }

          private record Item(int val, int indexInMap) {}

          private Map<Integer, List<Integer>> valToIndices = new HashMap<>();
          private List<Item> items = new ArrayList<>();
          private Random rand = new Random();

          private int lastIndex(List<Integer> indices) {
            return indices.get(indices.size() - 1);
          }

          private Item last(List<Item> items) {
            return items.get(items.size() - 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(381, new Class<?>[]{Method1.RandomizedCollection.class}, CASES);
    }

    private static final String CASES = "{\"id\":381,\"name\":\"RandomizedCollection\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"RandomizedCollection\",\"insert\",\"insert\",\"insert\",\"getRandom\",\"remove\",\"getRandom\"],[[],[1],[1],[2],[],[1],[]]],\"expected\":[null,true,false,true,2,true,1]}]}";
}
