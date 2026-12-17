package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.cycle;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 141 · 环形链表 / Linked List Cycle · Easy
 * 配套笔记  ../LT_0141_链表_环形链表.md
 * 快慢指针只判断是否有环。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,0,-4],1] → true
 * 自测  两个节点的值相等不能证明引用相同。请用节点身份判断何时真正相遇。
 * 08_链表 / 04_环与交点 · 全局 #80
 * https://leetcode.cn/problems/linked-list-cycle/
 * 哈希表、快慢指针、Brent 倍增分段判环
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0141.Linked%20List%20Cycle/README.md
 * 本版依据题面独立实现
 */
public class LT0141LinkedListCycle {
    /**
     * 解法 1 · 哈希表
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 判断链表是否有环。 $n≤ 10^4$。走过的节点放进哈希表，再次出现即有环；走到空则无环。实现直接，空间 $O(n)$。进阶要求常数空间。 我们可以遍历链表，用一个哈希表 $s$ 记录每个节点。当某个节点二次出现时，则表示存在环，直接返回 `true`。否则链表遍历结束，返回 `false`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0141.Linked%20List%20Cycle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasCycle(ListNode head) {
                Set<ListNode> s = new HashSet<>();
                for (; head != null; head = head.next) {
                    if (!s.add(head)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 快慢指针
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 方法一要用线性额外空间。快指针每次两步、慢指针一步，有环则两者必在环内相遇，无环则快指针先到末尾。只需两个指针。 我们定义快慢指针 $fast$ 和 $slow$，初始时均指向 $head$。 快指针每次走两步，慢指针每次走一步，不断循环。当快慢指针相遇时，说明链表存在环。如果循环结束依然没有相遇，说明链表不存在环。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0141.Linked%20List%20Cycle/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean hasCycle(ListNode head) {
                ListNode slow = head;
                ListNode fast = head;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    // 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                    fast = fast.next.next;
                    if (slow == fast) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · Brent 倍增分段判环
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 一个指针逐步前进，另一个停在长度按 1、2、4… 扩张的区段起点。相遇表示有环；有环时一定会出现起点位于环内、区段至少覆盖一圈的轮次。
     * 时间 O(n)，辅助 O(1)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public boolean hasCycle(ListNode h){
                // 处理 h 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(h==null)return false;
                ListNode anchor=h, runner=h.next;long span=1, steps=1;
                while(runner!=null && runner!=anchor){
                    if(steps==span){anchor=runner;span*=2;steps=0;}
                    runner=runner.next;steps++;
                }
                return runner!=null;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(141, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":141,\"name\":\"hasCycle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,0,-4],1],\"expected\":true},{\"inputs\":[[1,2],0],\"expected\":true},{\"inputs\":[[1],-1],\"expected\":false}]}";
}
