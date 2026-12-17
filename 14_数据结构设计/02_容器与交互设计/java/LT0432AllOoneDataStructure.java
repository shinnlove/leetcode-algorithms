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
 * LeetCode 432 · 全 O(1) 的数据结构 / All O`one Data Structure · Hard
 * 配套笔记  ../LT_0432_数据结构设计_全_O(1)_的数据结构.md
 * 双向计数桶连接相邻频率，单个键每次只增减一。
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #291
 * https://leetcode.cn/problems/all-oone-data-structure/
 * 哈希集合
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/432.%20All%20O%60one%20Data%20Structure
 */
public class LT0432AllOoneDataStructure {
    /**
     * 解法 1 · 哈希集合
     * 时间 O(1)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/432.%20All%20O%60one%20Data%20Structure
     */
    public static class Method1 {
        public static class Node {
          public int count;
          public Set<String> keys = new HashSet<>();
          public Node prev = null;
          public Node next = null;
          public Node(int count) {
            this.count = count;
          }
          public Node(int count, String key) {
            this.count = count;
            // 样例 1 中，观察本行执行后 keys 的变化（节选）  ["hello"] → ["leet"]。
            keys.add(key);
          }
        }

        public static class AllOne {
          public AllOne() {
            head.next = tail;
            tail.prev = head;
          }

          public void inc(String key) {
            if (keyToNode.containsKey(key))
              incrementExistingKey(key);
            else
              addNewKey(key);
          }

          public void dec(String key) {
            // It is guaranteed that key exists in the data structure before the
            // decrement.
            decrementExistingKey(key);
          }

          public String getMaxKey() {
            return tail.prev == head ? "" : tail.prev.keys.iterator().next();
          }

          public String getMinKey() {
            return head.next == tail ? "" : head.next.keys.iterator().next();
          }

          private Map<String, Node> keyToNode = new HashMap<>();
          private Node head = new Node(0);
          private Node tail = new Node(0);

          // Adds a new node with frequency 1.
          private void addNewKey(final String key) {
            if (head.next.count == 1)
              head.next.keys.add(key);
            else
              insertAfter(head, new Node(1, key));
            keyToNode.put(key, head.next);
          }

          // Increments the frequency of the key by 1.
          private void incrementExistingKey(final String key) {
            Node node = keyToNode.get(key);
            node.keys.remove(key);

            if (node.next == tail || node.next.count > node.count + 1)
              insertAfter(node, new Node(node.count + 1));

            node.next.keys.add(key);
            keyToNode.put(key, node.next);

            if (node.keys.isEmpty())
              remove(node);
          }

          // Decrements the count of the key by 1.
          private void decrementExistingKey(final String key) {
            Node node = keyToNode.get(key);
            node.keys.remove(key);

            if (node.count > 1) {
              if (node.prev == head || node.prev.count != node.count - 1)
                insertAfter(node.prev, new Node(node.count - 1));
              node.prev.keys.add(key);
              keyToNode.put(key, node.prev);
            } else {
              keyToNode.remove(key);
            }

            if (node.keys.isEmpty())
              remove(node);
          }

          private void insertAfter(Node node, Node newNode) {
            newNode.prev = node;
            newNode.next = node.next;
            node.next.prev = newNode;
            node.next = newNode;
          }

          private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(432, new Class<?>[]{Method1.AllOne.class}, CASES);
    }

    private static final String CASES = "{\"id\":432,\"name\":\"AllOne\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"AllOne\",\"inc\",\"inc\",\"getMaxKey\",\"getMinKey\",\"inc\",\"getMaxKey\",\"getMinKey\"],[[],[\"hello\"],[\"hello\"],[],[],[\"leet\"],[],[]]],\"expected\":[null,null,null,\"hello\",\"hello\",null,\"hello\",\"leet\"]}]}";
}
