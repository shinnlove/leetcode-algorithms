# LeetCode 1967 · 作为子字符串出现在单词中的字符串数目 / Number of Strings That Appear as Substrings in Word · Easy
# 配套笔记  ../LT_1967_字符串专项_作为子字符串出现在单词中的字符串数目.md
# 手算样例 1（参数列表 → 参考结果）  [["a","abc","bc","d"],"abc"] → 3
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #856
# https://leetcode.cn/problems/number-of-strings-that-appear-as-substrings-in-word/
# 模拟、暴力、AC 自动机
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1967.Number%20of%20Strings%20That%20Appear%20as%20Substrings%20in%20Word/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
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

# 解法 1 · 模拟
# 模式串与文本都较短，直接判断 $p$ 是否为 $word$ 的子串并计数即可，无需自动机。
# 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别为 patterns 和 word 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1967.Number%20of%20Strings%20That%20Appear%20as%20Substrings%20in%20Word/README.md
class SolutionV1:
    def numOfStrings(self, patterns: list[str], word: str) -> int:
        return sum(p in word for p in patterns)

# 解法 2 · 暴力
# 遍历 $patterns$。如果 $patterns[i]$ 在 $word$ 中，把答案增加一。
# 时间复杂度：O(nL)，其中 n 是 word 的长度，L 是 patterns 中所有字符串的长度之和。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
class SolutionV2:
    def numOfStrings(self, patterns: List[str], word: str) -> int:
        return sum(pattern in word for pattern in patterns)

# 解法 3 · AC 自动机
# - 时间复杂度：$O(nL)$，其中 $n$ 是 $word$ 的长度，$L$ 是 $patterns$ 中所有字符串的长度之和。 - 空间复杂度：$O(1)$。 原理见 OI Wiki。学习之前推荐先阅读 字典树原理讲解 和 KMP 原理讲解。 ⚠注：本题数据范围小，AC 自动机运行时间比暴力慢。读者可以在 P3808 AC 自动机（简单版） 提交数据范围更大的版本。
# 时间复杂度：O(L／\Sigma／ + n)，其中 n 是 word 的长度，L 是 patterns 中所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L／\Sigma／ + n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
class NodeV3:
    __slots__ = 'son', 'fail', 'last', 'cnt'

    def __init__(self):
        self.son = [None] * 26
        self.fail = None  # 当 node.son[i] 失配时，node.fail.son[i] 即为下一个待匹配节点（等于 root 则表示没有匹配）
        self.last = None  # 后缀链接（suffix link），用来快速跳到一定是某个模式串末尾的节点（等于 root 则表示匹配结束）
        self.cnt = 0  # node 是 cnt 个模式串的末尾


class AhoCorasickV3:
    def __init__(self):
        self.root = NodeV3()

    # 把模式串 pattern 插入 AC 自动机（代码和字典树一样）
    def put(self, pattern: str) -> None:
        cur = self.root
        for ch in pattern:
            i = ord(ch) - ord('a')
            if cur.son[i] is None:
                cur.son[i] = NodeV3()
            cur = cur.son[i]
        cur.cnt += 1

    # BFS，构建 AC 自动机的 fail 和 last，方便快速查询
    def build_fail(self) -> None:
        self.root.fail = self.root.last = self.root

        q = deque()
        for i, son in enumerate(self.root.son):
            if son is None:
                self.root.son[i] = self.root
                continue
            son.fail = son.last = self.root  # 第一层的 fail 都指向根节点
            q.append(son)

        # BFS
        while q:
            cur = q.popleft()
            for i, son in enumerate(cur.son):
                if son is None:
                    # 把虚拟子节点 cur.son[i] 设置为 cur.fail.son[i]
                    # 方便失配时直接跳到下一个可能匹配的位置（但不一定是某个模式串的末尾）
                    cur.son[i] = cur.fail.son[i]
                    continue
                son.fail = cur.fail.son[i]  # 计算失配位置
                # 沿着 last 往上走，可以直接跳到一定是某个模式串末尾的节点（如果跳到 root 表示匹配结束）
                son.last = son.fail if son.fail.cnt else son.fail.last
                q.append(son)


class SolutionV3:
    def numOfStrings(self, patterns: List[str], word: str) -> int:
        ac = AhoCorasickV3()
        for pattern in patterns:
            ac.put(pattern)
        ac.build_fail()

        ord_a = ord('a')
        cur = ac.root
        ans = 0
        for ch in word:
            cur = cur.son[ord(ch) - ord_a]  # 如果没有匹配，相当于移动到 fail 的 son[ord(ch)-ord_a]
            match_node = cur
            while match_node.cnt >= 0:
                ans += match_node.cnt
                match_node.cnt = -1  # 避免重复统计
                match_node = match_node.last  # 可能匹配更短的模式串，要继续在 last 链上找
        return ans

Solution = SolutionV1
