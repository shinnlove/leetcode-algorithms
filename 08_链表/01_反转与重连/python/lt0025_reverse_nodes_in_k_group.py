# LeetCode 25 · K 个一组翻转链表 / Reverse Nodes in k-Group · Hard
# 配套笔记  ../LT_0025_链表_K_个一组翻转链表.md
# 先确认够 K 个节点，再反转一组。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → [2,1,4,3,5]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #54
# https://leetcode.cn/problems/reverse-nodes-in-k-group/
# 模拟、递归翻转当前组并连接后续组、用栈暂存整组节点
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0025.Reverse%20Nodes%20in%20k-Group/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-nodes-in-k-group.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 模拟
# 题目进阶要求额外空间 $O(1)$。若按组递归翻转， $n ≤ 5000$ 时时间可以接受，但递归栈会随组数增长，不满足进阶条件。 一组内部就是普通的链表翻转；组与组之间只需记住上一组的尾。真正需要先确认的是当前组是否凑满 $k$ 个——不足则保持原序，够则摘下翻转后再接回。 因此从虚拟头出发，每次先走 $k$ 步探测：若够 $k$ 个则翻转该段并重接；若不够则结束。探测、翻转与重接都是指针操作，额外空间 $O(1)$。 我们可以根据题意，模拟整个翻转的过程。 首先，我们定义一个辅助函数 $reverse$，用于翻转一个链表。然后，我们定义一个虚拟头结点 $dummy$，并将其 $next$ 指针指向 $head$。 接着，我们遍历链表，每次遍历 $k$ 个节点，若剩余节点不足 $k$ 个，则不进行翻转。否则，我们将 $k$ 个节点取出，然后调用 $reverse$ 函数翻转这 $k$ 个节点。然后将翻转后的链表与原链表连接起来。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0025.Reverse%20Nodes%20in%20k-Group/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        def reverse(head: Optional[ListNode]) -> Optional[ListNode]:
            # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
            dummy = ListNode()
            cur = head
            while cur:
                nxt = cur.next
                cur.next = dummy.next
                dummy.next = cur
                cur = nxt
            return dummy.next

        dummy = pre = ListNode(next=head)
        while pre:
            cur = pre
            for _ in range(k):
                cur = cur.next
                # 2. 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if cur is None:
                    return dummy.next
            # 3. 样例 1 中的一步  pre.next=1→2→3→4→5, pre=0→1→2→3→4→5 → node=1→2→3→4→5。
            node = pre.next
            nxt = cur.next
            # 4. 把 cur 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            cur.next = None
            pre.next = reverse(node)
            node.next = nxt
            pre = node
        return dummy.next

# 解法 2 · 递归翻转当前组并连接后续组
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# To reverse nodes in groups of k, we first check whether the current segment contains at least k nodes. - If fewer than k, we leave the nodes as they are. - If we do have k nodes, then: 1. Recursively reverse the rest of the list starting from the node after these k nodes. 2. Then reverse the current group of k nodes. 3. Attach the reversed group to the already-processed remainder. This gives a clean top-down approach: solve…
# 时间: O(n) 空间: O(\frac{n}{k})
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-nodes-in-k-group.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class SolutionV2:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        cur = head
        group = 0
        while cur and group < k:
            cur = cur.next
            group += 1

        if group == k:
            cur = self.reverseKGroup(cur, k)
            while group > 0:
                tmp = head.next
                # 把 head 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                head.next = cur
                cur = head
                head = tmp
                group -= 1
            head = cur
        return head

# 解法 3 · 用栈暂存整组节点
# 收满 k 个节点才弹栈写回。末组不足 k 时直接接上原来的第一个节点，尾部顺序保持。
# 时间 O(n)，辅助 O(k)。
# 本版依据题面独立实现
class SolutionV3:
    def reverseKGroup(self, head, k):
        anchor = tail = ListNode(0)
        while head:
            batch = []
            start = head
            while head and len(batch) < k:
                batch.append(head)
                head = head.next
            if len(batch) < k:
                # 1. 把 tail 的后继改为 start。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                tail.next = start
                break
            while batch:
                tail.next = batch.pop()
                tail = tail.next
            # 2. 把 tail 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            tail.next = head
        return anchor.next

Solution = SolutionV1
