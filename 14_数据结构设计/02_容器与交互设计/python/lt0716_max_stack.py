# LeetCode 716 · 最大栈 / Max Stack · Hard
# 配套笔记  ../LT_0716_数据结构设计_最大栈.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #556
# https://leetcode.cn/problems/max-stack/
# 双向链表 + 有序集合、堆 + Lazy Update
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0716.Max%20Stack/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-stack.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 双向链表 + 有序集合
# 除普通栈的入出栈与读顶外，还要 $O(1)$ 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。 双向链表保持入栈顺序，任意节点都可以 $O(1)$ 拆掉；再把节点放进按值排序的有序集合，即可在对数时间内找到当前最大。二者指向同一批节点，删除时两边同时更新。 $push$ 链尾追加并插入有序集合； $pop$ 删链尾； $popMax$ 取有序集合末元并从链表摘除。各写操作 $O(log n)$。 使用双向链表存储栈中的元素，使用有序集合存储栈中的元素，有序集合中的元素按照从小到大的顺序存储，每个元素都对应着双向链表中的一个节点。
# - 调用 `push(x)` 方法时，将元素 x 插入到双向链表的末尾，同时将元素 x 对应的节点插入到有序集合中。时间复杂度 O(log n)。 - 调用 `pop()` 方法时，将双向链表的末尾节点删除，同时将有序集合中的对应节点删除。时间复杂度 O(log n)。 - 调用 `top()` 方法时，返回双向链表的末尾节点的值。时间复杂度 O(1)。 - 调用 `peekMax()` 方法时，返回有序集合中的最后一个元素对应的节点的值。时间复杂度 O(log n)。 - 调用 `popMax()` 方法时，将有序集合中的最后一个元素删除，同时将对应的节点从双向链表中删除。时间复杂度 O(log n)。 空间复杂度 O(n)。其中 n 为栈中的元素个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0716.Max%20Stack/README.md
class NodeV1:
    def __init__(self, val=0):
        self.val = val
        self.prev: Union[NodeV1, None] = None
        self.next: Union[NodeV1, None] = None


class DoubleLinkedListV1:
    def __init__(self):
        self.head = NodeV1()
        self.tail = NodeV1()
        self.head.next = self.tail
        self.tail.prev = self.head

    def append(self, val) -> NodeV1:
        node = NodeV1(val)
        node.next = self.tail
        node.prev = self.tail.prev
        self.tail.prev = node
        node.prev.next = node
        return node

    @staticmethod
    def remove(node) -> NodeV1:
        node.prev.next = node.next
        node.next.prev = node.prev
        return node

    def pop(self) -> NodeV1:
        return self.remove(self.tail.prev)

    def peek(self):
        return self.tail.prev.val


class MaxStackV1:
    def __init__(self):
        self.stk = DoubleLinkedListV1()
        self.sl = SortedList(key=lambda x: x.val)

    def push(self, x: int) -> None:
        node = self.stk.append(x)
        self.sl.add(node)

    def pop(self) -> int:
        node = self.stk.pop()
        self.sl.remove(node)
        return node.val

    def top(self) -> int:
        return self.stk.peek()

    def peekMax(self) -> int:
        return self.sl[-1].val

    def popMax(self) -> int:
        node = self.sl.pop()
        DoubleLinkedListV1.remove(node)
        return node.val


# Your MaxStackV1 object will be instantiated and called as such:
# obj = MaxStackV1()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.top()
# param_4 = obj.peekMax()
# param_5 = obj.popMax()

# 解法 2 · 堆 + Lazy Update
# We can use a standard stack for regular push/pop/top operations and a max heap to quickly find the maximum. The challenge is that removing an element from one structure does not automatically remove it from the other. We solve this with lazy deletion: when we remove an element, we record its index in a `removed` set. Before accessing the top of the `stack` or `heap`, we skip over any elements that have been marked as remove…
# 时间: 空间: O(N), the maximum size of the `heap`, `stack`, and `removed`.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-stack.md
class MaxStackV2:

    def __init__(self):
        self.heap = []
        self.cnt = 0
        self.stack = []
        self.removed = set()

    def push(self, x: int) -> None:
        heapq.heappush(self.heap, (-x, -self.cnt))
        self.stack.append((x, self.cnt))
        self.cnt += 1

    def pop(self) -> int:
        while self.stack and self.stack[-1][1] in self.removed:
            self.stack.pop()

        num, idx = self.stack.pop()
        self.removed.add(idx)

        return num

    def top(self) -> int:
        while self.stack and self.stack[-1][1] in self.removed:
            self.stack.pop()

        return self.stack[-1][0]

    def peekMax(self) -> int:
        while self.heap and -self.heap[0][1] in self.removed:
            heapq.heappop(self.heap)

        return -self.heap[0][0]

    def popMax(self) -> int:
        while self.heap and -self.heap[0][1] in self.removed:
            heapq.heappop(self.heap)

        num, idx = heapq.heappop(self.heap)
        self.removed.add(-idx)

        return -num

MaxStack = MaxStackV1
