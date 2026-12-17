# LeetCode 3217 · 从链表中移除在数组中存在的节点 / Delete Nodes From Linked List Present in Array · Medium
# 08_链表 / 03_删除复制与其他重连 · 全局 #732
# https://leetcode.cn/problems/delete-nodes-from-linked-list-present-in-array/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3217.Delete%20Nodes%20From%20Linked%20List%20Present%20in%20Array/README.md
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

# 解法 1 · 哈希表
# 要从链表中删去值落在 $nums$ 中的节点。 $n,m≤ 10^5$，对每个节点扫描数组判断则平方。 先把 $nums$ 放入哈希集合，查询期望 $O(1)$。虚拟头指向 $head$，扫描时若后继值在集合中则跳过该后继，否则指针前进。一遍即可处理头节点被删的情况。 我们可以使用一个哈希表 $s$ 来存储数组 $nums$ 中的所有元素，然后定义一个虚拟节点 $dummy$，将其指向链表的头节点 $head$。 接下来，我们遍历从虚拟节点 $dummy$ 开始的链表，如果当前节点的下一个节点的值在哈希表 $s$ 中，我们就将当前节点的指针指向下下个节点，否则我们就将当前节点指针指向下一个节点。 最后，我们返回虚拟节点 $dummy$ 的下一个节点。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为链表 head 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3217.Delete%20Nodes%20From%20Linked%20List%20Present%20in%20Array/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def modifiedList(
        self, nums: list[int], head: Optional[ListNode]
    ) -> Optional[ListNode]:
        s = set(nums)
        pre = dummy = ListNode(next=head)
        while pre.next:
            if pre.next.val in s:
                pre.next = pre.next.next
            else:
                pre = pre.next
        return dummy.next

Solution = SolutionV1
