# LeetCode 1948 · 删除系统中的重复文件夹 / Delete Duplicate Folders in System · Hard
# 配套笔记  ../LT_1948_Trie与字典检索_删除系统中的重复文件夹.md
# 手算样例 1（参数列表 → 参考结果）  [[["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]] → [["d"],["d","a"]]
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1752
# https://leetcode.cn/problems/delete-duplicate-folders-in-system/
# 字典树 + DFS、排序、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1948.Delete%20Duplicate%20Folders%20in%20System/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-duplicate-folders-in-system.cpp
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

# 解法 1 · 字典树 + DFS
# 以 dfs(node: TrieV1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 两棵子树结构（含子文件夹名）相同则整棵删除。路径条数与深度较大，不能两两序列化比较所有子树对。 先把路径插入字典树，再 DFS 把每个结点的子树编码为排序后的字符串。相同编码的结点互相标记删除。 第二次 DFS 跳过已删结点，收集仍存在的根到叶路径。
# 目录节点 n，签名字符串总长 S。后序编码并哈希子树，字节点排序累计至多 O(n log n) 次键比较，时间 O(S+n log n)，存储 O(S+n)，深链可使 S 达 O(n²)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1948.Delete%20Duplicate%20Folders%20in%20System/README.md
class TrieV1:
    def __init__(self):
        self.children: Dict[str, "TrieV1"] = defaultdict(TrieV1)
        self.deleted: bool = False


class SolutionV1:
    def deleteDuplicateFolder(self, paths: list[list[str]]) -> list[list[str]]:
        root = TrieV1()
        for path in paths:
            cur = root
            for name in path:
                if cur.children[name] is None:
                    cur.children[name] = TrieV1()
                cur = cur.children[name]

        g: Dict[str, TrieV1] = {}

        def dfs(node: TrieV1) -> str:
            if not node.children:
                return ""
            subs: list[str] = []
            for name, child in node.children.items():
                subs.append(f"{name}({dfs(child)})")
            s = "".join(sorted(subs))
            if s in g:
                node.deleted = g[s].deleted = True
            else:
                g[s] = node
            return s

        def dfs2(node: TrieV1) -> None:
            if node.deleted:
                return
            if path:
                ans.append(path[:])
            for name, child in node.children.items():
                # 样例 1 中的一步  name="a", path=[] → path=["a"]。
                path.append(name)
                dfs2(child)
                path.pop()

        dfs(root)
        ans: list[list[str]] = []
        path: list[str] = []
        dfs2(root)
        return ans

# 解法 2 · 排序、哈希计数
# 时间 O(n * m * l + l * tlogt + l * t^2), m is the max number of folders in a path,，空间 O(l * t^2)；时间 O(10 · \Sigma ／paths[i][j]／)，空间 O(10 · \Sigma ／paths[i][j]／)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-duplicate-folders-in-system.cpp
import collections
class SolutionV2(object):
    def deleteDuplicateFolder(self, paths):
        """
        :type paths: List[List[str]]
        :rtype: List[List[str]]
        """
        def mark(node, lookup):
            serialized_tree = "(" + "".join(subfolder + mark(child, lookup) for subfolder, child in sorted(node.items()) if child != "_del") + ")"
            if serialized_tree != "()":
                if serialized_tree in lookup:
                    lookup[serialized_tree]["_del"]
                    node["_del"]
                else:
                    lookup[serialized_tree] = node
            return serialized_tree
        
        def sweep(node, path, result):
            if path:
                result.append(path[:])
            for subfolder, child in node.items():
                if "_del" in child:
                    continue
                path.append(subfolder)
                sweep(child, path, result)
                path.pop()

        _trie = lambda: collections.defaultdict(_trie)
        trie = _trie()
        for path in paths:
            reduce(dict.__getitem__, path, trie)
        mark(trie, {})
        result = []
        sweep(trie, [], result)
        return result

Solution = SolutionV1



