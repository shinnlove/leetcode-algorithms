# LeetCode 1233 · 删除子文件夹 / Remove Sub-Folders from the Filesystem · Medium
# 配套笔记  ../LT_1233_数组与哈希_删除子文件夹.md
# 路径排序后去除已有父目录的子路径。
# 手算样例 1（参数列表 → 参考结果）  [["/a","/a/b","/c/d","/c/d/e","/c/f"]] → ["/a","/c/d","/c/f"]
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #499
# https://leetcode.cn/problems/remove-sub-folders-from-the-filesystem/
# 排序、字典树、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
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
# 子文件夹在字典序下一定排在其父文件夹之后，且以父路径加 $/$ 为前缀。 $n$ 达 $4× 10^4$，两两检查前缀过慢。 排序后只需与答案中最近保留的文件夹比较：若当前路径是它的子孙则丢弃，否则它本身是新的根文件夹。排序把父子关系变成相邻前缀关系，一遍扫描即可。 我们先将数组 `folder` 按照字典序排序，然后遍历数组，对于当前遍历到的文件夹 $f$，如果它的长度大于等于答案数组中最后一个文件夹的长度，并且它的前缀包含答案数组的最后一个文件夹再加上一个 `/`，则说明 $f$ 是答案数组中最后一个文件夹的子文件夹，我们不需要将其加入答案数组中。否则，我们将 $f$ 加入答案数组中。 遍历结束后，答案数组中的文件夹即为题目要求的答案。
# 时间复杂度 O(mn log n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
class SolutionV1:
    def removeSubfolders(self, folder: list[str]) -> list[str]:
        # 1. 直接重排 folder 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        folder.sort()
        ans = [folder[0]]
        for f in folder[1:]:
            m, n = len(ans[-1]), len(f)
            if m >= n or not (ans[-1] == f[:m] and f[m] == '/'):
                # 2. 样例 1 中的一步  f="/c/d", ans=["/a"] → ans=["/a","/c/d"]。
                ans.append(f)
        return ans

# 解法 2 · 字典树
# 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 排序依赖全局字典序，比较字符串前缀的常数较大。字典树按路径分量插入，节点标记文件夹终点；搜索时一旦碰到终点便整棵子树都是子文件夹，无需再往下走。时间与路径总长成正比，省去排序。 我们可以使用字典树存储数组 `folder` 中的所有文件夹。字典树的每个节点包含 `children` 字段，用于存储当前节点的子节点，以及 `fid` 字段，用于存储当前节点对应的文件夹在数组 `folder` 中的下标。 对于数组 `folder` 中的每个文件夹 $f$，我们先将 $f$ 按照 `/` 分割成若干个子串，然后从根节点开始，依次将子串加入字典树中。接下来，我们从根节点开始搜索字典树，如果当前节点的 `fid` 字段不为 `-1`，则说明当前节点对应的文件夹是答案数组中的一个文件夹，我们将其加入答案数组并且返回。否则，我们递归地搜索当前节点的所有子节点，最终返回答案数组。
# 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
class TrieV2:
    def __init__(self):
        self.children = {}
        self.fid = -1

    def insert(self, i, f):
        node = self
        ps = f.split('/')
        for p in ps[1:]:
            if p not in node.children:
                node.children[p] = TrieV2()
            node = node.children[p]
        node.fid = i

    def search(self):
        def dfs(root):
            if root.fid != -1:
                ans.append(root.fid)
                return
            for child in root.children.values():
                dfs(child)

        ans = []
        dfs(self)
        return ans


class SolutionV2:
    def removeSubfolders(self, folder: list[str]) -> list[str]:
        trie = TrieV2()
        for i, f in enumerate(folder):
            trie.insert(i, f)
        return [folder[i] for i in trie.search()]

# 解法 3 · 哈希集合
# A folder is a subfolder if any of its ancestor paths exist in the input. We can check this efficiently by storing all folder paths in a hash set. For each folder, we examine every prefix ending at a `/` character. If any such prefix exists in the set, the current folder is a subfolder and should be excluded. In code, we use `i` to iterate through the path and check if `f[:i]` exists in the folder set.
# 时间: O(n * m ^ 2) 空间: O(n * m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
class SolutionV3:
    def removeSubfolders(self, folder: List[str]) -> List[str]:
        res = []
        folder_set = set(folder)

        for f in folder:
            res.append(f)
            for i in range(len(f)):
                if f[i] == "/" and f[:i] in folder_set:
                    res.pop()
                    break

        return res

Solution = SolutionV1
