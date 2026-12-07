# LT_3093_Trie与字典检索_最长公共后缀查询

[Java（2 解）](<LT3093LongestCommonSuffixQueries.java>) · [Python（2 解）](<lt3093_longest_common_suffix_queries.py>) · [C++（2 解）](<LT3093LongestCommonSuffixQueries.cpp>)

全局 **#1604 / 2000** · **21.57 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 3093 · 美国站 3093 · Longest Common Suffix Queries · 字典树、数组、字符串

## 题意与边界

给你两个字符串数组 wordsContainer 和 wordsQuery 。 

 对于每个 wordsQuery[i] ，你需要从 wordsContainer 中找到一个与 wordsQuery[i] 有 最长公共后缀 的字符串。如果 wordsContainer 中有两个或者更多字符串有最长公共后缀，那么答案为长度 最短 的。如果有超过两个字符串有 相同 最短长度，那么答案为它们在 wordsContainer 中出现 更早 的一个。 

 请你返回一个整数数组 ans ，其中 ans[i] 是 wordsContainer 中与 wordsQuery[i] 有 最长公共后缀 字符串的下标。

1 <= wordsContainer.length, wordsQuery.length <= 10^(4) 
 1 <= wordsContainer[i].length <= 5 * 10^(3) 
 1 <= wordsQuery[i].length <= 5 * 10^(3) 
 wordsContainer[i] 只包含小写英文字母。 
 wordsQuery[i] 只包含小写英文字母。 
 wordsContainer[i].length 的和至多为 5 * 10^(5) 。 
 wordsQuery[i].length 的和至多为 5 * 10^(5) 。

输入 `[["abcd","bcd","xbcd"],["cd","bcd","xyz"]]` → `[1,1,1]`

输入 `[["abcdefgh","poiuygh","ghghgh"],["gh","acbfgh","acbfegh"]]` → `[2,0,2]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树 | 时间复杂度 O(L_1／\Sigma／ + L_2)，空间复杂度 O(L_1／\Sigma／)。其中 L_1 和 L_2 分别是 wordsContainer 和 wordsQuery 的字符串长度之和；而 \Sigma 是字符集大小，本题中 \Sigma = 26。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间复杂度：O(L_1／\Sigma／ + L_2)，其中 L_1 是 wordsContainer 中的所有字符串的长度之和，L_2 是 wordsQuery 中的所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L_1／\Sigma／)。返回值不计入。 |

### 字典树

对每个询问串，在容器中找最长公共后缀，并列时取更短串，再并列取更小下标。总长约 $10^4 × 5 × 10^3$，两两比较后缀不可行。 公共后缀是反转后的公共前缀，适合字典树。每个结点维护该后缀下最优的（最短长度、最小下标）。 倒序插入容器串并沿途更新最优，询问时倒序尽量走深，无法再走则返回当前结点的下标。

```python
class TrieV1:
    __slots__ = ("children", "length", "idx")

    def __init__(self):
        self.children = [None] * 26
        self.length = inf
        self.idx = inf

    def insert(self, w: str, i: int):
        node = self
        if node.length > len(w):
            node.length = len(w)
            node.idx = i
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            if node.length > len(w):
                node.length = len(w)
                node.idx = i

    def query(self, w: str) -> int:
        node = self
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                break
            node = node.children[idx]
        return node.idx


class Solution:
    def stringIndices(
        self, wordsContainer: list[str], wordsQuery: list[str]
    ) -> list[int]:
        trie = TrieV1()
        for i, w in enumerate(wordsContainer):
            trie.insert(w, i)
        return [trie.query(w) for w in wordsQuery]
```

### 逐项维护状态

前置题目：208. 实现 Trie (前缀树)，我的题解。

把每个字符串都反转（或者从右到左遍历），本题就变成前缀问题了：

- 在 $wordsContainer$ 中，找到与 $q = wordsQuery[i]$ 有最长公共前缀的所有字符串。在这些字符串中，找到长度最短的。长度相同时，下标小的更优。

最长公共前缀用字典树解决。此外，有着相同前缀的字符串，都在同一棵子树中。为了 $O(1)$ 找到子树中的最短字符串，我们可以在子树的根节点处，保存子树中的最短字符串长度 $minLen$ 及其下标。在插入字符串 $s$ 的过程中，用 $s$ 的长度，更新路径上每个节点的 $minLen$ 的最小值。

## 三语源码与本地验证

Java 类 `LT3093LongestCommonSuffixQueries`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `stringIndices`。每种语言的编号与上表一致。

`python3 run.py --id 3093 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [14 最长公共前缀](<../../17_字符串专项/03_解析与编码/LT_0014_字符串专项_最长公共前缀.md>) | 题面列出的相似题。对照「最长公共前缀」的字符比较，观察输入条件与返回值的变化。 |
| [3043 最长公共前缀的长度](<../../01_数组与哈希/01_查找与计数/LT_3043_数组与哈希_最长公共前缀的长度.md>) | 题面列出的相似题。对照「最长公共前缀的长度」的哈希表，观察输入条件与返回值的变化。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树各自维护什么状态。 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 同一专题。比较「给字符串添加加粗标签」的前缀树 + 区间合并与本题的字典树各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/longest-common-suffix-queries/) · [美国站](https://leetcode.com/problems/longest-common-suffix-queries/) · [中文官方正文](https://leetcode.cn/problems/longest-common-suffix-queries/solutions/zui-chang-gong-gong-hou-zhui-cha-xun-by-vdo0f/)

官方正文列出 方法一：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md)

公司样本命中 Google、Amazon。F 频率 6.97，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。
