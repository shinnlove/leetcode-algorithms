package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.relink;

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
 * LeetCode 707 · 设计链表 / Design Linked List · Medium
 * 配套笔记  ../LT_0707_链表_设计链表.md
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #538
 * https://leetcode.cn/problems/design-linked-list/
 * 指针引用实现单链表、静态数组实现单链表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
 */
public class LT0707DesignLinkedList {
    /**
     * 解法 1 · 指针引用实现单链表
     * 题目禁止使用内置链表库，需要自行支持按下标访问、头尾插入与按位置删除。调用次数不超过 $2000$，每次从头部走 $O(n)$ 都可以通过。 单链表的瓶颈在于定位第 $index$ 个节点必须顺序走过前驱。用哑节点统一空表与非空表的插入删除，再用 $cnt$ 记录长度，即可把越界判断从遍历中拆出。 头插、尾插都归约为 $addAtIndex$：先走到目标位置的前驱，再改指针。删除同样先定位前驱。各操作时间由遍历长度决定，为 $O(n)$。 我们创建链表虚拟头节点 `dummy`，用变量 $cnt$ 记录当前链表节点个数。 具体的方法如下： 注意：LeetCode 平台已经内置 ListNode 单链表节点类，可以直接使用。
     * - `get(index)`：遍历链表，找到第 index 个节点，返回其值，如果不存在，返回 -1。时间复杂度 O(n)。 - `addAtHead(val)`：创建新节点，将其插入到虚拟头节点后面。时间复杂度 O(1)。 - `addAtTail(val)`：创建新节点，将其插入到链表尾部。时间复杂度 O(n)。 - `addAtIndex(index, val)`：如果 index 等于链表长度，则该节点将附加到链表的末尾。如果 index 大于链表长度，则不会插入节点。如果 index 小于 0，则在头部插入节点。否则，遍历链表，找到第 index 个节点的前一个节点，将新节点插入到该节点后面。时间复杂度 O(n)。 - `deleteAtIndex(index)`：如果索引 index 有效，则删除链表中的第 index 个节点。否则，不做任何操作。时间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class MyLinkedList {
            // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
            private ListNode dummy = new ListNode();
            private int cnt;

            public MyLinkedList() {
            }

            public int get(int index) {
                // 题目禁止使用内置链表库，需要自行支持按下标访问、头尾插入与按位置删除。调用次数不超过 2000，每次从头部走 O(n) 都可以通过。 单链表的瓶颈在于定位第 index 个节点必须顺序走过前驱。用哑节点统一空表与非空表的插入删除，再用 cnt 记录长度，即可把越界判断从遍历中拆出。 头插、尾插都归约为 addAtIndex：先走到目标位置的前驱，再改指针。删除同样先定位前驱。各操作时间由遍历长度决定，为 O(n)。
                if (index < 0 || index >= cnt) {
                    return -1;
                }
                ListNode cur = dummy.next;
                while (index-- > 0) {
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(2) → 链节点(3)。
                    cur = cur.next;
                }
                return cur.val;
            }

            public void addAtHead(int val) {
                addAtIndex(0, val);
            }

            public void addAtTail(int val) {
                addAtIndex(cnt, val);
            }

            public void addAtIndex(int index, int val) {
                if (index > cnt) {
                    return;
                }
                ListNode pre = dummy;
                while (index-- > 0) {
                    pre = pre.next;
                }
                pre.next = new ListNode(val, pre.next);
                ++cnt;
            }

            public void deleteAtIndex(int index) {
                if (index < 0 || index >= cnt) {
                    return;
                }
                ListNode pre = dummy;
                while (index-- > 0) {
                    pre = pre.next;
                }
                ListNode t = pre.next;
                pre.next = t.next;
                // 3. 把 t 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                t.next = null;
                --cnt;
            }
        }
    }

    /**
     * 解法 2 · 静态数组实现单链表
     * 方法一每次插入都动态分配节点。本题节点数很小，分配开销不明显，但在节点更多时频繁 $new$ 会拉高常数。 预先申请两块平行数组分别存放值与后继下标，用递增的 $idx$ 充当节点池，插入改为在池中取下一空位并改写下标，语义与指针链表相同。 $head$ 存首元下标， $cnt$ 仍表示长度。时间复杂度与方法一一致，避免了逐次分配。 在方法一中，我们使用了指针引用的方式，每次动态创建一个链表节点。在链表节点数量达到 $10^5$ 甚至更大时，频繁执行 new 操作，会大大增加程序的执行耗时。 因此，我们可以使用静态数组来实现单链表，预先申请一块大小略大于数据范围的内存空间，每次插入节点时，从数组中取出一个空闲的位置，将新节点插入到该位置，同时更新该位置的前驱和后继节点的指针引用。 我们定义以下几个变量，其中： - $head$ 存放链表头节点的索引，初始时指向 $-1$。 - `e` 存放链表所有节点的值（预先申请）。
     * 单链表按下标定位最坏 O(n)，已定位的链接操作 O(1)；存储 O(C)，C 为预留数组容量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
     */
    public static class Method2 {
        public static class MyLinkedList {
            private int[] e = new int[1010];
            private int[] ne = new int[1010];
            private int head = -1;
            private int idx;
            private int cnt;

            public MyLinkedList() {
            }

            public int get(int index) {
                // 方法一每次插入都动态分配节点。本题节点数很小，分配开销不明显，但在节点更多时频繁 new 会拉高常数。 预先申请两块平行数组分别存放值与后继下标，用递增的 idx 充当节点池，插入改为在池中取下一空位并改写下标，语义与指针链表相同。 head 存首元下标， cnt 仍表示长度。时间复杂度与方法一一致，避免了逐次分配。
                if (index < 0 || index >= cnt) {
                    return -1;
                }
                int i = head;
                while (index-- > 0) {
                    i = ne[i];
                }
                return e[i];
            }

            public void addAtHead(int val) {
                e[idx] = val;
                ne[idx] = head;
                head = idx++;
                ++cnt;
            }

            public void addAtTail(int val) {
                addAtIndex(cnt, val);
            }

            public void addAtIndex(int index, int val) {
                // 边界自测  令 index 恰好等于 cnt，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (index > cnt) {
                    return;
                }
                if (index <= 0) {
                    addAtHead(val);
                    return;
                }
                int i = head;
                while (--index > 0) {
                    i = ne[i];
                }
                e[idx] = val;
                ne[idx] = ne[i];
                ne[i] = idx++;
                ++cnt;
            }

            public void deleteAtIndex(int index) {
                if (index < 0 || index >= cnt) {
                    return;
                }
                --cnt;
                if (index == 0) {
                    head = ne[head];
                    return;
                }
                int i = head;
                while (--index > 0) {
                    i = ne[i];
                }
                ne[i] = ne[ne[i]];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(707, new Class<?>[]{Method1.MyLinkedList.class, Method2.MyLinkedList.class}, CASES);
    }

    private static final String CASES = "{\"id\":707,\"name\":\"MyLinkedList\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyLinkedList\",\"addAtHead\",\"addAtTail\",\"addAtIndex\",\"get\",\"deleteAtIndex\",\"get\"],[[],[1],[3],[1,2],[1],[1],[1]]],\"expected\":[null,null,null,null,2,null,3]}]}";
}
