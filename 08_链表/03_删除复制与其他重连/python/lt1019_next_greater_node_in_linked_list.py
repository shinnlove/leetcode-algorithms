# LeetCode 1019 · 链表中的下一个更大节点 / Next Greater Node In Linked List · Medium
# 配套笔记  ../LT_1019_链表_链表中的下一个更大节点.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,5]] → [5,5,0]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1191
# https://leetcode.cn/problems/next-greater-node-in-linked-list/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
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

# 解法 1 · 单调栈
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 对每个节点向右扫描第一个更大值需要 $O(n^2)$， $n≤ 10^4$ 偏紧。所求正是「右侧下一个更大元素」，与数组上的经典问题相同。 从右往左维护单调递减栈：栈里是尚未找到更小左邻的候选，当前值会弹出所有不大于它的栈顶，此时栈顶（若存在）就是下一个更大值。 为此先把链表展成数组，再逆序扫一遍填答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def nextLargerNodes(self, head: Optional[ListNode]) -> list[int]:
        nums = []
        while head:
            # 样例 1 中的一步  head.val=2, head=2→1→5, nums=[] → nums=[2]。
            nums.append(head.val)
            head = head.next
        stk = []
        n = len(nums)
        ans = [0] * n
        for i in range(n - 1, -1, -1):
            while stk and stk[-1] <= nums[i]:
                stk.pop()
            if stk:
                ans[i] = stk[-1]
            stk.append(nums[i])
        return ans

Solution = SolutionV1
