# LeetCode 1475 · 商品折扣后的最终价格 / Final Prices With a Special Discount in a Shop · Easy
# 配套笔记  ../LT_1475_栈与队列_商品折扣后的最终价格.md
# 手算样例 1（参数列表 → 参考结果）  [[8,4,6,2,3]] → [4,2,4,2,3]
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #587
# https://leetcode.cn/problems/final-prices-with-a-special-discount-in-a-shop/
# 单调栈、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1475.Final%20Prices%20With%20a%20Special%20Discount%20in%20a%20Shop/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/28/a/1475.md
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

# 解法 1 · 单调栈
# 折扣是右侧第一个不超过当前价格的值。 $n≤ 500$ 可双重循环，单调栈可在线性时间内找「下一个更小或相等」。从右往左维护递增栈，栈顶即折扣，就地改写。 题目实际上是求每个元素右侧第一个比它小的元素，可以使用单调栈来解决。 我们逆序遍历数组 $prices$，利用单调栈找出左侧最近一个比当前元素小的元素，然后计算折扣。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1475.Final%20Prices%20With%20a%20Special%20Discount%20in%20a%20Shop/README.md
class SolutionV1:
    def finalPrices(self, prices: list[int]) -> list[int]:
        stk = []
        for i in reversed(range(len(prices))):
            x = prices[i]
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and x < stk[-1]:
                stk.pop()
            if stk:
                prices[i] -= stk[-1]
            # 2. 样例 1 中的一步  x=3, stk=[] → stk=[3]。
            stk.append(x)
        return prices

# 解法 2 · 逐项维护状态
# 本题要求的是在 $i$ 右边最近的 $≤ prices[i]$ 的数，这是单调栈的标准应用，原理请看 单调栈【基础算法精讲 26】。 栈中记录折扣值。
# 时间复杂度：O(n)，其中 n 是 prices 的长度。虽然我们写了个二重循环，但站在每个元素的视角看，这个元素在二重循环中最多入栈出栈各一次，因此循环次数之和是 O(n)，所以时间复杂度是 O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/28/a/1475.md
class SolutionV2:
    def finalPrices(self, prices: List[int]) -> List[int]:
        n = len(prices)
        ans = [0] * n
        st = [0]  # 哨兵，作为没有折扣时的栈顶值
        for i in range(n - 1, -1, -1):
            p = prices[i]
            while st[-1] > p:
                st.pop()  # p 比栈顶小，比栈顶更能成为左侧元素的折扣值
            # 循环结束后，栈顶的价格 <= p，作为折扣值
            ans[i] = p - st[-1]
            st.append(p)
        return ans

Solution = SolutionV1
