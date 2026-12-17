# LeetCode 535 · TinyURL 的加密与解密 / Encode and Decode TinyURL · Medium
# 配套笔记  ../LT_0535_数据结构设计_TinyURL_的加密与解密.md
# 手算样例 1（参数列表 → 参考结果）  ["https://leetcode.com/problems/design-tinyurl"] → "https://leetcode.com/problems/design-tinyurl"
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #618
# https://leetcode.cn/problems/encode-and-decode-tinyurl/
# 哈希表、List
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0535.Encode%20and%20Decode%20TinyURL/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/encode-and-decode-tinyurl.md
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
# 需要可逆的短链：编码后能解码回原 URL。哈希到固定短串可能碰撞，也要处理冲突表。 本题不要求短码不可预测，递增整数即可。哈希表保存 `id -> 长链`，短链是域名加上该 id；解码时取最后一段当键。编码、解码都是常数时间。
# 哈希索引在正常散列下每次查找、插入期望 O(1) 次桶访问，字符串读写另计字符数。存储随已编码 URL 的总长度增长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0535.Encode%20and%20Decode%20TinyURL/README.md
class CodecV1:
    def __init__(self):
        self.m = defaultdict()
        self.idx = 0
        self.domain = 'https://tinyurl.com/'

    def encode(self, longUrl: str) -> str:
        """Encodes a URL to a shortened URL."""
        # 样例 1 中的一步  self.idx=0 → self.idx=1。
        self.idx += 1
        self.m[str(self.idx)] = longUrl
        return f'{self.domain}{self.idx}'

    def decode(self, shortUrl: str) -> str:
        """Decodes a shortened URL to its original URL."""
        idx = shortUrl.split('/')[-1]
        return self.m[idx]


# Your CodecV1 object will be instantiated and called as such:
# codec = CodecV1()
# codec.decode(codec.encode(url))

# 解法 2 · List
# The simplest way to create a URL shortener is to assign each long URL a unique integer ID based on its position in a list. The short URL is just the base URL plus this index. When decoding, we extract the index from the short URL and retrieve the original URL from the list. This approach is straightforward but the short URL length grows with the number of stored URLs.
# 时间: O(1) for encode() and decode(). 空间: O(n * m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/encode-and-decode-tinyurl.md
class SolutionV2:

    def __init__(self):
        self.urls = []

    def encode(self, longUrl: str) -> str:
        self.urls.append(longUrl)
        return 'http://tinyurl.com/' + str(len(self.urls) - 1)

    def decode(self, shortUrl: str) -> str:
        return self.urls[int(shortUrl.split('/')[-1])]

Solution = CodecV1
