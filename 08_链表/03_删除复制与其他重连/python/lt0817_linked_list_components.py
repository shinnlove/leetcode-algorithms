# LeetCode 817 · 链表组件 / Linked List Components · Medium
# 配套笔记  ../LT_0817_链表_链表组件.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3],[0,1,3]] → 2
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1158
# https://leetcode.cn/problems/linked-list-components/
# 哈希表 + 链表一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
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

# 解法 1 · 哈希表 + 链表一次遍历
# 连通分量是 $nums$ 中值在链表上连续出现的极大段。 $n≤ 10^4$，把 $nums$ 放入集合后沿链表扫一遍即可，无需建图。 跳过不在集合中的结点；每遇到一段在集合中的连续结点计为一个分量，并滑过整段。分量个数即为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def numComponents(self, head: Optional[ListNode], nums: list[int]) -> int:
        ans = 0
        # 1. 样例 1 中的一步  nums=[0,1,3] → s={0,1,3}。
        s = set(nums)
        while head:
            while head and head.val not in s:
                head = head.next
            # 2. 本轮对 ans 的贡献是 head is not None。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += head is not None
            while head and head.val in s:
                head = head.next
        return ans

Solution = SolutionV1
