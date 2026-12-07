# LT_0358_堆与TopK_K_距离间隔重排字符串

[Java（3 解）](<LT0358RearrangeStringKDistanceApart.java>) · [Python（3 解）](<lt0358_rearrange_string_k_distance_apart.py>) · [C++（3 解）](<LT0358RearrangeStringKDistanceApart.cpp>)

全局 **#1356 / 2000** · **24.31 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 358 · 美国站 358 · Rearrange String k Distance Apart · 贪心、哈希表、字符串、计数、排序、堆（优先队列）

## 题意与边界

给你一个非空的字符串 s 和一个整数 k ，你要将这个字符串 s 中的字母进行重新排列，使得重排后的字符串中相同字母的位置间隔距离 至少 为 k 。如果无法做到，请返回一个空字符串 "" 。

1 <= s.length <= 3 * 10^(5) 
 s 仅由小写英文字母组成 
 0 <= k <= s.length

输入 `["aabbcc",3]` → `"abcabc"`

输入 `["aaabc",3]` → `""`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 哈希表 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。 |
| Java 2 · Python 2 · C++ 2 | 贪心 | 时间: O(N) 空间: O(K) |
| Java 3 · Python 3 · C++ 3 | 哈希计数 | 时间 O(26n) = O(n)，空间 O(26) = O(1) |

### 贪心 + 哈希表 + 优先队列（大根堆）

重排使相同字母间距至少为 $k$。若间隔不够则无解。应优先消耗频次高的字母，并用冷却队列保证间距。 大根堆按剩余次数取字母，写入后再放入长度为 $k$ 的冷却队列；队满则把仍有剩余的字母压回堆。若堆空而字符串未写完，说明冷却无法排开，返回空串。

```python
class Solution:
    def rearrangeString(self, s: str, k: int) -> str:
        cnt = Counter(s)
        pq = [(-v, c) for c, v in cnt.items()]
        heapify(pq)
        q = deque()
        ans = []
        while pq:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            v, c = heappop(pq)
            ans.append(c)
            q.append((v + 1, c))
            if len(q) >= k:
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                e = q.popleft()
                if e[0]:
                    heappush(pq, e)
        return "" if len(ans) < len(s) else "".join(ans)
```

### 贪心

Instead of simulating character placement one by one, we can think of the problem in terms of segments. If the maximum frequency of any character is `maxFreq`, we need at least `maxFreq` segments. Characters with the highest frequency must appear in every segment, while those with lower frequencies can be distributed across fewer segments.

The idea is to first place all high-frequency characters (those appearing `maxFreq` or `maxFreq - 1` times) into their respective segments, ensuring they are spaced apart.

### 哈希计数

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT0358RearrangeStringKDistanceApart`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `rearrangeString`。每种语言的编号与上表一致。

`python3 run.py --id 358 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [621 任务调度器](<../02_多路归并与调度/LT_0621_堆与TopK_任务调度器.md>) | 题面列出的相似题。对照「任务调度器」的贪心 + 构造，观察输入条件与返回值的变化。 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 题面列出的相似题。对照「重构字符串」的哈希表，观察输入条件与返回值的变化。 |
| [2182 构造限制重复的字符串](<../../15_贪心/01_局部选择与证明/LT_2182_贪心_构造限制重复的字符串.md>) | 题面列出的相似题。对照「构造限制重复的字符串」的贪心，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/rearrange-string-k-distance-apart/) · [美国站](https://leetcode.com/problems/rearrange-string-k-distance-apart/) · [官方正文未核实](https://leetcode.com/problems/rearrange-string-k-distance-apart/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md) · [C++3 / Java3 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart)

公司样本命中 Google、Amazon。F 频率 6.71，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。
