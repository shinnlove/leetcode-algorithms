# LeetCode 1236 · 网络爬虫 / Web Crawler · Medium
# 配套笔记  ../LT_1236_字符串专项_网络爬虫.md
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1135
# https://leetcode.cn/problems/web-crawler/
# 题解实现、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1236.Web%20Crawler/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1236.%20Web%20Crawler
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

# 解法 1 · DFS与哈希集合
# 以 dfs(url) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 只能访问与起点同主机的 URL，页面数不超过 $1000$。从起点沿 $getUrls$ 展开是图遍历，同一 URL 不应重复抓取。 用集合记录已访问；DFS 进入未见过的地址后，只对主机名相同的出边继续。主机名取自 $http://$ 之后到下一斜杠的一段。集合去重，主机判断限制搜索范围。
# 可达页面数 V，链接 E。爬取接口 V 次，哈希维护已访问集合，期望 O(V+E) 次页面或边访问，空间 O(V+E)，URL 字符处理另计。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1236.Web%20Crawler/README.md


class SolutionV1:
    def crawl(self, startUrl: str, htmlParser: 'HtmlParser') -> list[str]:
        def host(url):
            # 样例 1 中的一步  url="http://news.yahoo.com" → url="news.yahoo.com"。
            url = url[7:]
            return url.split('/')[0]

        def dfs(url):
            if url in ans:
                return
            ans.add(url)
            for next in htmlParser.getUrls(url):
                if host(url) == host(next):
                    dfs(next)

        ans = set()
        dfs(startUrl)
        return list(ans)

# 解法 2 · BFS
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1236.%20Web%20Crawler

class SolutionV2:
  def crawl(self, startUrl: str, htmlParser: 'HtmlParser') -> list[str]:
    q = collections.deque([startUrl])
    seen = {startUrl}
    hostname = startUrl.split('/')[2]

    while q:
      currUrl = q.popleft()
      for url in htmlParser.getUrls(currUrl):
        if url in seen:
          continue
        if hostname in url:
          q.append(url)
          seen.add(url)

    return seen

Solution = SolutionV1



# 解法 3 · 哈希集合
# 时间 O(／V／ + ／E／)，辅助 O(／V／)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/web-crawler.cpp
# Time:  O(|V| + |E|)
# Space: O(|V|)

# """
# This is HtmlParserV3's API interface.
# You should not implement it, or speculate about its implementation
# """
class HtmlParserV3(object):
   def getUrls(self, url):
       """
       :type url: str
       :rtype List[str]
       """
       pass


class SolutionV3(object):
    def crawl(self, startUrl, htmlParser):
        """
        :type startUrl: str
        :type htmlParser: HtmlParserV3
        :rtype: List[str]
        """
        SCHEME = "http://"
        def hostname(url):
            pos = url.find('/', len(SCHEME))
            if pos == -1:
                return url
            return url[:pos]

        result = [startUrl]
        lookup = set(result)
        for from_url in result:
            name = hostname(from_url)
            for to_url in htmlParser.getUrls(from_url):
                if to_url not in lookup and name == hostname(to_url):
                    result.append(to_url)
                    lookup.add(to_url)
        return result
