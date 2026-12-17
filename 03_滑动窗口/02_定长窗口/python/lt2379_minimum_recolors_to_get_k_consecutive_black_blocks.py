# LeetCode 2379 · 得到 K 个黑块的最少涂色次数 / Minimum Recolors to Get K Consecutive Black Blocks · Easy
# 配套笔记  ../LT_2379_滑动窗口_得到_K_个黑块的最少涂色次数.md
# 手算样例 1（参数列表 → 参考结果）  ["WBBWWBBWBW",7] → 3
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #797
# https://leetcode.cn/problems/minimum-recolors-to-get-k-consecutive-black-blocks/
# 滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2379.Minimum%20Recolors%20to%20Get%20K%20Consecutive%20Black%20Blocks/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-recolors-to-get-k-consecutive-black-blocks.md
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

# 解法 1 · 滑动窗口
# 把某一段长 $k$ 的窗口染成全黑，代价等于其中白块个数。扫描所有窗口即可，不必搜索染色方案。 先统计前 $k$ 个白块，再滑窗加减两端，维护白块数的最小值。 我们观察发现，题目实际上求的是一个 $k$ 大小的滑动窗口中白色块的最小数量。 因此，我们只需要遍历字符串 $blocks$，用一个变量 $cnt$ 统计当前窗口中白色块的数量，然后用一个变量 $ans$ 维护最小值即可。 遍历结束后即可得到答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 blocks 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2379.Minimum%20Recolors%20to%20Get%20K%20Consecutive%20Black%20Blocks/README.md
class SolutionV1:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        # 1. 样例 1 中的一步  blocks="WBBWWBBWBW", k=7 → ans=3, cnt=3。
        ans = cnt = blocks[:k].count('W')
        for i in range(k, len(blocks)):
            cnt += blocks[i] == 'W'
            cnt -= blocks[i - k] == 'W'
            # 2. ans 是滚动维护的历史最小值。新候选 cnt 不能改进时保留原值。
            ans = min(ans, cnt)
        return ans

# 解法 2 · 枚举所有候选
# We need to find a window of `k` consecutive blocks that requires the fewest recolors to become all black. A recolor is needed for each white block ('W') in the window. We can check every possible window of size `k` and count the white blocks in each, keeping track of the minimum count.
# 时间: O(n * k) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-recolors-to-get-k-consecutive-black-blocks.md
class SolutionV2:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        res = len(blocks)
        for i in range(len(blocks) - k + 1):
            count_w = 0
            for j in range(i, i + k):
                if blocks[j] == 'W':
                    count_w += 1
            # res 是滚动维护的历史最小值。新候选 count_w 不能改进时保留原值。
            res = min(res, count_w)
        return res

Solution = SolutionV1
