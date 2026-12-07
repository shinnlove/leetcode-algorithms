# LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计

[Java（2 解）](<LT0211DesignAddAndSearchWordsDataStructure.java>) · [Python（1 解）](<lt0211_design_add_and_search_words_data_structure.py>) · [C++（2 解）](<LT0211DesignAddAndSearchWordsDataStructure.cpp>)

全局 **#0136 / 2000** · **68.02 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 211 · 美国站 211 · Design Add and Search Words Data Structure · 深度优先搜索、设计、字典树、字符串

## 题意与边界

请你设计一个数据结构，支持 添加新单词 和 查找字符串是否与任何先前添加的字符串匹配 。 

 实现词典类 WordDictionary ： 

 
 WordDictionary() 初始化词典对象 
 void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配 
 bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回 false 。 word 中可能包含一些 '.' ，每个 . 都可以表示任何一个字母。

1 <= word.length <= 25 
 addWord 中的 word 由小写英文字母组成 
 search 中的 word 由 '.' 或小写英文字母组成 
 最多调用 10^(4) 次 addWord 和 search

输入 `[["WordDictionary","addWord","addWord","addWord","search","search","search","search"],[[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]]` → `[null,null,null,null,false,true,true,true]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | Trie 分支搜索通配符 | 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。 |
| Java 2 | 字典树 | 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。 |
| C++ 2 | param_2 = obj.search(word) | 时间复杂度：添加单词为 O(字符串长度)，查询为 O(26 ^ {字符串长度})。 空间复杂度： O(所有添加了单词的字符串长度 * 26)。 |

### Trie 分支搜索通配符

精确匹配可用哈希表，但模式中的 $.$ 可代表任一字母，按词枚举无法高效处理通配。单词由小写字母构成，适合前缀树。 添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False


class WordDictionaryV1:
    def __init__(self):
        self.trie = TrieV1()

    def addWord(self, word: str) -> None:
        node = self.trie
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        def search(word, node):
            for i in range(len(word)):
                c = word[i]
                idx = ord(c) - ord('a')
                if c != '.' and node.children[idx] is None:
                    return False
                if c == '.':
                    for child in node.children:
                        if child is not None and search(word[i + 1 :], child):
                            return True
                    return False
                node = node.children[idx]
            return node.is_end

        return search(word, self.trie)


# Your WordDictionaryV1 object will be instantiated and called as such:
# obj = WordDictionaryV1()
# obj.addWord(word)
# param_2 = obj.search(word)
```

### 字典树

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。

### param_2 = obj.search(word)

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。

## 手写时容易漏掉

- 点可以匹配任意字母，需要分支 DFS。

## 三语源码与本地验证

Java 类 `LT0211DesignAddAndSearchWordsDataStructure`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `WordDictionary`。每种语言的编号与上表一致。

`python3 run.py --id 211 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 每个前缀输出字典序最小三个候选 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) · [美国站](https://leetcode.com/problems/design-add-and-search-words-data-structure/) · [中文官方正文](https://leetcode.cn/problems/design-add-and-search-words-data-structure/solutions/tian-jia-yu-sou-suo-dan-ci-shu-ju-jie-go-n4ud/)

官方正文列出 方法一：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/211.%20Add%20and%20Search%20Word%20-%20Data%20structure%20design) · [C++2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/211.%20Design%20Add%20and%20Search%20Words%20Data%20Structure%20%E6%B7%BB%E5%8A%A0%E4%B8%8E%E6%90%9C%E7%B4%A2%E5%8D%95%E8%AF%8D%20-%20%E6%95%B0%E6%8D%AE%E7%BB%93%E6%9E%84%E8%AE%BE%E8%AE%A1.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 22.57，B 覆盖 12.45，C 官方清单 14.0，T 迁移 15.0，E 学习成本 4.0。
