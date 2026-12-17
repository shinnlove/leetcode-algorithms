# LeetCode 138 · 随机链表的复制 / Copy List with Random Pointer · Medium
# 配套笔记  ../LT_0138_链表_随机链表的复制.md
# 复制 next 与 random 两种边，映射或穿插节点。
# 手算样例 1（参数列表 → 参考结果）  [[[7,null],[13,0],[11,4],[10,2],[1,0]]] → [[7,null],[13,0],[11,4],[10,2],[1,0]]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #74
# https://leetcode.cn/problems/copy-list-with-random-pointer/
# 哈希表 + 模拟、模拟（空间优化）、递归克隆与原节点映射
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/138.%20Copy%20List%20with%20Random%20Pointer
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

# 解法 1 · 哈希表 + 模拟
# 复制带随机指针的链表。随机指针可能指向任意节点或空，如果创建节点时立刻连接 $random$，它指向的副本可能尚未建出。 $n≤ 1000$。 第一遍沿 $next$ 建新链，并用哈希表记下原节点到副本的映射；第二遍按映射接好 $random$。 我们可以定义一个虚拟头节点 $dummy$，用一个指针 $tail$ 指向虚拟头节点，然后遍历链表，将链表中的每个节点都复制一份，并将每个节点及其复制节点的对应关系存储在哈希表 $d$ 中，同时连接好复制节点的 $next$ 指针。 接下来再遍历链表，根据哈希表中存储的对应关系，将复制节点的 $random$ 指针连接好。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, x: int, next: 'Node' = None, random: 'Node' = None):
        self.val = int(x)
        self.next = next
        self.random = random
"""


class SolutionV1:
    def copyRandomList(self, head: "Optional[Node]") -> "Optional[Node]":
        d = {}
        # 2. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = tail = Node(0)
        cur = head
        while cur:
            node = Node(cur.val)
            # 3. 把 tail 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            tail.next = node
            tail = tail.next
            # 4. 样例 1 中的一步  cur=节点(13), node=节点(13) → d[节点(13)]=节点(13)。
            d[cur] = node
            cur = cur.next
        cur = head
        while cur:
            d[cur].random = d[cur.random] if cur.random else None
            cur = cur.next
        return dummy.next

# 解法 2 · 模拟（空间优化）
# 方法一的哈希表是 $O(n)$ 空间。把每个副本插在原节点后面，原节点与副本在链上相邻， $random$ 的对应关系变为 $cur.random.next$。拆链后得到复制链表，不再需要哈希表。 在方法一中，我们使用了额外的哈希表来存储原节点和复制节点的对应关系，我们也可以不使用额外的空间，具体做法如下： 1. 遍历原链表，对于每个节点，复制一个新节点并将其插入到原节点和原节点的下一个节点之间。 2. 再次遍历链表，根据原节点的 $random$ 指针，设置新节点的 $random$ 指针。 3. 最后将链表拆分为原链表和复制链表。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, x: int, next: 'Node' = None, random: 'Node' = None):
        self.val = int(x)
        self.next = next
        self.random = random
"""


class SolutionV2:
    def copyRandomList(self, head: "Optional[Node]") -> "Optional[Node]":
        # 2. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None:
            return None
        cur = head
        while cur:
            node = Node(cur.val, cur.next)
            # 3. 把 cur 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            cur.next = node
            cur = node.next
        cur = head
        while cur:
            cur.next.random = cur.random.next if cur.random else None
            cur = cur.next.next
        cur = head
        ans = head.next
        while cur.next:
            node = cur.next
            cur.next = node.next
            cur = node
        return ans

# 解法 3 · 递归克隆与原节点映射
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/138.%20Copy%20List%20with%20Random%20Pointer
class SolutionV3:
  def copyRandomList(self, head: 'Node') -> 'Node':
    if not head:
      return None
    if head in self.map:
      return self.map[head]

    newNode = Node(head.val)
    self.map[head] = newNode
    newNode.next = self.copyRandomList(head.next)
    newNode.random = self.copyRandomList(head.random)
    return newNode

  map = {}

Solution = SolutionV1
