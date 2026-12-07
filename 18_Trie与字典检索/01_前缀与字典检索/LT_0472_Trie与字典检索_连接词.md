# LT_0472_Trie与字典检索_连接词

[Java（3 解）](<LT0472ConcatenatedWords.java>) · [Python（3 解）](<lt0472_concatenated_words.py>) · [C++（3 解）](<LT0472ConcatenatedWords.cpp>)

全局 **#1470 / 2000** · **22.66 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 472 · 美国站 472 · Concatenated Words · 深度优先搜索、字典树、数组、字符串、动态规划、排序

## 题意与边界

给你一个 不含重复 单词的字符串数组 words ，请你找出并返回 words 中的所有 连接词 。 

 连接词 定义为：一个完全由给定数组中的至少两个较短单词（不一定是不同的两个单词）组成的字符串。

1 <= words.length <= 10^(4) 
 1 <= words[i].length <= 30 
 words[i] 仅由小写英文字母组成。 
 words 中的所有字符串都是 唯一 的。 
 1 <= sum(words[i].length) <= 10^(5)

输入 `[["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]]` → `["catsdogcats","dogcatsdog","ratcatdogcat"]`

输入 `[["cat","dog","catdog"]]` → `["catdog"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 + DFS | N 个词总长 L，最长 W。Trie+记忆化对每词最多 O(W²) 次字符转移，合计 O(LW)；若未缓存分割位置，最坏需枚举 O(2^W) 种切分。Trie O(L)，递归/缓存 O(W)。 |
| Java 2 · Python 2 · C++ 2 | 递归 | 时间: O(n * m ^ 4) 空间: O(n * m) |
| Java 3 · Python 3 · C++ 3 | 动态规划 (自顶向下) | 时间: O(n * m ^ 3) 空间: O(n * m) |

### 前缀树 + DFS

连接词由至少两个更短的词典单词拼成。对每个词枚举分割点并查集合， $n$ 与长度都会偏大。 按长度排序后，短词先入前缀树。当前词在树上 DFS：走到单词结尾就对后缀递归；整词能切完则是连接词，否则把自己插入树中。 连接词不再插入，因为更长的词总可以拆到更短的原子词。空串是递归成功的出口。

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def findAllConcatenatedWordsInADict(self, words: list[str]) -> list[str]:
        def dfs(w):
            if not w:
                return True
            node = trie
            for i, c in enumerate(w):
                idx = ord(c) - ord('a')
                if node.children[idx] is None:
                    return False
                node = node.children[idx]
                if node.is_end and dfs(w[i + 1 :]):
                    return True
            return False

        trie = TrieV1()
        ans = []
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        words.sort(key=lambda x: len(x))
        for w in words:
            if dfs(w):
                ans.append(w)
            else:
                trie.insert(w)
        return ans
```

### 递归

For each word, we check if it can be split into parts where each part exists in the word set. We try every possible prefix; if a prefix is in the set, we recursively check if the remaining suffix can also be decomposed (or is itself in the set).

### 动态规划 (自顶向下)

The recursive approach has overlapping subproblems since the same suffix may be checked multiple times. By memoizing results for each suffix, we avoid recomputing whether a substring can be decomposed.

## 三语源码与本地验证

Java 类 `LT0472ConcatenatedWords`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findAllConcatenatedWordsInADict`。每种语言的编号与上表一致。

`python3 run.py --id 472 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [140 单词拆分 II](<../../11_动态规划/03_子序列与字符串/LT_0140_动态规划_单词拆分_II.md>) | 题面列出的相似题。对照「单词拆分 II」的回溯，观察输入条件与返回值的变化。 |
| [1948 删除系统中的重复文件夹](<LT_1948_Trie与字典检索_删除系统中的重复文件夹.md>) | 同一专题。比较「删除系统中的重复文件夹」的字典树 + DFS与本题的前缀树 + DFS各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的前缀树 + DFS各自维护什么状态。 |
| [527 单词缩写](<LT_0527_Trie与字典检索_单词缩写.md>) | 同一专题。比较「单词缩写」的分组字典树与本题的前缀树 + DFS各自维护什么状态。 |
| [2977 转换字符串的最小成本 II](<LT_2977_Trie与字典检索_转换字符串的最小成本_II.md>) | 同一专题。比较「转换字符串的最小成本 II」的字典树 + Floyd 算法 + 记忆化搜索与本题的前缀树 + DFS各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/concatenated-words/) · [美国站](https://leetcode.com/problems/concatenated-words/) · [中文官方正文](https://leetcode.cn/problems/concatenated-words/solutions/lian-jie-ci-by-leetcode-solution-mj4d/)

官方正文列出 方法一：字典树 + 记忆化搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md)

公司样本命中 Amazon。F 频率 8.36，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。
