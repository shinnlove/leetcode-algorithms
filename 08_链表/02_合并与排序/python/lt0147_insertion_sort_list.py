# LeetCode 147 · 对链表进行插入排序 / Insertion Sort List · Medium
# 配套笔记  ../LT_0147_链表_对链表进行插入排序.md
# 维护已排序前缀：逐个取出未排序节点，在已排序链表中寻找第一个更大的节点前插入。哑节点统一头插；先保存后继再修改指针，避免丢失剩余链。
# 手算样例 1（参数列表 → 参考结果）  [[4,2,1,3]] → [1,2,3,4]
# 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
# 08_链表 / 02_合并与排序 · 全局 #552
# https://leetcode.cn/problems/insertion-sort-list/
# Convert To Array、Swapping Values、Swapping Nodes
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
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

# 解法 1 · 转存数组后排序
# Since sorting a linked list in place can be tricky, we can simplify the problem by extracting all the values into an array. Once in array form, we can use any standard sorting algorithm. After sorting, we traverse the linked list again and overwrite each node's value with the sorted values in order.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def insertionSortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        arr = []
        cur = head
        while cur:
            # 1. 样例 1 中的一步  cur.val=4, cur=4→2→1→3, arr=[] → arr=[4]。
            arr.append(cur.val)
            cur = cur.next

        # 2. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()
        cur = head
        for val in arr:
            cur.val = val
            cur = cur.next
        return head

# 解法 2 · Swapping Values
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# This approach mimics insertion sort by comparing values rather than rearranging node pointers. For each node, we scan from the head to find any earlier node with a larger value and swap values. This bubbles smaller values toward the front, eventually producing a sorted list. While simpler to implement than pointer manipulation, it still requires O(n^2) comparisons.
# 时间: O(n ^ 2) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def insertionSortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        cur = head.next
        while cur:
            tmp = head
            while tmp != cur:
                if tmp.val > cur.val:
                    tmp.val, cur.val = cur.val, tmp.val
                tmp = tmp.next
            cur = cur.next
        return head

# 解法 3 · Swapping Nodes
# This is the classic insertion sort adapted for linked lists. Instead of swapping values, we physically remove a node and reinsert it at the correct position in the already sorted portion. A dummy node simplifies insertions at the head. If the current node is already in order relative to the previous node, we just advance. Otherwise, we unlink it and search from the beginning for the right spot.
# 时间: O(n ^ 2) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def insertionSortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode(0, head)
        prev, cur = head, head.next

        while cur:
            if cur.val >= prev.val:
                prev, cur = cur, cur.next
                continue

            tmp = dummy
            while cur.val > tmp.next.val:
                tmp = tmp.next

            prev.next = cur.next
            cur.next = tmp.next
            # 2. 把 tmp 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            tmp.next = cur
            cur = prev.next

        return dummy.next

Solution = SolutionV1
