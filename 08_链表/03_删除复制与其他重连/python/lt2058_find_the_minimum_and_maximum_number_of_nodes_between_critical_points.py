# LeetCode 2058 · 找出临界点之间的最小和最大距离 / Find the Minimum and Maximum Number of Nodes Between Critical Points · Medium
# 配套笔记  ../LT_2058_链表_找出临界点之间的最小和最大距离.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1]] → [-1,-1]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #796
# https://leetcode.cn/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/
# 直接遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2058.Find%20the%20Minimum%20and%20Maximum%20Number%20of%20Nodes%20Between%20Critical%20Points/README.md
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

# 解法 1 · 直接遍历
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 临界点是局部峰或谷。 $n ≤ 10^5$，一次滑窗看相邻三值即可。最大距离是首尾临界点之差，最小距离是相邻临界点间距的最小。 维护第一次与上一次临界下标，边走边更新。不足两个则返回 $[-1,-1]$。 根据题目描述，我们需要找出链表的第一个临界点和最后一个临界点位置 $first$ 和 $last$，这样可以计算出最大距离 $maxDistance = last - first$。对于最小距离 $minDistance$，我们需要遍历链表，计算相邻两个临界点之间的距离，取最小值即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2058.Find%20the%20Minimum%20and%20Maximum%20Number%20of%20Nodes%20Between%20Critical%20Points/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def nodesBetweenCriticalPoints(self, head: Optional[ListNode]) -> list[int]:
        ans = [inf, -inf]
        first = last = -1
        i = 0
        while head.next.next:
            a, b, c = head.val, head.next.val, head.next.next.val
            if a > b < c or a < b > c:
                if last == -1:
                    first = last = i
                else:
                    ans[0] = min(ans[0], i - last)
                    last = i
                    ans[1] = max(ans[1], last - first)
            i += 1
            head = head.next
        return [-1, -1] if first == last else ans

Solution = SolutionV1
