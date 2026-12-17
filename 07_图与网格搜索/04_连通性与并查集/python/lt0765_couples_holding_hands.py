# LeetCode 765 · 情侣牵手 / Couples Holding Hands · Hard
# 配套笔记  ../LT_0765_图与网格搜索_情侣牵手.md
# 手算样例 1（参数列表 → 参考结果）  [[0,2,1,3]] → 1
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1319
# https://leetcode.cn/problems/couples-holding-hands/
# 并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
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

# 解法 1 · 并查集
# 情侣两两相邻入座，求最少交换。 $n$ 对情侣，模拟交换可行，但交换次数等于「错坐」连通块的结构。 把一对座位上的两个人映射成情侣编号后，若两对坐在一起则这两对进入同一置换。大小为 $y$ 的环需要 $y-1$ 次交换。 并查集合并每对座位上的情侣编号，答案为对数减去连通块数。
# 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 α(n) 为阿克曼函数的反函数，可以认为是一个很小的常数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
class SolutionV1:
    def minSwapsCouples(self, row: list[int]) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(row) >> 1
        # 2. 样例 1 中的一步  n=2 → p=[0,1]。
        p = list(range(n))
        for i in range(0, len(row), 2):
            a, b = row[i] >> 1, row[i + 1] >> 1
            p[find(a)] = find(b)
        return n - sum(i == find(i) for i in range(n))

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 这个题不愧是Hard题，虽然题目简单，但是没有任何思路。 看了Grandyang大神的做法，使用贪心策略。直接找出第偶数个位置是否和他的另一半在一起，是的话不用交换，否则找出另一半在哪里，然后直接把现在和自己坐在一起的人与自己的另一半的位置交换即可。（不会证明） 原文是： > 当我们暂时对如何用代码来解决问题没啥头绪的时候，一个很好的办法是，先手动解决问题，意思是，假设这道题不要求你写代码，就让你按照要求排好序怎么做。我们随便举个例子来说吧，比如： > > [3 1 4 0 2 5] > > 我们如何将其重新排序呢？首先明确，我们交换数字位置的动机是要凑对儿，如果我们交换的两个数字无法组成新对儿，那么这个交换就毫无意义。来手动交换吧，我们两个两个的来看数字，前两个数是3和1，我们知道其不成对儿，数字3的老相好是2，不是1，那么怎么办呢？我们就把1和2交换位置呗。
# 最坏情况下的时间复杂度是O(N^2)，空间复杂度是O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/765.%20Couples%20Holding%20Hands%20%E6%83%85%E4%BE%A3%E7%89%B5%E6%89%8B.md
class SolutionV2(object):
    def minSwapsCouples(self, row):
        """
        :type row: List[int]
        :rtype: int
        """
        res = 0
        n = len(row)
        for i in range(0, n - 1, 2):
            if row[i + 1] == (row[i] ^ 1):
                continue
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if row[j] == (row[i] ^ 1):
                    row[j], row[i + 1] = row[i + 1], row[j]
            # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            res += 1
        return res
