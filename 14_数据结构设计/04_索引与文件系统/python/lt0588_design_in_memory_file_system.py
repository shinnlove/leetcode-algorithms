# LeetCode 588 · 设计内存文件系统 / Design In-Memory File System · Hard
# 配套笔记  ../LT_0588_数据结构设计_设计内存文件系统.md
# 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
# 14_数据结构设计 / 04_索引与文件系统 · 全局 #574
# https://leetcode.cn/problems/design-in-memory-file-system/
# Using separate Directory and File List、Using unified Directory and File List
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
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

# 解法 1 · Using separate Directory and File List
# A file system has a natural tree structure where each directory can contain subdirectories and files. We model this by creating a `Dir` class that holds two hash maps: one for subdirectories and one for files. The root of the file system is a single `Dir` object. When we need to navigate to a path, we split it by "/" and traverse through the tree one directory at a time. This separation of directories and files makes it eas…
# 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
class FileSystemV1:
    class Dir:
        def __init__(self):
            self.dirs = {}
            self.files = {}

    def __init__(self):
        self.root = self.Dir()

    def ls(self, path: str) -> List[str]:
        t = self.root
        files = []

        if path != "/":
            d = path.split("/")

            for i in range(1, len(d) - 1):
                t = t.dirs[d[i]]

            if d[-1] in t.files:
                files.append(d[-1])
                return files
            else:
                t = t.dirs[d[-1]]

        files.extend(t.dirs.keys())
        files.extend(t.files.keys())
        # 直接重排 files 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        files.sort()
        return files

    def mkdir(self, path: str) -> None:
        t = self.root
        d = path.split("/")

        for i in range(1, len(d)):
            if d[i] not in t.dirs:
                t.dirs[d[i]] = self.Dir()
            t = t.dirs[d[i]]

    def addContentToFile(self, filePath: str, content: str) -> None:
        t = self.root
        d = filePath.split("/")

        for i in range(1, len(d) - 1):
            t = t.dirs[d[i]]

        if d[-1] not in t.files:
            t.files[d[-1]] = ""
        t.files[d[-1]] += content

    def readContentFromFile(self, filePath: str) -> str:
        t = self.root
        d = filePath.split("/")

        for i in range(1, len(d) - 1):
            t = t.dirs[d[i]]

        return t.files[d[-1]]

# 解法 2 · Using unified Directory and File List
# Instead of maintaining separate maps for directories and files, we can use a single unified structure. Each node in our tree is a `File` object that can act as either a directory or a file. A boolean flag `isFile` tells us which role it plays. Directories store child nodes in a map, while files store their content in a string. This unified approach simplifies the data structure since we only need one type of node, and path …
# 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
class FileSystemV2:
    class File:
        def __init__(self):
            self.isfile = False
            self.files = {}
            self.content = ""

    def __init__(self):
        self.root = self.File()

    def ls(self, path: str) -> List[str]:
        t = self.root
        files = []
        if path != "/":
            d = path.split("/")
            for i in range(1, len(d)):
                t = t.files[d[i]]
            if t.isfile:
                files.append(d[-1])
                return files
        res_files = sorted(t.files.keys())
        return res_files

    def mkdir(self, path: str) -> None:
        t = self.root
        d = path.split("/")
        for i in range(1, len(d)):
            if d[i] not in t.files:
                t.files[d[i]] = self.File()
            t = t.files[d[i]]

    def addContentToFile(self, filePath: str, content: str) -> None:
        t = self.root
        d = filePath.split("/")
        for i in range(1, len(d) - 1):
            t = t.files[d[i]]
        if d[-1] not in t.files:
            t.files[d[-1]] = self.File()
        t = t.files[d[-1]]
        t.isfile = True
        t.content += content

    def readContentFromFile(self, filePath: str) -> str:
        t = self.root
        d = filePath.split("/")
        for i in range(1, len(d) - 1):
            t = t.files[d[i]]
        return t.files[d[-1]].content

FileSystem = FileSystemV1



# 解法 3 · 前缀树
# 文件系统要按路径分层：`ls`、`mkdir`、追加与读取。把整棵目录做成哈希表路径可以，但前缀共享与目录列举不自然。 字典树按路径分量向下走：每个节点带 `children`、是否文件、以及文件内容列表。`insert` 沿途建节点，`search` 走到目标。`ls` 对文件返回文件名，对目录返回排序后的子名。路径操作与树深成正比。
# 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0588.Design%20In-Memory%20File%20System/README.md
class TrieV3:
    def __init__(self):
        self.name = None
        self.isFile = False
        self.content = []
        self.children = {}

    def insert(self, path, isFile):
        node = self
        ps = path.split('/')
        for p in ps[1:]:
            if p not in node.children:
                node.children[p] = TrieV3()
            node = node.children[p]
        node.isFile = isFile
        if isFile:
            node.name = ps[-1]
        return node

    def search(self, path):
        node = self
        if path == '/':
            return node
        ps = path.split('/')
        for p in ps[1:]:
            if p not in node.children:
                return None
            node = node.children[p]
        return node


class FileSystemV3:
    def __init__(self):
        self.root = TrieV3()

    def ls(self, path: str) -> list[str]:
        node = self.root.search(path)
        if node is None:
            return []
        if node.isFile:
            return [node.name]
        return sorted(node.children.keys())

    def mkdir(self, path: str) -> None:
        self.root.insert(path, False)

    def addContentToFile(self, filePath: str, content: str) -> None:
        node = self.root.insert(filePath, True)
        node.content.append(content)

    def readContentFromFile(self, filePath: str) -> str:
        node = self.root.search(filePath)
        return ''.join(node.content)


# Your FileSystemV3 object will be instantiated and called as such:
# obj = FileSystemV3()
# param_1 = obj.ls(path)
# obj.mkdir(path)
# obj.addContentToFile(filePath,content)
# param_4 = obj.readContentFromFile(filePath)
