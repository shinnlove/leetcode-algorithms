# LeetCode 744 · 寻找比目标字母大的最小字母 / Find Smallest Letter Greater Than Target · Easy
# 配套笔记  ../LT_0744_二分查找_寻找比目标字母大的最小字母.md
# 手算样例 1（参数列表 → 参考结果）  [["c","f","j"],"a"] → "c"
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #640
# https://leetcode.cn/problems/find-smallest-letter-greater-than-target/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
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

# 解法 1 · 二分查找
# 在非递减的字母数组中找严格大于 $target$ 的最小字符，并环形回到开头。 $n≤ 10^4$，有序故可二分。 这是上界查找：第一个大于目标的位置。若该位置等于 $n$，则应取 $letters[0]$，对下标取模即可。 对码值做 $bisect\_right$，返回 $letters[i\bmod n]$。时间 $O(log n)$。 由于 $letters$ 是按照非递减顺序排序的，所以我们可以使用二分查找来找到大于 $target$ 的最小字符。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n$。对于每一次二分查找，我们计算中间位置 $mid = (l + r) / 2$，如果 $letters[mid] > target$，则说明我们需要在左半部分继续查找，即 $r = mid$；否则我们需要在右半部分继续查找，即 $l = mid + 1$。 最后我们返回 $letters[l \bmod n]$ 即可。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是 letters 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
class SolutionV1:
    def nextGreatestLetter(self, letters: list[str], target: str) -> str:
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        # 样例 1 中的一步  letters=["c","f","j"], target="a" → i=0。
        i = bisect_right(letters, ord(target), key=lambda c: ord(c))
        return letters[i % len(letters)]

Solution = SolutionV1



# 解法 2 · 线性扫描
# 找到第一个比指定字符大的。如果没找到的话，列表是可以循环的。也就是说如果没找到就返回列表第一个字符。
# 排序数组中的上界二分 O(log n)，线性扫描 O(n)，额外 O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/744.%20Find%20Smallest%20Letter%20Greater%20Than%20Target%20%E5%AF%BB%E6%89%BE%E6%AF%94%E7%9B%AE%E6%A0%87%E5%AD%97%E6%AF%8D%E5%A4%A7%E7%9A%84%E6%9C%80%E5%B0%8F%E5%AD%97%E6%AF%8D.md
class SolutionV2(object):
    def nextGreatestLetter(self, letters, target):
        """
        :type letters: List[str]
        :type target: str
        :rtype: str
        """
        for letter in letters:
        ## 提交了之后发现不用使用ord，字符可以用'>''<'比较大小
            if ord(letter) > ord(target):
                return letter
        return letters[0]
