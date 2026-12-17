# LeetCode 771 · 宝石与石头 / Jewels and Stones · Easy
# 配套笔记  ../LT_0771_数组与哈希_宝石与石头.md
# 集合成员查询。
# 手算样例 1（参数列表 → 参考结果）  ["aA","aAAbbbb"] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #408
# https://leetcode.cn/problems/jewels-and-stones/
# 哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0771.Jewels%20and%20Stones/README.md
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

# 解法 1 · 哈希表或数组
# 统计石头里有多少属于宝石。长度 $50$，把宝石放进集合后对每块石头查询。大小写视为不同。 我们可以先用一个哈希表或数组 $s$ 记录所有宝石的类型。然后遍历所有石头，如果当前石头是宝石，就将答案加一。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# 时间复杂度 O(m+n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 jewels 和 stones 的长度，而 \Sigma 是字符集，本题中字符集为所有大小写英文字母的集合。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0771.Jewels%20and%20Stones/README.md
class SolutionV1:
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        # 样例 1 中的一步  jewels="aA" → s={"a","A"}。
        s = set(jewels)
        return sum(c in s for c in stones)

Solution = SolutionV1



# 解法 2 · 数组count
# 因为J里的元素是独一无二的，所以只要数一数S中出现了多少个j就行了。不需要用set().
# 时间复杂度是O(MN)，空间复杂度是O(1)。M是J长度，N是S长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/771.%20Jewels%20and%20Stones%20%E5%AE%9D%E7%9F%B3%E4%B8%8E%E7%9F%B3%E5%A4%B4.md
class SolutionV2(object):
    def numJewelsInStones(self, J, S):
        """
        :type J: str
        :type S: str
        :rtype: int
        """
        return sum(S.count(j) for j in J)
