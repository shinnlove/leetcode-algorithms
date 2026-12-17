# LeetCode 876 · 链表的中间结点 / Middle of the Linked List · Easy
# 配套笔记  ../LT_0876_链表_链表的中间结点.md
# 快慢指针定位中点，偶数长度返回第二个中点。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [3,4,5]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #258
# https://leetcode.cn/problems/middle-of-the-linked-list/
# 快慢指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0876.Middle%20of%20the%20Linked%20List/README.md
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

# 解法 1 · 快慢指针
# 返回链表中间结点，偶数长度取靠后的那个。先数长度再走一半需要两遍。 快指针每次两步、慢指针一步，快指针到末尾时慢指针恰在中点。链表很短，一次遍历即可。 我们定义快慢指针 $fast$ 和 $slow$，初始时均指向链表的头结点。 快指针 $fast$ 每次走两步，慢指针 $slow$ 每次走一步。当快指针走到链表的尾部时，慢指针所指的结点即为中间结点。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0876.Middle%20of%20the%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def middleNode(self, head: ListNode) -> ListNode:
        # 1. 样例 1 中的一步  head=1→2→3→4→5 → slow=1→2→3→4→5, fast=1→2→3→4→5。
        slow = fast = head
        while fast and fast.next:
            # 2. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            slow, fast = slow.next, fast.next.next
        return slow

Solution = SolutionV1
