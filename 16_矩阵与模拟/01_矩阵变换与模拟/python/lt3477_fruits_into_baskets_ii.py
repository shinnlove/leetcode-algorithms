# LeetCode 3477 · 水果成篮 II / Fruits Into Baskets II · Easy
# 配套笔记  ../LT_3477_矩阵与模拟_水果成篮_II.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,5],[3,5,4]] → 1
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #507
# https://leetcode.cn/problems/fruits-into-baskets-ii/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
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
# 每个水果放进最左侧容量足够且尚未使用的篮子。数据规模允许对每个水果扫描全部篮子。 需要标记已用篮子，否则同一篮子会被重复占用。 布尔数组 $vis$ 记录占用。水果从左到右，篮子同样从左到右找第一只合格者；找不到则计入未放置数。 我们用一个长度为 $n$ 的布尔数组 $vis$ 记录已经被使用的篮子，用一个答案变量 $ans$ 记录所有未被放置的水果，初始时 $ans = n$。 接下来，我们遍历每一种水果 $x$，对于当前水果，我们遍历所有的篮子，找出第一个未被使用，且容量大于等于 $x$ 的篮子 $i$。如果找到了，那么答案 $ans$ 减 $1$。 遍历结束后，返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 fruits 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
class SolutionV1:
    def numOfUnplacedFruits(self, fruits: list[int], baskets: list[int]) -> int:
        n = len(fruits)
        # 1. 样例 1 中的一步  n=3 → vis=[False,False,False]。
        vis = [False] * n
        ans = n
        for x in fruits:
            for i, y in enumerate(baskets):
                if y >= x and not vis[i]:
                    # 2. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = True
                    ans -= 1
                    break
        return ans

Solution = SolutionV1



# 解法 2 · 线段树, 二分查找
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/fruits-into-baskets-ii.cpp
# Time:  O(nlogn)
# Space: O(n)

# segment tree, binary search
class SolutionV2(object):
    def numOfUnplacedFruits(self, fruits, baskets):
        """
        :type fruits: List[int]
        :type baskets: List[int]
        :rtype: int
        """
        class SegmentTree(object):
            def __init__(self, N,
                        build_fn=lambda _: 0,
                        query_fn=lambda x, y: y if x is None else x if y is None else max(x, y),
                        update_fn=lambda x: x):
                self.tree = [None]*(2*2**((N-1).bit_length()))
                self.base = len(self.tree)//2
                self.query_fn = query_fn
                self.update_fn = update_fn
                for i in range(self.base, self.base+N):
                    self.tree[i] = build_fn(i-self.base)
                for i in reversed(range(1, self.base)):
                    self.tree[i] = query_fn(self.tree[2*i], self.tree[2*i+1])

            def update(self, i, h):
                x = self.base+i
                self.tree[x] = self.update_fn(h)
                # 边界自测  令 x 恰好等于 1，不会进入循环体。若改变比较符号，最小反例是什么？
                while x > 1:
                    x //= 2
                    self.tree[x] = self.query_fn(self.tree[x*2], self.tree[x*2+1])

            def binary_search(self, x):
                if self.tree[1] < x:
                    return -1
                i = 1
                while not i >= self.base:
                    if self.tree[2*i] >= x:
                        i = 2*i
                    else:
                        i = 2*i+1
                return i-self.base

        def build(i):
            return baskets[i]

        st = SegmentTree(len(baskets), build_fn=build)
        result = 0
        for x in fruits:
            i = st.binary_search(x)
            if i == -1:
                result += 1
            else:
                st.update(i, 0)
        return result


