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
 * LeetCode 725 · 分隔链表 / Split Linked List in Parts · Medium
 * 配套笔记  ../LT_0725_链表_分隔链表.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],5] → [[1],[2],[3],[],[]]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #785
 * https://leetcode.cn/problems/split-linked-list-in-parts/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0725.Split%20Linked%20List%20in%20Parts/README.md
 */
public class LT0725SplitLinkedListInParts {
    /**
     * 解法 1 · 模拟
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 把链表尽量均匀地分成 $k$ 段，多出来的节点分给前面的部分。长度不超过 $1000$，先数长度再切是直接的。 平均每段 $⌊ n/k⌋$，余数 $n\bmod k$ 决定前若干段多一个。空位用空指针补齐到 $k$ 段。 第二遍按算出的长度走到每段末尾，断开 $next$ 并记下下一段头。只需两次遍历。 我们先遍历链表，得到链表的长度 $n$，然后我们计算出平均长度 $cnt = ⌊ \frac{n}{k} ⌋$ 和余数 $mod = n \bmod k$。那么对于前 $mod$ 个部分，每个部分的长度为 $cnt + 1$，其余部分的长度为 $cnt$。 接下来，我们只需要遍历链表，将链表分割成 $k$ 个部分即可。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0725.Split%20Linked%20List%20in%20Parts/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode[] splitListToParts(ListNode head, int k) {
                // 把链表尽量均匀地分成 k 段，多出来的节点分给前面的部分。长度不超过 1000，先数长度再切是直接的。 平均每段 \lfloor n/k\rfloor，余数 n\bmod k 决定前若干段多一个。空位用空指针补齐到 k 段。 第二遍按算出的长度走到每段末尾，断开 next 并记下下一段头。只需两次遍历。
                int n = 0;
                for (ListNode cur = head; cur != null; cur = cur.next) {
                    ++n;
                }
                int cnt = n / k, mod = n % k;
                ListNode[] ans = new ListNode[k];
                ListNode cur = head;
                for (int i = 0; i < k && cur != null; ++i) {
                    ans[i] = cur;
                    int m = cnt + (i < mod ? 1 : 0);
                    for (int j = 1; j < m; ++j) {
                        cur = cur.next;
                    }
                    ListNode nxt = cur.next;
                    // 把 cur 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                    cur.next = null;
                    cur = nxt;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/725.%20Split%20Linked%20List%20in%20Parts
     */
    public static class Method2 {
        public static class Solution {
          public ListNode[] splitListToParts(ListNode root, int k) {
            ListNode[] ans = new ListNode[k];
            final int length = getLength(root);
            final int subLength = length / k;
            int remainder = length % k;

            ListNode prev = null;
            ListNode head = root;

            for (int i = 0; i < k; ++i, --remainder) {
              ans[i] = head;
              for (int j = 0; j < subLength + (remainder > 0 ? 1 : 0); ++j) {
                // 1. 样例 1 中，观察本行执行后 prev 的变化（节选）  链节点(1) → 链节点(2) → 链节点(3)。
                prev = head;
                head = head.next;
              }
              if (prev != null)
                // 2. 把 prev 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                prev.next = null;
            }

            return ans;
          }

          private int getLength(ListNode root) {
            int length = 0;
            for (ListNode curr = root; curr != null; curr = curr.next)
              ++length;
            return length;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(725, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":725,\"name\":\"splitListToParts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],5],\"expected\":[[1],[2],[3],[],[]]},{\"inputs\":[[1,2,3,4,5,6,7,8,9,10],3],\"expected\":[[1,2,3,4],[5,6,7],[8,9,10]]}]}";
}
