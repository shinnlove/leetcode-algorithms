# LeetCode 203 · 移除链表元素 / Remove Linked List Elements · Easy
# 配套笔记  ../LT_0203_链表_移除链表元素.md
# 用哑节点统一移除头部与中间节点。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,6,3,4,5,6],6] → [1,2,3,4,5]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #366
# https://leetcode.cn/problems/remove-linked-list-elements/
# 题解实现、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0203.Remove%20Linked%20List%20Elements/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 哨兵节点删除匹配项
# 删除值为 $val$ 的结点只需改前驱指针，但头结点本身可能被删，直接维护 $head$ 要分多种情况。 为此在链表前加哑结点，用 $pre$ 观察后继：若后继值等于 $val$ 则跳过该结点，否则前进。最后返回 $dummy.next$。
# 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0203.Remove%20Linked%20List%20Elements/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def removeElements(self, head: ListNode, val: int) -> ListNode:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode(-1, head)
        pre = dummy
        while pre.next:
            if pre.next.val != val:
                # 2. 样例 1 中的一步  pre.next=4→5→6, pre=3→4→5→6 → pre=4→5→6。
                pre = pre.next
            else:
                # 3. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
                pre.next = pre.next.next
        return dummy.next

# 解法 2 · 枚举所有候选
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# A straightforward approach is to extract all values we want to keep into an array, then build a new linked list from scratch. We traverse the original list, skipping nodes with the target value, and collect the remaining values. Finally, we create new nodes from this array and link them together. This works but requires extra space and creates entirely new nodes.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def removeElements(self, head: Optional[ListNode], val: int) -> Optional[ListNode]:
        arr = []
        cur = head

        while cur:
            if cur.val != val:
                arr.append(cur.val)
            cur = cur.next

        if not arr:
            return None

        res = ListNode(arr[0])
        cur = res
        for i in range(1, len(arr)):
            node = ListNode(arr[i])
            # 把 cur 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            cur.next = node
            cur = cur.next

        return res

Solution = SolutionV1



# 解法 3 · 递归
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# Recursion naturally fits linked list problems because each node is structurally similar to the rest of the list. We recursively process the remainder of the list first, then decide whether to include the current node. If the current node matches the target value, we skip it by returning the already-processed next portion. Otherwise, we attach the current node to the processed tail and return it.
# 时间: O(n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def removeElements(self, head: Optional[ListNode], val: int) -> Optional[ListNode]:
        if not head:
            return None
        head.next = self.removeElements(head.next, val)
        return head if head.val != val else head.next
