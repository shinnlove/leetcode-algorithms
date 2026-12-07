# LT_0767_堆与TopK_重构字符串

[Java（3 解）](<LT0767ReorganizeString.java>) · [Python（3 解）](<lt0767_reorganize_string.py>) · [C++（3 解）](<LT0767ReorganizeString.cpp>)

全局 **#0371 / 2000** · **47.32 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 767 · 美国站 767 · Reorganize String · 贪心、哈希表、字符串、计数、排序、堆（优先队列）

## 题意与边界

给定一个字符串 s ，检查是否能重新排布其中的字母，使得任意两个相邻字符不相同。 

 返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。

1 <= s.length <= 500 
 s 只包含小写字母

输入 `["aab"]` → `"aba"`

输入 `["aaab"]` → `""`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | Java 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。 ／ Python 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。 ／ C++ 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。 |
| Java 2 · Python 2 · C++ 2 | 贪心 + 哈希表 + 优先队列（大根堆） | 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。 |
| Java 3 · Python 3 · C++ 3 | Frequency Count | 时间: O(n) 空间: |

### 哈希表

重排使相邻字符不同。若某字符超过 $⌈ n/2⌉$ 次则不可能。长度有限，先判断再隔位填充。
出现最多的字符先放在偶数下标，放满后从下标 $1$ 继续。这样最高频字符被尽量隔开。
按频次从大到小写入答案数组，越界则改到奇数位。

利用哈希表 cnt 统计字符串 s 中每个字符出现的次数。

若最大的出现次数 mx 大于 `(n + 1) / 2`，说明一定会存在两个相同字符相邻，直接返回 ''。

否则，按字符出现频率从大到小遍历，依次间隔 1 个位置填充字符。若位置大于等于 n，则重置为 1 继续填充。

Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。

```python
class Solution:
    def reorganizeString(self, s: str) -> str:
        n = len(s)
        cnt = Counter(s)
        mx = max(cnt.values())
        if mx > (n + 1) // 2:
            return ''
        i = 0
        ans = [None] * n
        for k, v in cnt.most_common():
            while v:
                ans[i] = k
                v -= 1
                i += 2
                if i >= n:
                    i = 1
        return ''.join(ans)
```

### 贪心 + 哈希表 + 优先队列（大根堆）

隔位填充依赖「最多隔一个」这一特解。写成与「间隔 $k$」相同的堆+冷却队列，可复用到 $k=2$。
每次取当前剩余最多的字符，用过后进入长度为 $k$ 的队列，出队后再回堆。拼不出全长则失败。

先用哈希表 `cnt` 统计每个字母出现的次数，然后构建一个大根堆 `pq`，其中每个元素是一个 `(v, c)` 的元组，其中 `c` 是字母，`v` 是字母出现的次数。

重排字符串时，我们每次从堆顶弹出一个元素 `(v, c)`，将 `c` 添加到结果字符串中，并将 `(v-1, c)` 放入队列 `q` 中。当队列 `q` 的长度达到 $k$ （本题中 $k$ 为 2）及以上时，弹出队首元素，若此时 `v` 大于 0，则将队首元素放入堆中。循环，直至堆为空。

最后判断结果字符串的长度，若与 `s` 长度相等，则返回结果字符串，否则返回空串。

相似题目：

- 358. K 距离间隔重排字符串
- 1054. 距离相等的条形码

Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。

### Frequency Count

To avoid adjacent duplicates, we should always place the most frequent remaining character, then the second most frequent. This greedy approach works because alternating between the two most common characters maximizes our ability to separate identical characters. If any character appears more than `(n + 1) / 2`, reorganization is impossible.

## 手写时容易漏掉

- 当前最高频字符不能与上一个相同，用堆或隔位填充。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT0767ReorganizeString`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `reorganizeString`。每种语言的编号与上表一致。

`python3 run.py --id 767 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [1405 最长快乐字符串](<LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |
| [632 最小区间](<../02_多路归并与调度/LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/reorganize-string/) · [美国站](https://leetcode.com/problems/reorganize-string/) · [中文官方正文](https://leetcode.cn/problems/reorganize-string/solutions/zhong-gou-zi-fu-chuan-by-leetcode-solution/)

官方正文列出 方法一：基于最大堆的贪心、方法二：基于计数的贪心。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md) · [C++3 / Java3 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md)

公司样本命中 Google、Amazon、Meta。F 频率 21.42，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
