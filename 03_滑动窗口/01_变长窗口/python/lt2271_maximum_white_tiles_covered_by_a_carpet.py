# LeetCode 2271 · 毯子覆盖的最多白色砖块数 / Maximum White Tiles Covered by a Carpet · Medium
# 配套笔记  ../LT_2271_滑动窗口_毯子覆盖的最多白色砖块数.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,5],[10,11],[12,18],[20,25],[30,32]],10] → 9
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1040
# https://leetcode.cn/problems/maximum-white-tiles-covered-by-a-carpet/
# 贪心 + 排序 + 滑动窗口、二分查找、排序、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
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

# 解法 1 · 贪心 + 排序 + 滑动窗口
# 地毯长度为 $carpetLen$，砖块是若干互不相交的区间。地毯左端若停在某段中间，覆盖不会优于把它对齐到某一段的左端。因此只需枚举「地毯左端贴在 $tiles[i]$ 的左端」。 砖块先按左端排序。指针 $j$ 维护右端仍被整段盖住的最远砖块，并用 $s$ 记下这些整段的白砖数。若下一段被部分盖住，再补上 $li+carpetLen-tiles[j][0]$。 $j$ 只前进，总时间 $O(n log n)$。 直觉上，毯子的左端点一定与某块瓷砖的左端点重合，这样才能使得毯子覆盖的瓷砖最多。 我们可以来简单证明一下。 如果毯子落在某块瓷砖的中间某个位置，将毯子右移一个，毯子覆盖的瓷砖数量可能减少，也可能不变，但不可能增加；将毯子左移一个，毯子覆盖的瓷砖数量可能不变，也可能增加，但不可能减少。 也就是说，将毯子左移至某块瓷砖的左端点，一定可以使得毯子覆盖的瓷砖数量最多。
# 时间复杂度 O(n log n)。其中 n 为瓷砖的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
class SolutionV1:
    def maximumWhiteTiles(self, tiles: list[list[int]], carpetLen: int) -> int:
        # 1. 先确定 tiles 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        tiles.sort()
        n = len(tiles)
        s = ans = j = 0
        for i, (li, ri) in enumerate(tiles):
            # 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while j < n and tiles[j][1] - li + 1 <= carpetLen:
                s += tiles[j][1] - tiles[j][0] + 1
                # 3. 样例 1 中的一步  j=0 → j=1。
                j += 1
            if j < n and li + carpetLen > tiles[j][0]:
                # 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s + li + carpetLen - tiles[j][0])
            else:
                ans = max(ans, s)
            s -= ri - li + 1
        return ans

# 解法 2 · 二分查找、排序、前缀和
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
class SolutionV2:
  def maximumWhiteTiles(self, tiles: list[list[int]], carpetLen: int) -> int:
    if any(tile[1] - tile[0] + 1 >= carpetLen for tile in tiles):
      return carpetLen

    ans = 0
    prefix = [0] * (len(tiles) + 1)

    # 1. 先使 tiles 有序，后面的二分才能根据中点判断整侧元素。
    tiles.sort()
    starts = [tile[0] for tile in tiles]

    for i, tile in enumerate(tiles):
      length = tile[1] - tile[0] + 1
      prefix[i + 1] = prefix[i] + length

    for i, (s, _) in enumerate(tiles):
      carpetEnd = s + carpetLen - 1
      # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
      endIndex = bisect_right(starts, carpetEnd) - 1
      notCover = max(0, tiles[endIndex][1] - carpetEnd)
      # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, prefix[endIndex + 1] - prefix[i] - notCover)

    return ans

Solution = SolutionV1
