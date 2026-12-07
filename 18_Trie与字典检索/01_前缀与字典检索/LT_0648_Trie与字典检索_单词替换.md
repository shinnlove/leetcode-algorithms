# LT_0648_Trie与字典检索_单词替换

[Java（3 解）](<LT0648ReplaceWords.java>) · [Python（3 解）](<lt0648_replace_words.py>) · [C++（3 解）](<LT0648ReplaceWords.cpp>)

全局 **#1227 / 2000** · **25.85 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 648 · 美国站 648 · Replace Words · 字典树、数组、哈希表、字符串

## 题意与边界

在英语中，我们有一个叫做 词根 (root) 的概念，可以词根 后面 添加其他一些词组成另一个较长的单词——我们称这个词为 衍生词 ( derivative )。例如，词根 help ，跟随着 继承 词 "ful" ，可以形成新的单词 "helpful" 。 

 现在，给定一个由许多 词根 组成的词典 dictionary 和一个用空格分隔单词形成的句子 sentence 。你需要将句子中的所有 衍生词 用 词根 替换掉。如果 衍生词 有许多可以形成它的 词根 ，则用 最短 的 词根 替换它。 

 你需要输出替换之后的句子。

1 <= dictionary.length <= 1000 
 1 <= dictionary[i].length <= 100 
 dictionary[i] 仅由小写字母组成。 
 1 <= sentence.length <= 10^(6) 
 sentence 仅由小写字母和空格组成。 
 sentence 中单词的总量在范围 [1, 1000] 内。 
 sentence 中每个单词的长度在范围 [1, 1000] 内。 
 sentence 中单词之间由一个空格隔开。 
 sentence 没有前导或尾随空格。

输入 `[["cat","bat","rat"],"the cattle was rattled by the battery"]` → `"the cat was rat by the bat"`

输入 `[["a","b","c"],"aadsfasf absbs bbab cadsfafs"]` → `"a a b c"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 | 时间复杂度 O(n／w／ + L)，空间复杂度 O(n／w／)。其中 n 和 ／w／ 分别是词典中词根的数量和平均长度，而 L 是句子中单词的总长度。 |
| Java 2 · Python 2 · C++ 2 | 字典树 | 词根总长度 D，句中词总长 S。Trie 版期望 O(D+S) 时间、O(D) 辅助，答案占 O(S)；若为每词枚举全部前缀并切片，需另计复制。 |
| Java 3 | 字典树、排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 3 | set | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| C++ 3 | 字典 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 前缀树

句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 $O(\sum|dict||word|)$。
词根插入字典树，沿单词往下走，第一次碰到 $is\_end$ 即最短词根。所有词共享前缀比较。

我们可以使用前缀树来存储词典中的所有词根。定义前缀树节点类 $Trie$，其中包含一个长度为 $26$ 的数组 $children$ 来存储子节点，以及一个布尔变量 $is\_end$ 来标记是否为一个完整的词根。

对于每个词根，我们将其插入前缀树中。对于句子中的每个单词，我们在前缀树中搜索其最短的词根，如果找到了，则替换该单词，否则保持不变。

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w: str) -> None:
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, w: str) -> str:
        node = self
        for i, c in enumerate(w, 1):
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                return w
            node = node.children[idx]
            if node.is_end:
                return w[:i]
        return w


class Solution:
    def replaceWords(self, dictionary: list[str], sentence: str) -> str:
        trie = TrieV1()
        for w in dictionary:
            trie.insert(w)
        return " ".join(trie.search(w) for w in sentence.split())
```

### 字典树

完整实现位于本题的 Python 文件。返回处 `return ' '.join([self.search(word) for word in words])` 给出了这一版最终取值的位置。

### 字典树、排序

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### set

看了下给出的Note，发现并没有特别长，普通的方法应该就能搞定，不会超时。

下面的方法叫做Prefix Hash，对于python而言就是用了set的意思。

### 字典

用数组保存dict中，每个小写字符开头的单词。然后对给出的句子进行遍历每个单词，判断这个单词能不能用更短的前缀替换。题目中要求用尽可能短的单词进行替换，所以需要排序，让短的单词在前面。

## 手写时容易漏掉

- 前缀树：句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 O(\sum／dict／／word／)。   词根插入字典树，沿单词往下走，第一次碰到 is\_end 即最短词根。所有词共享前缀比较。

## 三语源码与本地验证

Java 类 `LT0648ReplaceWords`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `replaceWords`。每种语言的编号与上表一致。

`python3 run.py --id 648 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 前缀树 + 区间合并：从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为前缀树 + DFS。 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为题解实现。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/replace-words/) · [美国站](https://leetcode.com/problems/replace-words/) · [中文官方正文](https://leetcode.cn/problems/replace-words/solutions/dan-ci-ti-huan-by-leetcode-solution-pl6v/)

官方正文列出 方法一：哈希集合、方法二：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0648.Replace%20Words/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/648.%20Replace%20Words) · [Java3](https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/23-trie/0648-replace-words-2/src/Solution.java) · [C++3 / Python3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/648.%20Replace%20Words%20%E5%8D%95%E8%AF%8D%E6%9B%BF%E6%8D%A2.md)

公司样本命中 Google、TikTok。F 频率 4.00，B 覆盖 5.85，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
