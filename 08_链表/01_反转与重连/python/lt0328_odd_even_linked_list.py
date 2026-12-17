# LeetCode 328 · 奇偶链表 / Odd Even Linked List · Medium
# 配套笔记  ../LT_0328_链表_奇偶链表.md
# 奇偶按节点位置从 1 起算。保存偶链头供结尾拼接，更新两个尾指针时保持组内相对顺序。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [1,3,5,2,4]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #163
# https://leetcode.cn/problems/odd-even-linked-list/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0328.Odd%20Even%20Linked%20List/README.md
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
# 按原相对顺序把奇下标结点接到偶下标结点之前。额外数组重串即可，但题目希望 $O(1)$ 空间。 用 $a$、 $b$ 分别钉住奇、偶链尾， $c$ 记下偶链头。反复把 $b$ 的后继接到 $a$ 后、再把新的后继接到 $b$ 后，直到偶链耗尽。最后 $a.next=c$ 接回偶链。 我们可以用两个指针 $a$ 和 $b$ 分别表示奇数节点和偶数节点的尾节点。初始时，指针 $a$ 指向链表的头节点 $head$，指针 $b$ 指向链表的第二个节点 $head.next$。另外，我们用一个指针 $c$ 指向偶数节点的头节点 $head.next$，即指针 $b$ 的初始位置。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度，需要遍历链表一次。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0328.Odd%20Even%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def oddEvenList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None:
            return None
        a = head
        # 2. 样例 1 中的一步  head.next=2→3→4→5, head=1→2→3→4→5 → b=2→3→4→5, c=2→3→4→5。
        b = c = head.next
        while b and b.next:
            a.next = b.next
            a = a.next
            b.next = a.next
            b = b.next
        # 3. 把 a 的后继改为 c。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        a.next = c
        return head

Solution = SolutionV1