# 解法 3 · 字典树、深度优先搜索、排序
# 以 dfs(node: TrieNodeV3) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 核心思路：把相同的子树映射为相同的字符串，就能用哈希表去重了。 如何把子树转化成字符串？为了准确判断两棵子树的结构是否相同，需要做到两点： 1. 字符串需要包含子树所有节点的文件夹名。 2. 字符串要能够表达节点的父子关系。 考察树的递归过程，把向下「递」的动作用一个非字母字符表示，向上「归」的动作用另一个非字母字符表示，就可以描述一棵树的形状了（用非字母字符是为了与文件夹名区分开）。比如说，用左括号表示递，用右括号表示归。从节点 $x$ 向下递到节点 $y$，再归回 $x$，就可以表示为 $x(y)$。如果 $x$ 有两个儿子 $y$ 和 $z$（并且这两个儿子都是叶子），那么子树 $x$ 就可以表示为 $x(y)(z)$。 一般地，定义如下括号表达式： - 对于叶子节点，设其文件夹名为 $S$，则其括号表达式就是 $S$。
# 时间复杂度：O(\ell· mlog m)，其中 m 是字符串的总个数，\ell≤ 10 是单个字符串的长度，题目保证 \ell· m≤ 2· 10^5。瓶颈在排序上。字符串拼接的复杂度是 O(\ell· m)。 排序：最坏情况下一个节点有 O(m) 个儿子，我们会对 O(m) 个字符串排序。会发生 O(mlog m) 次字符串比较，每次 O(\ell) 时间，所以排序的时间复杂度为 O(\ell· mlog m)。 字符串拼接：可能读者会认为当树退化成链时，代码会跑到 O((\ell· m)^2) 时间，但这是不可能的。注意题目的这句话：「对于不在根层级的任意文件夹，其父文件夹也会包含在输入中。」这意味着如果一棵树的高度是 d，那么至少要 1+2+3+…+d = O(d^2) 个字符串才能生成这棵树（可以参考示例 2），所以树的高度只有 O(√ m)。相应地，代码中的 `node.name + subTreeExpr` 会对长为 O(\ell√ m) 的字符串复制拼接 O(√ m…
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/251/d/1948.md
class TrieNodeV3:
    __slots__ = 'son', 'name', 'deleted'

    def __init__(self):
        self.son = {}
        self.name = ''  # 文件夹名称
        self.deleted = False  # 删除标记


class SolutionV3:
    def deleteDuplicateFolder(self, paths: List[List[str]]) -> List[List[str]]:
        root = TrieNodeV3()
        for path in paths:
            # 把 path 插到字典树中，见 208. 实现 Trie
            cur = root
            for s in path:
                if s not in cur.son:
                    cur.son[s] = TrieNodeV3()
                cur = cur.son[s]
                cur.name = s

        expr_to_node = {}  # 子树括号表达式 -> 子树根节点

        def gen_expr(node: TrieNodeV3) -> str:
            if not node.son:  # 叶子
                return node.name  # 表达式就是文件夹名

            # 每个子树的表达式外面套一层括号
            expr = sorted('(' + gen_expr(son) + ')' for son in node.son.values())
            sub_tree_expr = ''.join(expr)  # 按字典序拼接所有子树的表达式
            if sub_tree_expr in expr_to_node:  # 哈希表中有 sub_tree_expr，说明有重复的文件夹
                expr_to_node[sub_tree_expr].deleted = True  # 哈希表中记录的节点标记为删除
                node.deleted = True  # 当前节点标记为删除
            else:
                expr_to_node[sub_tree_expr] = node

            return node.name + sub_tree_expr

        for son in root.son.values():
            gen_expr(son)

        ans = []
        path = []

        # 在字典树上回溯，仅访问未被删除的节点，并将路径记录到答案中
        # 类似 257. 二叉树的所有路径
        def dfs(node: TrieNodeV3) -> None:
            if node.deleted:
                return
            path.append(node.name)
            ans.append(path.copy())  # path[:]
            for child in node.son.values():
                dfs(child)
            path.pop()  # 恢复现场

        for son in root.son.values():
            dfs(son)

        return ans
