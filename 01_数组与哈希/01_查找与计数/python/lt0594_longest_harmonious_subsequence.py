# LeetCode 594 · 最长和谐子序列 / Longest Harmonious Subsequence · Easy
# 配套笔记  ../LT_0594_数组与哈希_最长和谐子序列.md
# 候选值只能相差一，比较相邻频次。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,2,5,2,3,7]] → 5
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #458
# https://leetcode.cn/problems/longest-harmonious-subsequence/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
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

# 解法 1 · 哈希表
# 和谐子序列的最大值与最小值之差恰为 $1$。子序列可打乱顺序，因此只关心取值。枚举所有子序列不现实。 计数每个值的出现次数。对每个 $x$，若 $x+1$ 也出现，则 $cnt[x]+cnt[x+1]$ 就是以这两值为元素的最长和谐子序列。取这些长度的最大。 我们可以用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数，然后遍历哈希表中的每个键值对 $(x, c)$，如果哈希表中存在键 $x + 1$，那么 $nums$ 中元素 $x$ 和 $x + 1$ 出现的次数之和 $c + cnt[x + 1]$ 就是一个和谐子序列，我们只需要在所有和谐子序列中找到最大的长度即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
class SolutionV1:
    def findLHS(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[1,3,2,2,5,2,3,7] → cnt={1:1,3:2,2:3,5:1,7:1}。
        cnt = Counter(nums)
        return max((c + cnt[x + 1] for x, c in cnt.items() if cnt[x + 1]), default=0)

Solution = SolutionV1



# 解法 2 · 统计次数
# 重点是对题目进行抽象，这个题可以把和谐子序列抽象成一个只存在相邻两个数字的数组，位置无所谓的。 那么，我们应该，先数每个数字出现的次数，然后对每个数字num，找num+1是否存在，如果存在就记录两个和的最大值。
# L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/594.%20Longest%20Harmonious%20Subsequence%20%E6%9C%80%E9%95%BF%E5%92%8C%E8%B0%90%E5%AD%90%E5%BA%8F%E5%88%97.md
from collections import Counter
class SolutionV2(object):
    def findLHS(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        counter = Counter(nums)
        nums_set = set(nums)
        longest = 0
        for num in nums_set:
            if num + 1 in counter:
                # longest 是滚动维护的历史最大值。新候选 counter[num] + counter[num + 1] 不能改进时保留原值。
                longest = max(longest, counter[num] + counter[num + 1])
        return longest
