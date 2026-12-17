# LeetCode 2948 · 交换得到字典序最小的数组 / Make Lexicographically Smallest Array by Swapping Elements · Medium
# 配套笔记  ../LT_2948_图与网格搜索_交换得到字典序最小的数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,3,9,8],2] → [1,3,5,8,9]
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #853
# https://leetcode.cn/problems/make-lexicographically-smallest-array-by-swapping-elements/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2948.Make%20Lexicographically%20Smallest%20Array%20by%20Swapping%20Elements/README.md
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

# 解法 1 · 排序
# 差值不超过 $limit$ 的元素可交换，传递后形成一个连通块。排序后相邻差 $≤ limit$ 的一段即可两两到达，块与块之间不能交换。 每个块内的值可任意重排到该块原下标上。将 $(\text{值},\text{下标})$ 排序后切块，再把块内下标排序，按值从小到大填回，即得全局字典序最小。 $n ≤ 10^5$。 根据题目描述，排序后的数组 $nums$ 可以划分成若干个子数组，使得每个子数组中的相邻元素之差不超过 $limit$。 那么，可以通过交换得到的字典序最小的数组就是将每个子数组中的元素排序后，依次填入原数组所在位置得到的数组。 我们首先将数组 $nums$ 中的元素和它们的下标组成一个二元组数组，并按照元素的值进行排序。然后，我们遍历排序后的二元组数组，找到每个子数组的范围，并将子数组中的元素按照下标进行排序后，填入原数组所在位置得到最终的结果。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2948.Make%20Lexicographically%20Smallest%20Array%20by%20Swapping%20Elements/README.md
class SolutionV1:
    def lexicographicallySmallestArray(self, nums: list[int], limit: int) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  nums=[1,5,3,9,8], n=5 → arr=[(1,0),(3,2),(5,1),(8,4),(9,3)]。
        arr = sorted(zip(nums, range(n)))
        ans = [0] * n
        i = 0
        # 2. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i + 1
            while j < n and arr[j][0] - arr[j - 1][0] <= limit:
                j += 1
            idx = sorted(k for _, k in arr[i:j])
            for k, (x, _) in zip(idx, arr[i:j]):
                ans[k] = x
            i = j
        return ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索、排序
# 记录每段的元素到 $groups[i]$ 中，其中 $groups[i]$ 表示段 $i$ 的元素（升序），用队列保存，方便从小到大取出。 记录 $nums$ 的下标 $0,1,2,\ldots,n-1$ 分别属于哪个段。定义 $belong[i]$ 表示 $nums$ 下标 $i$ 属于编号为 $belong[i]$ 的段。 最后遍历 $belong$，取出 $groups[belong[i]]$ 的队首，即为 $ans[i]$。
# 时间复杂度：O(nlog n)，其中 n 是 nums 的长度。瓶颈在排序上。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/373/c/README.md
class SolutionV2:
    def lexicographicallySmallestArray(self, nums: List[int], limit: int) -> List[int]:
        n = len(nums)
        pos = sorted(range(n), key=lambda i: nums[i])
        # 排序后，nums[pos[i]] 是递增的

        groups = []
        belong = [0] * n
        for i, p in enumerate(pos):
            if i == 0 or nums[p] - nums[pos[i - 1]] > limit:
                groups.append(deque())  # 新的段
            # 保存同一段内的数据，同时记录 pos[i] 属于哪一段
            groups[-1].append(nums[p])
            belong[p] = len(groups) - 1

        ans = [0] * n
        for i, gid in enumerate(belong):
            ans[i] = groups[gid].popleft()
        return ans
