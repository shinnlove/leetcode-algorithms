# LeetCode 21 · 合并两个有序链表 / Merge Two Sorted Lists · Easy
# 08_链表 / 02_合并与排序 · 全局 #40
# https://leetcode.cn/problems/merge-two-sorted-lists/
# 迭代、递归、最小堆归并多个有序来源
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
# 本版依据题面条件独立编写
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

# 解法 1 · 迭代
# 方法一已经在线性时间内完成合并，但递归栈与节点数同阶。我们可以用常数额外空间完成同一选择过程。 注意到每一步仍是比较两个头、接上较小者。设置虚拟头与尾指针，在循环中反复执行这一选择，直至某一条耗尽，再把另一条剩余部分接到尾部即可。时间复杂度与方法一相同，空间降至 $O(1)$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为两个链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def mergeTwoLists(
        self, list1: Optional[ListNode], list2: Optional[ListNode]
    ) -> Optional[ListNode]:
        dummy = ListNode()
        curr = dummy
        while list1 and list2:
            if list1.val <= list2.val:
                curr.next = list1
                list1 = list1.next
            else:
                curr.next = list2
                list2 = list2.next
            curr = curr.next
        curr.next = list1 or list2
        return dummy.next

# 解法 2 · 递归
# 两条链表均已按非递减排列。若取出全部节点值再排序并重建，时间复杂度为 $O((m+n) log(m+n))$，且没有利用有序这一条件。 合并时，答案的下一个节点必为当前两个头结点中的较小者。选定之后，剩余部分仍是两条有序链表，与原问题同构；若其中一侧已空，则另一侧整段即为剩余结果。 因此问题具有最优子结构，可以用递归求解：每次留下较小的头，再合并两条剩余链表。递归深度与节点总数同阶，本题长度不超过 $50$，额外空间 $O(m+n)$ 可以接受。
# 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两个链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def mergeTwoLists(
        self, list1: Optional[ListNode], list2: Optional[ListNode]
    ) -> Optional[ListNode]:
        if list1 is None or list2 is None:
            return list1 or list2
        if list1.val <= list2.val:
            list1.next = self.mergeTwoLists(list1.next, list2)
            return list1
        else:
            list2.next = self.mergeTwoLists(list1, list2.next)
            return list2

# 解法 3 · 最小堆归并多个有序来源
# 堆中每条未耗尽的链只保留一个头节点。弹出最小头后补入其后继，直接复用原节点。这一实现可原样扩展到第 23 题。
# 两条链时间 O(n+m)，堆最多 2 个节点。扩至 k 条链为 O(N log k)、O(k)。
# 本版依据题面条件独立编写
class SolutionV3:
    def mergeTwoLists(self, list1, list2):
        heap = []
        for stream, node in enumerate((list1, list2)):
            if node: heappush(heap, (node.val, stream, node))
        dummy = tail = ListNode(0)
        while heap:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            _, stream, node = heappop(heap)
            if node.next: heappush(heap, (node.next.val, stream, node.next))
            tail.next = node
            tail = node
        return dummy.next

Solution = SolutionV1
