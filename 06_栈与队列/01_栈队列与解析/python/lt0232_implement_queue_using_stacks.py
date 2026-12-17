# LeetCode 232 · 用栈实现队列 / Implement Queue using Stacks · Easy
# 配套笔记  ../LT_0232_栈与队列_用栈实现队列.md
# 输入栈转输出栈实现摊还 O(1)。
# 手算样例 1（参数列表 → 参考结果）  [["MyQueue","push","push","peek","pop","empty"],[[],[1],[2],[],[],[]]] → [null,null,null,1,1,false]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #278
# https://leetcode.cn/problems/implement-queue-using-stacks/
# 双栈、Using Two Stacks (枚举所有候选)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0232.Implement%20Queue%20using%20Stacks/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/implement-queue-using-stacks.md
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

# 解法 1 · 双栈
# 栈是后入先出，队列要先入先出，单个栈无法同时满足两端。用两个栈：入队只进 $stk1$，出队从 $stk2$ 取。 $stk2$ 为空时把 $stk1$ 全部倒过去，顺序即变为队头在顶。每个元素至多搬运一次，出队均摊常数。 我们使用两个栈，其中栈 $stk1$用于入队，另一个栈 $stk2$ 用于出队。
# 入队时，直接将元素入栈 stk1。时间复杂度 O(1)。 出队时，先判断栈 stk2 是否为空，如果为空，则将栈 stk1 中的元素全部出栈并入栈 stk2，然后再从栈 stk2 中出栈一个元素。如果栈 stk2 不为空，则直接从栈 stk2 中出栈一个元素。均摊时间复杂度 O(1)。 获取队首元素时，先判断栈 stk2 是否为空，如果为空，则将栈 stk1 中的元素全部出栈并入栈 stk2，然后再从栈 stk2 中获取栈顶元素。如果栈 stk2 不为空，则直接从栈 stk2 中获取栈顶元素。均摊时间复杂度 O(1)。 判断队列是否为空时，只要判断两个栈是否都为空即可。时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0232.Implement%20Queue%20using%20Stacks/README.md
class MyQueueV1:
    def __init__(self):
        self.stk1 = []
        self.stk2 = []

    def push(self, x: int) -> None:
        self.stk1.append(x)

    def pop(self) -> int:
        self.move()
        return self.stk2.pop()

    def peek(self) -> int:
        self.move()
        return self.stk2[-1]

    def empty(self) -> bool:
        return not self.stk1 and not self.stk2

    def move(self):
        if not self.stk2:
            while self.stk1:
                self.stk2.append(self.stk1.pop())


# Your MyQueueV1 object will be instantiated and called as such:
# obj = MyQueueV1()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.peek()
# param_4 = obj.empty()

# 解法 2 · Using 双栈解析 (枚举所有候选)
# A stack is LIFO (last in, first out) while a queue is FIFO (first in, first out). To simulate a queue, we need to reverse the order of elements. By transferring all elements except the bottom one to a second stack, popping the bottom, and transferring back, we can access the first element. This approach is simple but inefficient since every pop/peek requires moving all elements twice.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/implement-queue-using-stacks.md
class MyQueueV2:

    def __init__(self):
        self.stack1 = []
        self.stack2 = []

    def push(self, x: int) -> None:
        self.stack1.append(x)

    def pop(self) -> int:
        while len(self.stack1) > 1:
            self.stack2.append(self.stack1.pop())
        res = self.stack1.pop()
        while self.stack2:
            self.stack1.append(self.stack2.pop())
        return res

    def peek(self) -> int:
        while len(self.stack1) > 1:
            self.stack2.append(self.stack1.pop())
        res = self.stack1[-1]
        while self.stack2:
            self.stack1.append(self.stack2.pop())
        return res

    def empty(self) -> bool:
        return not self.stack1

MyQueue = MyQueueV1
