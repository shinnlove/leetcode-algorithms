# LT_0616_Trie与字典检索_给字符串添加加粗标签

[Java（3 解）](<LT0616AddBoldTagInString.java>) · [Python（3 解）](<lt0616_add_bold_tag_in_string.py>) · [C++（3 解）](<LT0616AddBoldTagInString.cpp>)

全局 **#0975 / 2000** · **30.62 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 616 · 美国站 616 · Add Bold Tag in String · 字典树、数组、哈希表、字符串、字符串匹配、AC 自动机

## 题意与边界

给定字符串 s 和字符串数组 words 。 

 对于 s 内部的子字符串，若其存在于 words 数组中， 则通过添加闭合的粗体标签<meta charset="UTF-8" /> <b> 和 </b> 进行加粗标记。 

 
 如果两个这样的子字符串重叠，你应该仅使用一对闭合的粗体标签将它们包围起来。 
 如果被粗体标签包围的两个子字符串是连续的，你应该将它们合并。 
 

 返回添加加粗标签后的字符串 s 。

1 <= s.length <= 1000 
 0 <= words.length <= 100 
 1 <= words[i].length <= 1000 
 s 和 words[i] 由英文字母和数字组成 
 words 中的所有值 互不相同

输入 `["abcxyz123",["abc","123"]]` → `"<b>abc</b>xyz<b>123</b>"`

输入 `["aaabbb",["aa","b"]]` → `"<b>aaabbb</b>"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 + 区间合并 | 文本长n、词典总长S、最长词长L、命中区间数M：时间O(S+nL+M)，空间O(128S+M+n)，包含Trie定长孩子数组和输出；128为固定字符集。 |
| Java 2 · Python 2 · C++ 2 | Mark Bold Characters | 时间: O(m · (n^2 · k - n · k^2)) 空间: O(n) |
| Java 3 | 散列表实现 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 3 | 散列表实现 | 时间 O(n * d * l), l is the average string length，空间 O(n) |
| C++ 3 | 遍历 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 前缀树 + 区间合并

从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。

相似题目：

- 1065. 字符串的索引对
- 758. 字符串中的加粗单词

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 128
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c)
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def addBoldTag(self, s: str, words: list[str]) -> str:
        trie = TrieV1()
        for w in words:
            trie.insert(w)
        n = len(s)
        pairs = []
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(s[j])
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                if node.is_end:
                    pairs.append([i, j])
        if not pairs:
            return s
        st, ed = pairs[0]
        t = []
        for a, b in pairs[1:]:
            if ed + 1 < a:
                t.append([st, ed])
                st, ed = a, b
            else:
                ed = max(ed, b)
        t.append([st, ed])

        ans = []
        i = j = 0
        while i < n:
            if j == len(t):
                ans.append(s[i:])
                break
            st, ed = t[j]
            if i < st:
                ans.append(s[i:st])
            ans.append('<b>')
            ans.append(s[st : ed + 1])
            ans.append('</b>')
            j += 1
            i = ed + 1

        return ''.join(ans)
```

### Mark Bold Characters

The key insight is that we need to track which characters should be bold, not which substrings. If we find all occurrences of each word in the string and mark every character position that falls within any match, we can then merge overlapping or adjacent bold regions naturally.

We use a boolean array where each index corresponds to a character in the string. For every word, we find all its occurrences and mark the corresponding positions as bold.

### 散列表实现

代码使用散列表。与首解相比，省去字符排序键、字符编码表、递归调用。 完整实现位于本题的 Java 文件。返回处 `return stringBuilder.toString()` 给出了这一版最终取值的位置。

### 散列表实现

代码使用散列表。与首解相比，省去递归调用。 完整实现位于本题的 Python 文件。返回处 `return "".join(result)` 给出了这一版最终取值的位置。

### 遍历

这个题和758. Bold Words in String题是一模一样的题目。

先使用一个数组isBold保存S中的每个字符是否应该加粗，判断的方式暴力解决即可，即查找每个子串是否在words中出现过。

是否增加标签`<b>`的方法是当前字符需要加粗，但是其前面的字符不用加粗，或者当前字符是第一个字符。
是否增加标签`</b>`的方法是当前字符需要加粗，但是其后面的字符不用加粗，或者当前字符是最后一个字符。

C++代码如下：

## 手写时容易漏掉

- 前缀树 + 区间合并：从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。

## 三语源码与本地验证

Java 类 `LT0616AddBoldTagInString`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `addBoldTag`。每种语言的编号与上表一致。

`python3 run.py --id 616 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [56 合并区间](<../../12_区间与扫描线/01_合并插入与交集/LT_0056_区间与扫描线_合并区间.md>) | 合并有交集的区间，维护当前最远右端 |
| [648 单词替换](<LT_0648_Trie与字典检索_单词替换.md>) | 前缀树：句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 O(\sum∣dict∣∣word∣)。   词根插入字典树，沿单词往下走，第一次碰到 is\_end 即最短词根。所有词共享前缀比较 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为按字符建 Trie 节点。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为前缀树 + DFS。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/add-bold-tag-in-string/) · [美国站](https://leetcode.com/problems/add-bold-tag-in-string/) · [官方正文未核实](https://leetcode.com/problems/add-bold-tag-in-string/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_616.java) · [Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/add-bold-tag-in-string.cpp) · [C++3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/616.%20Add%20Bold%20Tag%20in%20String%20%E7%BB%99%E5%AD%97%E7%AC%A6%E4%B8%B2%E6%B7%BB%E5%8A%A0%E5%8A%A0%E7%B2%97%E6%A0%87%E7%AD%BE.md)

公司样本命中 Google、Meta、TikTok。F 频率 11.47，B 覆盖 9.15，C 官方清单 0.0，T 迁移 6.0，E 学习成本 4.0。
