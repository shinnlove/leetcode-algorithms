# LeetCode 3397 · 执行操作后不同元素的最大数量 / Maximum Number of Distinct Elements After Operations · Medium
# 配套笔记  ../LT_3397_贪心_执行操作后不同元素的最大数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,3,4],2] → 6
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #759
# https://leetcode.cn/problems/maximum-number-of-distinct-elements-after-operations/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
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

# 解法 1 · 贪心 + 排序
# 每个 $x$ 可变成 $[x-k,x+k]$ 内任一整数，求最多能得到多少个不同值。 $n ≤ 10^5$，排序后从左往右贪心占最小还能用的整数。 已用最大值记为 $pre$。当前 $x$ 取 $min(x+k,max(x-k,pre+1))$，若仍大于 $pre$ 则占用并计数。 先占较小值给后面更大的区间留下空位，因此必须先排序。 我们不妨对数组 $nums$ 排序，然后从左到右考虑每个元素 $x$。 对于第一个元素，我们可以贪心地将其变为 $x - k$，这样可以使得 $x$ 尽可能小，给后续的元素留下更多的空间。我们用变量 $pre$ 当前使用到的元素的最大值，初始化为负无穷大。 对于后续的元素 $x$，我们可以贪心地将其变为 $min(x + k, max(x - k, pre + 1))$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
class SolutionV1:
    def maxDistinctElements(self, nums: list[int], k: int) -> int:
        # 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        nums.sort()
        ans = 0
        pre = -inf
        for x in nums:
            # 2. 样例 1 中的一步  x=1, k=2, pre=-inf → cur=-1。
            cur = min(x + k, max(x - k, pre + 1))
            if cur > pre:
                # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                pre = cur
        return ans

Solution = SolutionV1
