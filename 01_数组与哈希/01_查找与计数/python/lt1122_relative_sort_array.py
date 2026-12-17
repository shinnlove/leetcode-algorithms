# LeetCode 1122 · 数组的相对排序 / Relative Sort Array · Easy
# 配套笔记  ../LT_1122_数组与哈希_数组的相对排序.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1,3,2,4,6,7,9,2,19],[2,1,4,3,9,6]] → [2,2,2,1,4,3,3,9,6,7,19]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #906
# https://leetcode.cn/problems/relative-sort-array/
# 自定义排序、计数排序、哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/relative-sort-array.md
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

# 解法 1 · 自定义排序
# 排序关键字由 $arr2$ 中的相对次序决定，未出现的元素再按自身大小排在后面。哈希表记下 $arr2$ 的下标，自定义比较键为「在表中则用下标，否则用 $1000+x$」，一次排序即可同时处理两类元素。 $arr2$ 中的值互不相同，下标作为次序是稳定的。 我们先用哈希表 $pos$ 记录数组 $arr2$ 中每个元素的位置。然后，我们将数组 $arr1$ 中的每个元素映射成一个二元组 $(pos.get(x, 1000 + x), x)$，并对二元组进行排序。最后我们取出所有二元组的第二个元素并返回即可。
# 时间复杂度 O(n log n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 arr1 和 arr2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
class SolutionV1:
    def relativeSortArray(self, arr1: list[int], arr2: list[int]) -> list[int]:
        # 样例 1 中的一步  arr2=[2,1,4,3,9,6] → pos={2:0,1:1,4:2,3:3,9:4,6:5}。
        pos = {x: i for i, x in enumerate(arr2)}
        return sorted(arr1, key=lambda x: pos.get(x, 1000 + x))

# 解法 2 · 计数排序
# 方法一的比较排序为 $O(n log n)$。值域不大时，先统计 $arr1$ 频次，再按 $arr2$ 顺序依次输出，最后按值扫描剩余元素，可在线性时间内完成。 我们可以使用计数排序的思想，首先统计数组 $arr1$ 中每个元素的出现次数，然后按照数组 $arr2$ 中的顺序，将 $arr1$ 中的元素按照出现次数放入答案数组 $ans$ 中。最后，我们遍历 $arr1$ 中的所有元素，将未在 $arr2$ 中出现的元素按照升序放入答案数组 $ans$ 的末尾。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 arr1 和 arr2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
class SolutionV2:
    def relativeSortArray(self, arr1: list[int], arr2: list[int]) -> list[int]:
        cnt = Counter(arr1)
        ans = []
        for x in arr2:
            ans.extend([x] * cnt[x])
            cnt.pop(x)
        mi, mx = min(arr1), max(arr1)
        for x in range(mi, mx + 1):
            ans.extend([x] * cnt[x])
        return ans

# 解法 3 · 哈希表
# Instead of repeatedly scanning `arr1` for each element in `arr2`, we can first count the frequency of each element in `arr1` using a hash map. This allows O(1) lookups when building the result. We also use a set to quickly identify which elements from `arr1` are not in `arr2`. These "extra" elements are collected separately, sorted, and appended to the end of the result.
# 时间: O(n + m + n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/relative-sort-array.md
class SolutionV3:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        arr2_set = set(arr2)
        arr1_count = defaultdict(int)
        end = []

        for num in arr1:
            if num not in arr2_set:
                end.append(num)
            # arr1_count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            arr1_count[num] += 1
        end.sort()

        res = []
        for num in arr2:
            for _ in range(arr1_count[num]):
                res.append(num)
        return res + end

Solution = SolutionV1
