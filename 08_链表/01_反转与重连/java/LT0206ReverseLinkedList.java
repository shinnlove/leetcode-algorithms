package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.reverse;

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
 * LeetCode 206 · 反转链表 / Reverse Linked List · Easy
 * 配套笔记  ../LT_0206_链表_反转链表.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [5,4,3,2,1]
 * 自测  反转 A→B→C 时，改写 B 的后继会失去通往 C 的入口。先保留未处理部分，再改变方向。
 * 08_链表 / 01_反转与重连 · 全局 #27
 * https://leetcode.cn/problems/reverse-linked-list/
 * 头插法、递归、显式栈逆序重新串链
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
 * 本版依据题面条件独立编写
 */
public class LT0206ReverseLinkedList {
    /**
     * 解法 1 · 头插法
     * 把结点依次放入数组再反向重建可行，但只需改指针。头插可在一次遍历中完成反转：当前结点不断插到哑结点之后。 遍历结束时 $dummy.next$ 即为新头，空间为常数。 我们创建一个虚拟头节点 $dummy$，然后遍历链表，将每个节点依次插入 $dummy$ 的下一个节点。遍历结束，返回 $dummy.next$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode reverseList(ListNode head) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode();
                ListNode curr = head;
                while (curr != null) {
                    // 2. 样例 1 中，观察本行执行后 next 的变化（节选）  链节点(2) → 链节点(3) → 链节点(4) → 链节点(5)。
                    ListNode next = curr.next;
                    curr.next = dummy.next;
                    dummy.next = curr;
                    curr = next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 头插已是线性迭代。也可先递归反转后继链表，再把当前结点接到新尾之后。 指针操作更短，但系统栈占用 $O(n)$ 空间。 递归反转链表的第二个节点到尾部的所有节点，然后 $head$ 插在反转后的链表的尾部。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
     */
    public static class Method2 {
        public static class Solution {
            public ListNode reverseList(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null || head.next == null) {
                    return head;
                }
                ListNode ans = reverseList(head.next);
                // 2. 把 next 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                head.next.next = head;
                head.next = null;
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 显式栈逆序重新串链
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 先保存所有节点，再按栈顶顺序重新连接。尾节点必须手工断开，避免保留原 next 链造成环。
     * 时间 O(n)，辅助 O(n)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public ListNode reverseList(ListNode head){
                // 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(head==null)return null;
                Deque<ListNode> nodes=new ArrayDeque<>();
                for(ListNode p=head;p!=null;p=p.next)nodes.push(p);
                ListNode first=nodes.pop(),tail=first;
                while(!nodes.isEmpty()){tail.next=nodes.pop();tail=tail.next;}
                tail.next=null;return first;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(206, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":206,\"name\":\"reverseList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":[5,4,3,2,1]},{\"inputs\":[[1,2]],\"expected\":[2,1]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[1,2]],\"expected\":[2,1]},{\"inputs\":[[1,2,3,4,5]],\"expected\":[5,4,3,2,1]}]}";
}
