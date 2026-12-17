# LeetCode 532 · 数组中的 k-diff 数对 / K-diff Pairs in an Array · Medium
# 配套笔记  ../LT_0532_二分查找_数组中的_k-diff_数对.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1,4,1,5],2] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1044
# https://leetcode.cn/problems/k-diff-pairs-in-an-array/
# 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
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
# 统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。 一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。 $k$ 固定，查找是期望常数。 由于 $k$ 是一个定值，我们可以用一个哈希表 $ans$ 记录数对的较小值，就能够确定较大的值。最后返回 $ans$ 的大小作为答案。 遍历数组 $nums$，当前遍历到的数 $x$，我们用哈希表 $vis$ 记录此前遍历到的所有数字。若 $x-k$ 在 $vis$ 中，则将 $x-k$ 添加至 $ans$；若 $x+k$ 在 $vis$ 中，则将 $x$ 添加至 $ans$。然后我们将 $x$ 添加至 $vis$。继续遍历数组 $nums$ 直至遍历结束。 最后返回 $ans$ 的大小作为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
class SolutionV1:
    def findPairs(self, nums: list[int], k: int) -> int:
        ans = set()
        vis = set()
        for x in nums:
            if x - k in vis:
                ans.add(x - k)
            if x + k in vis:
                ans.add(x)
            # 样例 1 中的一步  x=3, vis=set() → vis={3}。
            vis.add(x)
        return len(ans)

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
class SolutionV2:
  def findPairs(self, nums: list[int], k: int) -> int:
    ans = 0
    numToIndex = {num: i for i, num in enumerate(nums)}

    for i, num in enumerate(nums):
      target = num + k
      if target in numToIndex and numToIndex[target] != i:
        # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1
        del numToIndex[target]

    return ans

Solution = SolutionV1



# 解法 3 · 字典
# 遇到数组中某数的和或者差在不在数组中都是用``字典``去算啊！这个题使用字典和set就能求出有多少个差为k的了，set能保证不重复计算相同的元素。
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/532.%20K-diff%20Pairs%20in%20an%20Array%20%E6%95%B0%E7%BB%84%E4%B8%AD%E7%9A%84%20k-diff%20%E6%95%B0%E5%AF%B9.md
import collections
class SolutionV3(object):
    def findPairs(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        answer = 0
        counter = collections.Counter(nums)
        for num in set(nums):
            if k > 0 and num + k in counter:
                answer += 1
            if k == 0 and counter[num] > 1:
                answer += 1
        return answer
