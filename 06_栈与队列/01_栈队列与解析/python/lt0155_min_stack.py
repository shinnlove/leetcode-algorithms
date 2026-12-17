# LeetCode 155 · 最小栈 / Min Stack · Medium
# 配套笔记  ../LT_0155_栈与队列_最小栈.md
# 主栈之外保存每个状态的最小值。
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #96
# https://leetcode.cn/problems/min-stack/
# 主栈与同步最小值栈、单栈保存旧最小值哨兵、单栈记录相对最小值的 64 位差值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 主栈与同步最小值栈
# 栈的 $getMin$ 要与 $push/pop$ 一样 $O(1)$。每次扫描栈底是线性的，调用可达 $3× 10^4$。最小值只在入栈更小元素或弹出当前最小时变化，因此再维护一个同步的最小栈：每次压入 $min(x, \text{当前最小})$，弹出时两栈一起弹。 我们用两个栈来实现，其中 `stk1` 用来存储数据，`stk2` 用来存储当前栈中的最小值。初始时，`stk2` 中存储一个极大值。 - 当我们向栈中压入一个元素 $x$ 时，我们将 $x$ 压入 `stk1`，并将 `min(x, stk2[-1])` 压入 `stk2`。 - 当我们从栈中弹出一个元素时，我们将 `stk1` 和 `stk2` 的栈顶元素都弹出。 - 当我们要获取当前栈中的栈顶元素时，我们只需要返回 `stk1` 的栈顶元素即可。 - 当我们要获取当前栈中的最小值时，我们只需要返回 `stk2` 的栈顶元素即可。
# 每个操作的时间复杂度为 O(1)。整体的空间复杂度为 O(n)，其中 n 为栈中元素的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
class MinStackV1:
    def __init__(self):
        self.stk1 = []
        self.stk2 = [inf]

    def push(self, val: int) -> None:
        self.stk1.append(val)
        self.stk2.append(min(val, self.stk2[-1]))

    def pop(self) -> None:
        self.stk1.pop()
        self.stk2.pop()

    def top(self) -> int:
        return self.stk1[-1]

    def getMin(self) -> int:
        return self.stk2[-1]


# Your MinStackV1 object will be instantiated and called as such:
# obj = MinStackV1()
# obj.push(val)
# obj.pop()
# param_3 = obj.top()
# param_4 = obj.getMin()

# 解法 2 · 单栈保存旧最小值哨兵
# 当新元素不大于当前最小值时，先压入旧最小值，再压新元素。弹出当前最小值时，随后弹出的哨兵恢复旧最小值。相等时也要记录，才能正确处理重复最小值。
# 四个操作均 O(1)，栈占 O(n)，每次 push 最多写两个值。
# 本版依据题面独立实现
class MinStackV2:
    def __init__(self): self.stack=[];self.low=math.inf
    def push(self,val):
        if val<=self.low: self.stack.append(self.low);self.low=val
        self.stack.append(val)
    def pop(self):
        if self.stack.pop()==self.low:self.low=self.stack.pop()
    def top(self): return self.stack[-1]
    def getMin(self): return self.low

# 解法 3 · 单栈记录相对最小值的 64 位差值
# 压入 d=x−旧最小值。d<0 表示 x 刷新最小值；弹出时用 当前最小值−d 还原。32 位极值相减可能溢出，Java/C++ 在相减前先提升为 64 位。
# 每个操作 O(1)，每个元素一个差值，共 O(n) 空间。
# 本版依据题面独立实现
class MinStackV3:
    def __init__(self): self.stack=[];self.low=0
    def push(self,val):
        if not self.stack:self.low=val
        diff=val-self.low;self.stack.append(diff)
        if diff<0:self.low=val
    def pop(self):
        d=self.stack.pop()
        if d<0:self.low-=d
    def top(self): return self.low+max(0,self.stack[-1])
    def getMin(self): return self.low

MinStack = MinStackV1
