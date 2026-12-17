# LeetCode 707 · 设计链表 / Design Linked List · Medium
# 配套笔记  ../LT_0707_链表_设计链表.md
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #538
# https://leetcode.cn/problems/design-linked-list/
# 指针引用实现单链表、静态数组实现单链表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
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

# 解法 1 · 指针引用实现单链表
# 题目禁止使用内置链表库，需要自行支持按下标访问、头尾插入与按位置删除。调用次数不超过 $2000$，每次从头部走 $O(n)$ 都可以通过。 单链表的瓶颈在于定位第 $index$ 个节点必须顺序走过前驱。用哑节点统一空表与非空表的插入删除，再用 $cnt$ 记录长度，即可把越界判断从遍历中拆出。 头插、尾插都归约为 $addAtIndex$：先走到目标位置的前驱，再改指针。删除同样先定位前驱。各操作时间由遍历长度决定，为 $O(n)$。 我们创建链表虚拟头节点 `dummy`，用变量 $cnt$ 记录当前链表节点个数。 具体的方法如下： 注意：LeetCode 平台已经内置 ListNode 单链表节点类，可以直接使用。
# - `get(index)`：遍历链表，找到第 index 个节点，返回其值，如果不存在，返回 -1。时间复杂度 O(n)。 - `addAtHead(val)`：创建新节点，将其插入到虚拟头节点后面。时间复杂度 O(1)。 - `addAtTail(val)`：创建新节点，将其插入到链表尾部。时间复杂度 O(n)。 - `addAtIndex(index, val)`：如果 index 等于链表长度，则该节点将附加到链表的末尾。如果 index 大于链表长度，则不会插入节点。如果 index 小于 0，则在头部插入节点。否则，遍历链表，找到第 index 个节点的前一个节点，将新节点插入到该节点后面。时间复杂度 O(n)。 - `deleteAtIndex(index)`：如果索引 index 有效，则删除链表中的第 index 个节点。否则，不做任何操作。时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
class MyLinkedListV1:
    def __init__(self):
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        self.dummy = ListNode()
        self.cnt = 0

    def get(self, index: int) -> int:
        if index < 0 or index >= self.cnt:
            return -1
        cur = self.dummy.next
        for _ in range(index):
            cur = cur.next
        return cur.val

    def addAtHead(self, val: int) -> None:
        self.addAtIndex(0, val)

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.cnt, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if index > self.cnt:
            return
        pre = self.dummy
        for _ in range(index):
            pre = pre.next
        pre.next = ListNode(val, pre.next)
        self.cnt += 1

    def deleteAtIndex(self, index: int) -> None:
        if index >= self.cnt:
            return
        pre = self.dummy
        for _ in range(index):
            pre = pre.next
        t = pre.next
        pre.next = t.next
        # 2. 把 t 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        t.next = None
        self.cnt -= 1


# Your MyLinkedListV1 object will be instantiated and called as such:
# obj = MyLinkedListV1()
# param_1 = obj.get(index)
# obj.addAtHead(val)
# obj.addAtTail(val)
# obj.addAtIndex(index,val)
# obj.deleteAtIndex(index)

# 解法 2 · 静态数组实现单链表
# 方法一每次插入都动态分配节点。本题节点数很小，分配开销不明显，但在节点更多时频繁 $new$ 会拉高常数。 预先申请两块平行数组分别存放值与后继下标，用递增的 $idx$ 充当节点池，插入改为在池中取下一空位并改写下标，语义与指针链表相同。 $head$ 存首元下标， $cnt$ 仍表示长度。时间复杂度与方法一一致，避免了逐次分配。 在方法一中，我们使用了指针引用的方式，每次动态创建一个链表节点。在链表节点数量达到 $10^5$ 甚至更大时，频繁执行 new 操作，会大大增加程序的执行耗时。 因此，我们可以使用静态数组来实现单链表，预先申请一块大小略大于数据范围的内存空间，每次插入节点时，从数组中取出一个空闲的位置，将新节点插入到该位置，同时更新该位置的前驱和后继节点的指针引用。 我们定义以下几个变量，其中： - $head$ 存放链表头节点的索引，初始时指向 $-1$。 - `e` 存放链表所有节点的值（预先申请）。
# 单链表按下标定位最坏 O(n)，已定位的链接操作 O(1)；存储 O(C)，C 为预留数组容量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0707.Design%20Linked%20List/README.md
class MyLinkedListV2:
    def __init__(self):
        self.e = [0] * 1010
        self.ne = [0] * 1010
        self.idx = 0
        self.head = -1
        self.cnt = 0

    def get(self, index: int) -> int:
        if index < 0 or index >= self.cnt:
            return -1
        i = self.head
        for _ in range(index):
            i = self.ne[i]
        return self.e[i]

    def addAtHead(self, val: int) -> None:
        self.e[self.idx] = val
        self.ne[self.idx] = self.head
        self.head = self.idx
        self.idx += 1
        self.cnt += 1

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.cnt, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if index > self.cnt:
            return
        # 边界自测  令 index 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if index <= 0:
            self.addAtHead(val)
            return
        i = self.head
        for _ in range(index - 1):
            i = self.ne[i]
        self.e[self.idx] = val
        self.ne[self.idx] = self.ne[i]
        self.ne[i] = self.idx
        self.idx += 1
        self.cnt += 1

    def deleteAtIndex(self, index: int) -> None:
        if index < 0 or index >= self.cnt:
            return -1
        self.cnt -= 1
        if index == 0:
            self.head = self.ne[self.head]
            return
        i = self.head
        for _ in range(index - 1):
            i = self.ne[i]
        self.ne[i] = self.ne[self.ne[i]]


# Your MyLinkedListV2 object will be instantiated and called as such:
# obj = MyLinkedListV2()
# param_1 = obj.get(index)
# obj.addAtHead(val)
# obj.addAtTail(val)
# obj.addAtIndex(index,val)
# obj.deleteAtIndex(index)

MyLinkedList = MyLinkedListV1
