# LT_0692_堆与TopK_前K个高频单词

[Java（3 解）](<LT0692TopKFrequentWords.java>) · [Python（3 解）](<lt0692_top_k_frequent_words.py>) · [C++（3 解）](<LT0692TopKFrequentWords.cpp>)

全局 **#0383 / 2000** · **46.78 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 692 · 美国站 692 · Top K Frequent Words · 字典树、数组、哈希表、字符串、桶排序、计数、排序、堆（优先队列）

## 题意与边界

给定一个单词列表 words 和一个整数 k ，返回前 k 个出现次数最多的单词。 

 返回的答案应该按单词出现频率由高到低排序。如果不同的单词有相同出现频率， 按字典顺序 排序。

输入 `[["i","love","leetcode","i","love","coding"],2]` → `["i","love"]`

输入 `[["the","day","is","sunny","the","the","the","sunny","is","is"],4]` → `["the","is","sunny","day"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 排序 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为单词的个数。 |
| Java 2 · Python 2 · C++ 2 | 桶排序 | 时间 O(n)，空间 O(n) |
| Java 3 | 哈希表 | n 次单词输入形成 U 个唯一词。堆或排序最多 O(n+U log U) 次哈希/比较，词长成本另计；索引 O(U)。 |
| Python 3 · C++ 3 | 桶排序 Solution | 时间 O(n + klogk) ~ O(n + nlogn)，空间 O(n) |

### 哈希表 + 排序

要频率最高的 $k$ 个词，频率相同按字典序。堆可以 $O(n log k)$，词数不大时全排序更直接。
计数后按 $(-\text{次数}, \text{单词})$ 排序，取前 $k$ 个键。

我们可以用一个哈希表 $cnt$ 记录每一个单词出现的次数，然后对哈希表中的键值对按照值进行排序，如果值相同，按照键进行排序。

最后取出前 $k$ 个键即可。

```python
class Solution:
    def topKFrequent(self, words: list[str], k: int) -> list[str]:
        cnt = Counter(words)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sorted(cnt, key=lambda x: (-cnt[x], x))[:k]
```

### 桶排序

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### 哈希表

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### 桶排序 Solution

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

## 手写时容易漏掉

- 频率相同时按字典序，比较器规则要相反匹配堆顶。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT0692TopKFrequentWords`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `topKFrequent`。每种语言的编号与上表一致。

`python3 run.py --id 692 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响 |
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 数据流持续到来，固定大小 K 的堆 |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/top-k-frequent-words/) · [美国站](https://leetcode.com/problems/top-k-frequent-words/) · [中文官方正文](https://leetcode.cn/problems/top-k-frequent-words/solutions/qian-kge-gao-pin-dan-ci-by-leetcode-solu-3qk0/)

官方正文列出 方法一：哈希表 + 排序、方法二：优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0692_top_k_frequent_words/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/top-k-frequent-words.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 20.88，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
