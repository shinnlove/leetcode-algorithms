# LeetCode 733 · 图像渲染 / Flood Fill · Easy
# 配套笔记  ../LT_0733_图与网格搜索_图像渲染.md
# 从指定起点扩散同色连通块，旧色等于新色要提前返回。
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,1,0],[1,0,1]],1,1,2] → [[2,2,2],[2,2,0],[2,0,1]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #339
# https://leetcode.cn/problems/flood-fill/
# DFS、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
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

# 解法 1 · DFS
# 从起点把四连通的同色像素改成目标色。网格规模有限，一次遍历即可。起点颜色已是目标色时不应再走，否则会无限重入。 连通块是图上的四邻域，深度优先把每个仍为原色 $oc$ 的邻居改掉即可，改色本身兼作访问标记。 先记下 $oc$，仅当它与 $color$ 不同时从 $(sr,sc)$ 递归。时间与连通块大小成正比。 我们记初始像素的颜色为 $oc$，如果 $oc$ 不等于目标颜色 $color$，我们就从 $(sr, sc)$ 开始深度优先搜索，将所有符合条件的像素点的颜色都更改成目标颜色。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为二维数组 image 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
class SolutionV1:
    def floodFill(
        self, image: list[list[int]], sr: int, sc: int, color: int
    ) -> list[list[int]]:
        def dfs(i: int, j: int):
            image[i][j] = color
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < len(image) and 0 <= y < len(image[0]) and image[x][y] == oc:
                    dfs(x, y)

        # 1. 样例 1 中的一步  image[1][1]=1, sr=1, sc=1 → oc=1。
        oc = image[sr][sc]
        if oc != color:
            # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            dirs = (-1, 0, 1, 0, -1)
            dfs(sr, sc)
        return image

# 解法 2 · BFS
# 方法一用递归，连通块很大时栈深与网格同阶。同一连通只需改层序扩展。 队列从起点出发，弹出后把仍为 $oc$ 的四邻改色入队。渐近复杂度相同，避免递归栈。 我们首先判断初始像素的颜色是否等于目标颜色，如果等于，直接返回原图像。否则，我们可以使用广度优先搜索的方法，从 $(sr, sc)$ 开始，将所有符合条件的像素点的颜色都更改成目标颜色。 具体地，我们定义一个队列 $q$，将初始像素 $(sr, sc)$ 加入队列。然后我们不断从队列中取出像素点 $(i, j)$，将其颜色更改成目标颜色，并将其上下左右四个方向上与初始像素的原始颜色相同的像素点加入队列。直到队列为空，我们就完成了图像的渲染。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为二维数组 image 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0733.Flood%20Fill/README.md
class SolutionV2:
    def floodFill(
        self, image: list[list[int]], sr: int, sc: int, color: int
    ) -> list[list[int]]:
        if image[sr][sc] == color:
            return image
        q = deque([(sr, sc)])
        oc = image[sr][sc]
        image[sr][sc] = color
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < len(image) and 0 <= y < len(image[0]) and image[x][y] == oc:
                    q.append((x, y))
                    image[x][y] = color
        return image

Solution = SolutionV1



# 解法 3 · 深度优先搜索、哈希集合
# 以 dfs(i + 1, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/733.%20Flood%20Fill
class SolutionV3:
  def floodFill(self, image: list[list[int]],
                sr: int, sc: int, newColor: int) -> list[list[int]]:
    startColor = image[sr][sc]
    seen = set()

    def dfs(i: int, j: int) -> None:
      if i < 0 or i == len(image) or j < 0 or j == len(image[0]):
        return
      if image[i][j] != startColor or (i, j) in seen:
        return

      image[i][j] = newColor
      seen.add((i, j))

      dfs(i + 1, j)
      dfs(i - 1, j)
      dfs(i, j + 1)
      dfs(i, j - 1)

    dfs(sr, sc)
    return image
