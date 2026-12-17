# LeetCode 725 · 分隔链表 / Split Linked List in Parts · Medium
# 配套笔记  ../LT_0725_链表_分隔链表.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],5] → [[1],[2],[3],[],[]]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #785
# https://leetcode.cn/problems/split-linked-list-in-parts/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0725.Split%20Linked%20List%20in%20Parts/README.md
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
# 把链表尽量均匀地分成 $k$ 段，多出来的节点分给前面的部分。长度不超过 $1000$，先数长度再切是直接的。 平均每段 $⌊ n/k⌋$，余数 $n\bmod k$ 决定前若干段多一个。空位用空指针补齐到 $k$ 段。 第二遍按算出的长度走到每段末尾，断开 $next$ 并记下下一段头。只需两次遍历。 我们先遍历链表，得到链表的长度 $n$，然后我们计算出平均长度 $cnt = ⌊ \frac{n}{k} ⌋$ 和余数 $mod = n \bmod k$。那么对于前 $mod$ 个部分，每个部分的长度为 $cnt + 1$，其余部分的长度为 $cnt$。 接下来，我们只需要遍历链表，将链表分割成 $k$ 个部分即可。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0725.Split%20Linked%20List%20in%20Parts/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def splitListToParts(
        self, head: Optional[ListNode], k: int
    ) -> list[Optional[ListNode]]:
        n = 0
        cur = head
        while cur:
            # 1. 样例 1 中的一步  n=0 → n=1。
            n += 1
            cur = cur.next
        cnt, mod = divmod(n, k)
        ans = [None] * k
        cur = head
        for i in range(k):
            # 2. 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if cur is None:
                break
            ans[i] = cur
            m = cnt + int(i < mod)
            for _ in range(1, m):
                cur = cur.next
            nxt = cur.next
            # 3. 把 cur 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            cur.next = None
            cur = nxt
        return ans

Solution = SolutionV1
