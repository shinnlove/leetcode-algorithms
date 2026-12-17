# LeetCode 382 · 链表随机节点 / Linked List Random Node · Medium
# 配套笔记  ../LT_0382_数学与数论_链表随机节点.md
# 链表蓄水池抽样：遍历第k个节点时以1/k概率将它选为答案，结束后每个节点被保留的概率均为1/n；无需提前知道链表长度。
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #982
# https://leetcode.cn/problems/linked-list-random-node/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0382.Linked%20List%20Random%20Node/README.md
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

# 解法 1 · 链表上的水塘抽样
# 链表未知长度，等概率返回一结点值。先数长度再随机下标需两遍。水塘抽样一遍即可。 扫到第 $n$ 个结点时以 $1/n$ 替换答案。每个位置最终被选中的概率均为 $1/n$。
# 水塘抽样每次取值 O(n)，辅助 O(1)，保存链表头 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0382.Linked%20List%20Random%20Node/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def __init__(self, head: Optional[ListNode]):
        self.head = head

    def getRandom(self) -> int:
        n = ans = 0
        head = self.head
        while head:
            n += 1
            x = random.randint(1, n)
            if n == x:
                ans = head.val
            head = head.next
        return ans


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(head)
# param_1 = obj.getRandom()

Solution = SolutionV1
