# LT_0187_滑动窗口_重复的DNA序列

[Java（3 解）](<LT0187RepeatedDNASequences.java>) · [Python（3 解）](<lt0187_repeated_dna_sequences.py>) · [C++（3 解）](<LT0187RepeatedDNASequences.cpp>)

全局 **#0445 / 2000** · **43.50 分** · 中等 · 03_滑动窗口 / 01_变长窗口

中国站 187 · 美国站 187 · Repeated DNA Sequences · 位运算、哈希表、字符串、滑动窗口、哈希函数、滚动哈希、Boyer–Moore 算法、扩展 KMP

## 题意与边界

DNA序列 由一系列核苷酸组成，缩写为<meta charset="UTF-8" /> 'A' , 'C' , 'G' 和<meta charset="UTF-8" /> 'T' .。 

 
 例如，<meta charset="UTF-8" /> "ACGAATTCCG" 是一个 DNA序列 。 
 

 在研究 DNA 时，识别 DNA 中的重复序列非常有用。 

 给定一个表示 DNA序列 的字符串 s ，返回所有在 DNA 分子中出现不止一次的 长度为 10 的序列(子字符串)。你可以按 任意顺序 返回答案。

0 <= s.length <= 10^(5) 
 s[i] == 'A' 、 'C' 、 'G' or 'T'

输入 `["AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"]` → `["AAAAACCCCC","CCCCCAAAAA"]`

输入 `["AAAAAAAAAAAAA"]` → `["AAAAAAAAAA"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | 时间复杂度 O(10n)，空间复杂度 O(10n)。其中 n 是字符串 s 的长度。 |
| Java 2 · Python 2 · C++ 2 | 哈希集合 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | Rabin-Karp Algorithm (Double Hashing) | 时间: O(n) 空间: O(n) |

### 哈希表

长度为 $10$ 且出现至少两次的子串。 $n≤ 10^5$，枚举全部子串再两两比较不可行。滑过每个 $s[i..i+9]$，哈希表计数，第二次出现时写入答案，之后不再重复加入。

我们定义一个哈希表 $cnt$，用于存储所有长度为 $10$ 的子字符串出现的次数。

遍历字符串 $s$ 的所有长度为 $10$ 的子字符串，对于当前子字符串 $t$，我们更新其在哈希表中对应的计数。如果 $t$ 的计数为 $2$，我们就将它加入答案。

遍历结束后，返回答案数组即可。

```python
class Solution:
    def findRepeatedDnaSequences(self, s: str) -> list[str]:
        cnt = Counter()
        ans = []
        for i in range(len(s) - 10 + 1):
            t = s[i : i + 10]
            cnt[t] += 1
            if cnt[t] == 2:
                ans.append(t)
        return ans
```

### 哈希集合

We need to find all 10-letter sequences that appear more than once. A hash set naturally tracks what we have seen before. As we slide a window of length 10 across the string with index `l`, we check if the current substring `cur` was already encountered. If so, it is a repeated sequence. Using two sets (one for `seen` sequences and one for `res` results) avoids adding duplicates to our answer.

### Rabin-Karp Algorithm (Double Hashing)

Storing full 10-character strings as keys can be memory intensive. The Rabin-Karp algorithm computes a rolling hash for each window, allowing us to represent each sequence as a number instead. Double hashing (using two different hash bases) minimizes collision probability, making numeric comparisons reliable. As the window slides with index `i`, we efficiently update the hashes `hash1` and `hash2` by removing the contribution of the outgoing character and adding the incoming one.

## 手写时容易漏掉

- 固定 10 字符窗口，记录重复编码。

## 三语源码与本地验证

Java 类 `LT0187RepeatedDNASequences`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `findRepeatedDnaSequences`。每种语言的编号与上表一致。

`python3 run.py --id 187 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [30 串联所有单词的子串](<LT_0030_滑动窗口_串联所有单词的子串.md>) | 按单词长度分组扫描，按词统计频次而非按字符 |
| [1423 可获得的最大点数](<LT_1423_滑动窗口_可获得的最大点数.md>) | 取两端转为留下长度 n-k 的最小中间窗口 |
| [930 和相同的二元子数组](<LT_0930_滑动窗口_和相同的二元子数组.md>) | 二元数组可用窗口计数，也可前缀频次 |
| [159 至多包含两个不同字符的最长子串](<LT_0159_滑动窗口_至多包含两个不同字符的最长子串.md>) | 把水果改成字符，仍是至多两种 |
| [2461 长度为 K 子数组中的最大和](<../02_定长窗口/LT_2461_滑动窗口_长度为_K_子数组中的最大和.md>) | 固定 k 且元素互异，同时维护和与计数 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/repeated-dna-sequences/) · [美国站](https://leetcode.com/problems/repeated-dna-sequences/) · [中文官方正文](https://leetcode.cn/problems/repeated-dna-sequences/solutions/zhong-fu-de-dnaxu-lie-by-leetcode-soluti-z8zn/)

官方正文列出 方法一：哈希表、方法二：哈希表 + 滑动窗口 + 位运算。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0187.Repeated%20DNA%20Sequences/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md)

公司样本命中 Google、Amazon、Meta。F 频率 20.60，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
