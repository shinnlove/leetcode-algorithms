# LT_0527_Trie与字典检索_单词缩写

[Java（3 解）](<LT0527WordAbbreviation.java>) · [Python（3 解）](<lt0527_word_abbreviation.py>) · [C++（3 解）](<LT0527WordAbbreviation.cpp>)

全局 **#1806 / 2000** · **20.11 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 527 · 美国站 527 · Word Abbreviation · 贪心、字典树、数组、字符串、排序

## 题意与边界

给你一个字符串数组 words ，该数组由 互不相同 的若干字符串组成，请你找出并返回每个单词的 最小缩写 。 

 生成缩写的规则如下 ： 

 
 初始缩写由起始字母+省略字母的数量+结尾字母组成。 
 若存在冲突，亦即多于一个单词有同样的缩写，则使用更长的前缀代替首字母，直到从单词到缩写的映射唯一。换而言之，最终的缩写必须只能映射到一个单词。 
 若缩写并不比原单词更短，则保留原样。

1 <= words.length <= 400 
 2 <= words[i].length <= 400 
 words[i] 由小写英文字母组成 
 words 中的所有字符串 互不相同

输入 `[["like","god","internal","me","internet","interval","intension","face","intrusion"]]` → `["l2e","god","internal","me","i6t","interval","inte4n","f2e","intr4n"]`

输入 `[["aa","aaa"]]` → `["aa","aaa"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 分组字典树 | 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有单词的长度和。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 | 时间 O((\Sigma ／words[i]／)^2)，空间 O(\Sigma ／words[i]／) |
| Java 3 · Python 3 · C++ 3 | Group + Least Common Prefix | 时间 O(\Sigma ／words[i]／log\Sigma ／words[i]／)，空间 O(\Sigma ／words[i]／) |

### 分组字典树

缩写形如「首字母 + 中间长度 + 尾字母」，冲突时要加长前缀直到唯一。对每对单词比较前缀在 $n ≤ 400$ 时尚可，但要反复求最长公共前缀。 只有长度与尾字母都相同的单词才会缩写冲突，故按 $(|w|, w[-1])$ 分组。组内插入字典树并在节点上计数；查询时走到计数为 $1$ 的深度就是可区分前缀长度。短于「缩写所能节省」时退回原词。

```python
class TrieV1:
    __slots__ = ["children", "cnt"]

    def __init__(self):
        self.children = [None] * 26
        self.cnt = 0

    def insert(self, w: str):
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if not node.children[idx]:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            node.cnt += 1

    def search(self, w: str) -> int:
        node = self
        cnt = 0
        for c in w:
            cnt += 1
            idx = ord(c) - ord("a")
            node = node.children[idx]
            if node.cnt == 1:
                return cnt
        return len(w)


class Solution:
    def wordsAbbreviation(self, words: list[str]) -> list[str]:
        tries = {}
        for w in words:
            m = len(w)
            if (m, w[-1]) not in tries:
                tries[(m, w[-1])] = TrieV1()
            tries[(m, w[-1])].insert(w)
        ans = []
        for w in words:
            cnt = tries[(len(w), w[-1])].search(w)
            ans.append(
                w if cnt + 2 >= len(w) else w[:cnt] + str(len(w) - cnt - 1) + w[-1]
            )
        return ans
```

### 枚举所有候选

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### Group + Least Common Prefix

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT0527WordAbbreviation`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `wordsAbbreviation`。每种语言的编号与上表一致。

`python3 run.py --id 527 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [408 有效单词缩写](<../../02_双指针/01_相向与同向指针/LT_0408_双指针_有效单词缩写.md>) | 题面列出的相似题。对照「有效单词缩写」的模拟，观察输入条件与返回值的变化。 |
| [411 最短独占单词缩写](<../../10_回溯/03_构造枚举与剪枝/LT_0411_回溯_最短独占单词缩写.md>) | 题面列出的相似题。对照「最短独占单词缩写」的位运算，观察输入条件与返回值的变化。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的分组字典树各自维护什么状态。 |
| [472 连接词](<LT_0472_Trie与字典检索_连接词.md>) | 同一专题。比较「连接词」的前缀树 + DFS与本题的分组字典树各自维护什么状态。 |
| [1948 删除系统中的重复文件夹](<LT_1948_Trie与字典检索_删除系统中的重复文件夹.md>) | 同一专题。比较「删除系统中的重复文件夹」的字典树 + DFS与本题的分组字典树各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/word-abbreviation/) · [美国站](https://leetcode.com/problems/word-abbreviation/) · [官方正文未核实](https://leetcode.com/problems/word-abbreviation/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0527.Word%20Abbreviation/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/527.%20Word%20Abbreviation)

公司样本命中 Google、Amazon。F 频率 5.51，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。
