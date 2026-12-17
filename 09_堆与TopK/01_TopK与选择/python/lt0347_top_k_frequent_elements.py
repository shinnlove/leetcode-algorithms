# LeetCode 347 · 前 K 个高频元素 / Top K Frequent Elements · Medium
# 配套笔记  ../LT_0347_堆与TopK_前_K_个高频元素.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,3],2] → [1,2]
# 自测  比较的是出现次数。元素值越大不代表越热门，本题也不要求结果按频率排好。
# 09_堆与TopK / 01_TopK与选择 · 全局 #15
# https://leetcode.cn/problems/top-k-frequent-elements/
# 哈希表 + 优先队列（小根堆）、按出现次数分桶、按频次全量排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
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

# 解法 1 · 哈希表 + 优先队列（小根堆）
# 前 $k$ 个高频元素。全排序为 $O(n log n)$。只需前 $k$，用频次堆或选择即可。 先计数，再取频次最高的 $k$ 个。Python 直接调用 `Counter.most_common(k)`，Java 和 C++ 用大小受限的小根堆选择候选。
# 设 m 为不同元素数。平均时间 O(n + m log(k+1))，频率表和候选合计占 O(m) 空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
class SolutionV1:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        # 样例 1 中的一步  nums=[1,1,1,2,2,3] → cnt={1:3,2:2,3:1}。
        cnt = Counter(nums)
        return [x for x, _ in cnt.most_common(k)]

# 解法 2 · 按出现次数分桶
# Each number in the array appears a certain number of times, and the maximum possible frequency is the length of the array. We can use this idea by creating a list where the index represents a frequency, and at each index we store all numbers that appear exactly that many times. For example: - All numbers that appear `1` time go into group `freq[1]`. - All numbers that appear `2` times go into group `freq[2]`. - And so on.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
class SolutionV2:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = {}
        freq = [[] for i in range(len(nums) + 1)]

        for num in nums:
            count[num] = 1 + count.get(num, 0)
        for num, cnt in count.items():
            freq[cnt].append(num)

        res = []
        for i in range(len(freq) - 1, 0, -1):
            for num in freq[i]:
                res.append(num)
                if len(res) == k:
                    return res

# 解法 3 · 按频次全量排序
# To find the `k` most frequent elements, we first need to know how often each number appears. Once we count the frequencies, we can sort the unique numbers based on how many times they occur. After sorting, the numbers with the highest frequencies will naturally appear at the end of the list. By taking the last `k` entries, we get the `k` most frequent elements. This approach is easy to reason about: count the frequencies → …
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
class SolutionV3:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = {}
        for num in nums:
            count[num] = 1 + count.get(num, 0)

        arr = []
        for num, cnt in count.items():
            arr.append([cnt, num])
        # 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()

        res = []
        while len(res) < k:
            res.append(arr.pop()[1])
        return res

Solution = SolutionV1
