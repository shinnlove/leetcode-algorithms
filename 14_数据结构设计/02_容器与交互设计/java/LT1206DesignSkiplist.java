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
 * LeetCode 1206 · 设计跳表 / Design Skiplist · Hard
 * 配套笔记  ../LT_1206_数据结构设计_设计跳表.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #709
 * https://leetcode.cn/problems/design-skiplist/
 * 数据结构
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1206.Design%20Skiplist/README.md
 */
public class LT1206DesignSkiplist {
    /**
     * 解法 1 · 数据结构
     * 每次操作可达 $5× 10^4$，有序数组插入删除为线性，平衡树虽可达 $O(log n)$ 但实现偏重。跳表用多层前向指针模拟平衡树的分层索引：底层存全部键，上层稀疏抽样。 查找、插入、删除都从最高层向下降到不超过目标的最近节点，再进入下一层，期望跳跃次数为对数。新节点层数以概率 $p$ 向上生长，使高层保持稀疏。 实现上用带头节点的多层链表， $find\_closest$ 在一层内滑到最接近目标的位置； $random\_level$ 决定新节点高度。期望每步 $O(log n)$，空间与节点数及层高成正比。 跳表的核心思想是使用多个“层级”来存储数据，每一层都相当于一个索引。数据从底层的链表开始逐渐上升到更高层级的链表，最终形成一个多层链表结构。每一层的节点只包含部分数据，这样就可以通过跳跃来减少查找的时间。
     * 上述操作的时间复杂度为 O(log n)，其中 n 为跳表的节点数。空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1206.Design%20Skiplist/README.md
     */
    public static class Method1 {
        public static class Skiplist {
            private static final int MAX_LEVEL = 32;
            private static final double P = 0.25;
            private static final Random RANDOM = new Random();
            private final Node head = new Node(-1, MAX_LEVEL);
            private int level = 0;

            public Skiplist() {
            }

            public boolean search(int target) {
                // 每次操作可达 5\times 10^4，有序数组插入删除为线性，平衡树虽可达 O(\log n) 但实现偏重。跳表用多层前向指针模拟平衡树的分层索引：底层存全部键，上层稀疏抽样。 查找、插入、删除都从最高层向下降到不超过目标的最近节点，再进入下一层，期望跳跃次数为对数。新节点层数以概率 p 向上生长，使高层保持稀疏。 实现上用带头节点的多层链表， find\_closest 在一层内滑到最接近目标的位置； random\_level 决定新节点高度。期望每步 O(\log n)，空间与节点数及层高成正比。
                Node curr = head;
                for (int i = level - 1; i >= 0; --i) {
                    curr = findClosest(curr, i, target);
                    if (curr.next[i] != null && curr.next[i].val == target) {
                        return true;
                    }
                }
                return false;
            }

            public void add(int num) {
                Node curr = head;
                int lv = randomLevel();
                Node node = new Node(num, lv);
                // level 是滚动维护的历史最大值。新候选 lv 不能改进时保留原值。
                level = Math.max(level, lv);
                for (int i = level - 1; i >= 0; --i) {
                    curr = findClosest(curr, i, num);
                    if (i < lv) {
                        node.next[i] = curr.next[i];
                        curr.next[i] = node;
                    }
                }
            }

            public boolean erase(int num) {
                Node curr = head;
                boolean ok = false;
                for (int i = level - 1; i >= 0; --i) {
                    curr = findClosest(curr, i, num);
                    if (curr.next[i] != null && curr.next[i].val == num) {
                        curr.next[i] = curr.next[i].next[i];
                        ok = true;
                    }
                }
                while (level > 1 && head.next[level - 1] == null) {
                    --level;
                }
                return ok;
            }

            private Node findClosest(Node curr, int level, int target) {
                while (curr.next[level] != null && curr.next[level].val < target) {
                    curr = curr.next[level];
                }
                return curr;
            }

            private static int randomLevel() {
                int level = 1;
                while (level < MAX_LEVEL && RANDOM.nextDouble() < P) {
                    ++level;
                }
                return level;
            }

            static class Node {
                int val;
                Node[] next;

                Node(int val, int level) {
                    this.val = val;
                    next = new Node[level];
                }
            }
        }
    }


    /**
     * 解法 2 · BFS
     * 时间 Constructor: O(1) search(target: int): O(log n) add(num: int): O(log n) erase(num: int): O(log n)，空间 O(／add()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1206.%20Design%20Skiplist
     */
    public static class Method2 {
        public static class Node {
          public int val;
          public Node next;
          public Node down;
          public Node(int val, Node next, Node down) {
            this.val = val;
            this.next = next;
            this.down = down;
          }
        }

        public static class Skiplist {
          public boolean search(int target) {
            for (Node node = dummy; node != null; node = node.down) {
              node = advance(node, target);
              if (node.next != null && node.next.val == target)
                return true;
            }
            return false;
          }

          public void add(int num) {
            // Collect nodes that are before the insertion point.
            Deque<Node> nodes = new ArrayDeque<>();
            for (Node node = dummy; node != null; node = node.down) {
              node = advance(node, num);
              nodes.push(node);
            }

            Node down = null;
            boolean shouldInsert = true;
            while (shouldInsert && !nodes.isEmpty()) {
              Node prev = nodes.poll();
              prev.next = new Node(num, prev.next, down);
              down = prev.next;
              // 样例 1 中，观察本行执行后 shouldInsert 的变化（节选）  false → true → false → false。
              shouldInsert = Math.random() < 0.5;
            }

            // Create a topmost new level dummy that points to the existing dummy.
            if (shouldInsert)
              dummy = new Node(-1, null, dummy);
          }

          public boolean erase(int num) {
            boolean found = false;
            for (Node node = dummy; node != null; node = node.down) {
              node = advance(node, num);
              if (node.next != null && node.next.val == num) {
                node.next = node.next.next;
                found = true;
              }
            }
            return found;
          }

          private Node dummy = new Node(-1, null, null);

          private Node advance(Node node, int target) {
            while (node.next != null && node.next.val < target)
              node = node.next;
            return node;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1206, new Class<?>[]{Method1.Skiplist.class, Method2.Skiplist.class}, CASES);
    }

    private static final String CASES = "{\"id\":1206,\"name\":\"Skiplist\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Skiplist\",\"add\",\"add\",\"add\",\"search\",\"add\",\"search\",\"erase\",\"erase\",\"search\"],[[],[1],[2],[3],[0],[4],[1],[0],[1],[1]]],\"expected\":[null,null,null,null,false,null,true,false,true,false]}]}";
}
