# LeetCode 83 · 删除排序链表中的重复元素 / Remove Duplicates from Sorted List · Easy
# 配套笔记  ../LT_0083_链表_删除排序链表中的重复元素.md
# 有序链表每组重复值保留一个。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → [1,2]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #337
# https://leetcode.cn/problems/remove-duplicates-from-sorted-list/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0083.Remove%20Duplicates%20from%20Sorted%20List/README.md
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

# 解法 1 · 一次遍历
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 放入集合再重建链表可以得到答案， $n ≤ 300$ 时间足够，但没有利用有序、重复相邻的性质，还需要额外空间。 同一值挤在一起，只需把 $cur.next$ 跳过相同值，不必另开链表。与上一题不同，本题要保留第一次出现的节点，因此单指针走一遍即可：相等则删除下一个，不等才前进。头节点一定保留，无需哑节点。 我们用一个指针 $cur$ 来遍历链表。如果当前 $cur$ 与 $cur.next$ 对应的元素相同，我们就将 $cur$ 的 $next$ 指针指向 $cur$ 的下下个节点。否则，说明链表中 $cur$ 对应的元素是不重复的，因此可以将 $cur$ 指针移动到下一个节点。 遍历结束后，返回链表的头节点即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0083.Remove%20Duplicates%20from%20Sorted%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 样例 1 中的一步  head=1→1→2 → cur=1→1→2。
        cur = head
        while cur and cur.next:
            if cur.val == cur.next.val:
                cur.next = cur.next.next
            else:
                cur = cur.next
        return head

Solution = SolutionV1



# 解法 2 · 递归
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# We solve the problem from the end of the list backward. First, we recursively remove duplicates from the rest of the list, then check if the current node duplicates its (now cleaned) next node. If so, we skip the current node by returning its next. This naturally handles chains of duplicates.
# 时间: O(n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        head.next = self.deleteDuplicates(head.next)
        return head if head.val != head.next.val else head.next
