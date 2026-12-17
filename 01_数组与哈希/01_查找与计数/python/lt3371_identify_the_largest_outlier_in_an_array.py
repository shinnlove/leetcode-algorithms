# LeetCode 3371 · 识别数组中的最大异常值 / Identify the Largest Outlier in an Array · Medium
# 配套笔记  ../LT_3371_数组与哈希_识别数组中的最大异常值.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5,10]] → 10
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #591
# https://leetcode.cn/problems/identify-the-largest-outlier-in-an-array/
# 哈希表 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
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

# 解法 1 · 哈希表 + 枚举
# 数组由若干普通元素、它们的和、以及一个异常值构成。 $n ≤ 10^5$，枚举异常值并 $O(1)$ 验证。 总和为 $s$。若 $x$ 是异常值，则 $s-x$ 必须是偶数，且 $(s-x)/2$ 作为「和」必须在其余元素中出现。 哈希表计频率：当「和」等于 $x$ 时需至少两份。取满足条件的最大 $x$。 我们用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数。 接下来，我们枚举数组 $nums$ 中的每个元素 $x$ 作为可能的异常值，对于每个 $x$，我们计算数组 $nums$ 中除了 $x$ 之外的所有元素的和 $t$，如果 $t$ 不是偶数，或者 $t$ 的一半不在 $cnt$ 中，那么 $x$ 不满足条件，我们跳过这个 $x$。否则，如果 $x$ 不等于 $t$ 的一半，或者 $x$ 在 $cnt$ 中出现的次数大于 $1$，那么 $x$ 是一个可能的异常值，我们更新答案。 枚举结束后，返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
class SolutionV1:
    def getLargestOutlier(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[2,3,5,10] → s=20。
        s = sum(nums)
        cnt = Counter(nums)
        ans = -inf
        for x, v in cnt.items():
            t = s - x
            if t % 2 or cnt[t // 2] == 0:
                continue
            if x != t // 2 or v > 1:
                # 2. ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                ans = max(ans, x)
        return ans

Solution = SolutionV1
