# LeetCode 2250 · 统计包含每个点的矩形数目 / Count Number of Rectangles Containing Each Point · Medium
# 配套笔记  ../LT_2250_二分查找_统计包含每个点的矩形数目.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[2,5]],[[2,1],[1,4]]] → [2,1]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #930
# https://leetcode.cn/problems/count-number-of-rectangles-containing-each-point/
# 排序 + 二分、按纵坐标排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 排序 + 二分
# 矩形从原点出发，问每个点被多少矩形包含。矩形与询问均达 $5× 10^4$，高只有 $100$，宽可达 $10^9$。对每个点扫描全部矩形不可行。高度很小，可按高度分组。 把矩形宽度按高度放入列表并排序。询问点 $(x,y)$ 能被高度 $h ≥ y$ 且宽度 $≥ x$ 的矩形盖住，于是对 $h$ 从 $y$ 到 $100$ 做一次下界查找。单点 $O(H log n)$。
# R 个矩形，P 个点，高度最多 H=100。分高度排序 O(R log R)，每次查询最多 H 次二分 O(H log(R+1))，辅助 O(R+P)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
class SolutionV1:
    def countRectangles(
        self, rectangles: list[list[int]], points: list[list[int]]
    ) -> list[int]:
        d = defaultdict(list)
        for x, y in rectangles:
            # 样例 1 中的一步  x=1, d={}, y=2 → d[2]=[1]。
            d[y].append(x)
        for y in d.keys():
            d[y].sort()
        ans = []
        for x, y in points:
            cnt = 0
            for h in range(y, 101):
                xs = d[h]
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                cnt += len(xs) - bisect_left(xs, x)
            ans.append(cnt)
        return ans

# 解法 2 · 按纵坐标排序
# 注：如果这题纵坐标的范围也是 $10^9$，我们还可以用名次树来做出此题（如 Python 的 `SortedList`）。 - 时间复杂度：$O(nlog n + mlog m+mlog n)$。这种做法就与 $H$ 无关了。 - 空间复杂度：$O(n+m)$。
# 时间复杂度：O(Hm + nlog n + mlog m)。 空间复杂度：O(H+m)。 时间复杂度：O((n+Hm)log n)。 空间复杂度：O(n+H)。不计返回值的空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
from sortedcontainers import SortedList

class SolutionV2:
    def countRectangles(self, rectangles: List[List[int]], points: List[List[int]]) -> List[int]:
        rectangles.sort(key=lambda r: -r[1])
        n = len(points)
        ans = [0] * n
        i, xs = 0, SortedList()
        for (x, y), id in sorted(zip(points, range(n)), key=lambda x: -x[0][1]):
            while i < len(rectangles) and rectangles[i][1] >= y:
                xs.add(rectangles[i][0])
                i += 1
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            ans[id] = i - xs.bisect_left(x)
        return ans

Solution = SolutionV1



# 解法 3 · 桶排序, 二分查找
# 与首解相比，省去散列表。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn + m * max_y * logn), n = len(rectangles), m = len(points)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-number-of-rectangles-containing-each-point.cpp
# Time:  O(nlogn + m * max_y * logn), n = len(rectangles), m = len(points)
# Space: O(n)

import bisect


# bucket sort, binary search
class SolutionV3(object):
    def countRectangles(self, rectangles, points):
        """
        :type rectangles: List[List[int]]
        :type points: List[List[int]]
        :rtype: List[int]
        """
        max_y = max(y for _, y in rectangles)
        buckets = [[] for _ in range(max_y+1)]
        for x, y in rectangles:
            buckets[y].append(x)
        for bucket in buckets:
            # 先使 bucket 有序，后面的二分才能根据中点判断整侧元素。
            bucket.sort()
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return [sum(len(buckets[y])-bisect.bisect_left(buckets[y], x) for y in range(y, max_y+1))
                for x, y in points]
