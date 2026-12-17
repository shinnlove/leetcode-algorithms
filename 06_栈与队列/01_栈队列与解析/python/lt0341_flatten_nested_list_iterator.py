# LeetCode 341 · 扁平化嵌套列表迭代器 / Flatten Nested List Iterator · Medium
# 配套笔记  ../LT_0341_栈与队列_扁平化嵌套列表迭代器.md
# 惰性展开嵌套列表，hasNext 不得消费元素。
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],2,[1,1]]] → [1,1,2,1,1]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #416
# https://leetcode.cn/problems/flatten-nested-list-iterator/
# 递归、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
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

# 解法 1 · 递归
# 以 dfs(ls) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把嵌套整数摊平成迭代器。每次 `next` 再搜索下一叶子会把查找摊到调用上，且实现更绕。嵌套深度有限，可在构造时一次展开。 DFS 遇整数则写入数组，遇列表则递归。`next`/`hasNext` 只移动下标。空间换取每次调用 $O(1)$。 根据题意要求可以将 NestedInteger 数据结构视作一个 N 叉树，当元素为一个整数时，该节点是 N 叉树的叶子节点，当元素为一个整数数组时，该节点是 N 叉树的非叶子节点，数组中的每一个元素包含子树的所有节点。故直接递归遍历 N 叉树并记录所有的叶子节点即可。
# 构造 O(N)，next/hasNext O(1)，缓存 O(M)，递归栈 O(D)；N 为含列表在内总元素数，M 为整数数，D 为嵌套深度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
#
#    def getInteger(self) -> int:
#        """
#        @return the single integer that this NestedInteger holds, if it holds a single integer
#        Return None if this NestedInteger holds a nested list
#        """
#
#    def getList(self) -> [NestedInteger]:
#        """
#        @return the nested list that this NestedInteger holds, if it holds a nested list
#        Return None if this NestedInteger holds a single integer
#        """


class NestedIteratorV1:
    def __init__(self, nestedList: [NestedInteger]):
        def dfs(ls):
            for x in ls:
                if x.isInteger():
                    # 样例 1 中的一步  x=2, self.nums=[1,1] → self.nums=[1,1,2]。
                    self.nums.append(x.getInteger())
                else:
                    dfs(x.getList())

        self.nums = []
        self.i = -1
        dfs(nestedList)

    def next(self) -> int:
        self.i += 1
        return self.nums[self.i]

    def hasNext(self) -> bool:
        return self.i + 1 < len(self.nums)


# Your NestedIteratorV1 object will be instantiated and called as such:
# i, v = NestedIteratorV1(nestedList), []
# while i.hasNext(): v.append(i.next())

# 解法 2 · 栈
# Instead of flattening everything upfront, we can flatten lazily using a stack. We push the `NestedInteger` objects themselves onto the stack (in reverse order). When checking `hasNext()`, we unpack nested lists on demand until we find an integer at the top. This approach is more memory-efficient when we don't need to iterate through all elements.
# 时间: O(n + d) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
class NestedIteratorV2:
    def __init__(self, nestedList: [NestedInteger]):
        self.stack = nestedList
        self.stack.reverse()

    def next(self) -> int:
        return self.stack.pop().getInteger()

    def hasNext(self) -> bool:
        while self.stack:
            top = self.stack[-1]
            if top.isInteger():
                return True

            self.stack.pop()
            self.stack.extend(reversed(top.getList()))
        return False

NestedIterator = NestedIteratorV1
