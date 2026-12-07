# LeetCode 1669 · 合并两个链表 / Merge In Between Linked Lists · Medium
# 08_链表 / 02_合并与排序 · 全局 #1207
# https://leetcode.cn/problems/merge-in-between-linked-lists/
# 模拟、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1669.Merge%20In%20Between%20Linked%20Lists/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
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

# 解法 1 · 模拟
# 用 $list2$ 替换 $list1$ 下标 $[a,b]$ 那一段。找到 $a$ 的前驱与 $b$ 结点，把前驱接到 $list2$ 头，再把 $list2$ 尾接到 $b$ 的后继。 两指针各走相应步数，再扫到 $list2$ 末尾完成链接，最后断开 $b$ 的 $next$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为链表 list1 和 list2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1669.Merge%20In%20Between%20Linked%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def mergeInBetween(
        self, list1: ListNode, a: int, b: int, list2: ListNode
    ) -> ListNode:
        p = q = list1
        for _ in range(a - 1):
            p = p.next
        for _ in range(b):
            q = q.next
        p.next = list2
        while p.next:
            p = p.next
        p.next = q.next
        q.next = None
        return list1

# 解法 2 · 双指针
# Instead of using extra space to store all nodes, we can traverse `list1` directly using pointers. We walk through the list, counting nodes until we reach position `a - 1` (the node just before the removal range). We save this position, then continue until we pass position `b` to find the node that should come after `list2`. Finally, we rewire the pointers to splice `list2` in place.
# 时间: O(n + m) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        curr = list1
        i = 0

        while i < a - 1:
            curr = curr.next
            i += 1
        head = curr

        while i <= b:
            curr = curr.next
            i += 1

        head.next = list2

        while list2.next:
            list2 = list2.next
        list2.next = curr

        return list1

Solution = SolutionV1



# 解法 3 · 递归
# We can solve this problem recursively by reducing the indices `a` and `b` as we move deeper into `list1`. When `a` reaches 1, we have found the insertion point and can attach `list2`. We then continue recursing with `list2`'s tail to skip over the nodes that should be removed (while `b` counts down). When `b` reaches 0, we have passed all nodes to remove and can connect the tail of `list2` to the remaining nodes of `list1`.
# 时间: O(n + m) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        if a == 1 :
            nxt = list1.next
            list1.next = list2
            while list2.next:
                list2 = list2.next
            self.mergeInBetween(nxt, 0, b - 1, list2)
            return list1

        if b == 0:
            list2.next = list1.next
            return list1

        self.mergeInBetween(list1.next, a - 1, b - 1, list2)
        return list1
