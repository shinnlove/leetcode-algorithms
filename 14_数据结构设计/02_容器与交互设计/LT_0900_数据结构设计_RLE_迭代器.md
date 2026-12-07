# LT_0900_数据结构设计_RLE_迭代器

[Java（1 解）](<LT0900RleIterator.java>) · [Python（1 解）](<lt0900_rle_iterator.py>) · [C++（1 解）](<LT0900RleIterator.cpp>)

全局 **#1821 / 2000** · **19.91 分** · 中等 · 14_数据结构设计 / 02_容器与交互设计

中国站 900 · 美国站 900 · RLE Iterator · 设计、数组、计数、迭代器

## 题意与边界

我们可以使用游程编码(即 RLE )来编码一个整数序列。在偶数长度 encoding ( 从 0 开始 )的游程编码数组中，对于所有偶数 i ， encoding[i] 告诉我们非负整数 encoding[i + 1] 在序列中重复的次数。 

 
 例如，序列 arr = [8,8,8,5,5] 可以被编码为 encoding =[3,8,2,5] 。 encoding =[3,8,0,9,2,5] 和 encoding =[2,8,1,8,2,5] 也是 arr 有效的 RLE 。 
 

 给定一个游程长度的编码数组，设计一个迭代器来遍历它。 

 实现 RLEIterator 类: 

 
 RLEIterator(int[] encoded) 用编码后的数组初始化对象。 
 int next(int n) 以这种方式耗尽后 n 个元素并返回最后一个耗尽的元素。如果没有剩余的元素要耗尽，则返回 -1 。

2 <= encoding.length <= 1000 
 encoding.length 为偶 
 0 <= encoding[i] <= 10^(9) 
 1 <= n <= 10^(9) 
 每个测试用例调用 next 不高于 1000 次

输入 `[["RLEIterator","next","next","next","next"],[[[3,8,0,9,2,5]],[2],[1],[1],[2]]]` → `[null,8,8,5,-1]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 维护两个指针 | 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 是游程编码的长度，而 q 是调用 `next(n)` 的次数。 |

### 维护两个指针

游程次数可达 $10^9$，若将编码展开成完整序列，空间无法承受；每次 `next` 的 $n$ 同样可达 $10^9$，按元素逐个消耗也不现实。 因此必须直接在压缩表示上消耗。当前游程剩余量为 $encoding[i]-j$，若小于待消耗的 $n$，则整段跳过并把 $i$ 前进 $2$；否则只在本段内推进 $j$。两个指针只向前移动，全部查询合计线性扫描一遍编码。

```python
class RLEIteratorV1:
    def __init__(self, encoding: list[int]):
        self.encoding = encoding
        self.i = 0
        self.j = 0

    def next(self, n: int) -> int:
        while self.i < len(self.encoding):
            if self.encoding[self.i] - self.j < n:
                n -= self.encoding[self.i] - self.j
                self.i += 2
                self.j = 0
            else:
                self.j += n
                return self.encoding[self.i + 1]
        return -1


# Your RLEIteratorV1 object will be instantiated and called as such:
# obj = RLEIteratorV1(encoding)
# param_1 = obj.next(n)
```

## 三语源码与本地验证

Java 类 `LT0900RleIterator`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `RLEIterator`。每种语言的编号与上表一致。

`python3 run.py --id 900 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2013 检测正方形](<LT_2013_数据结构设计_检测正方形.md>) | 同一专题。比较「检测正方形」的哈希表与本题的维护两个指针各自维护什么状态。 |
| [281 锯齿迭代器](<LT_0281_数据结构设计_锯齿迭代器.md>) | 同一专题。比较「锯齿迭代器」的Two-Pointers与本题的维护两个指针各自维护什么状态。 |
| [604 迭代压缩字符串](<LT_0604_数据结构设计_迭代压缩字符串.md>) | 同一专题。比较「迭代压缩字符串」的解析存储与本题的维护两个指针各自维护什么状态。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的维护两个指针各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的维护两个指针各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/rle-iterator/) · [美国站](https://leetcode.com/problems/rle-iterator/) · [中文官方正文](https://leetcode.cn/problems/rle-iterator/solutions/rle-die-dai-qi-by-leetcode/)

官方正文列出 方法一：维护下一个元素的位置和删除次数。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md)

公司样本命中 Google。F 频率 6.61，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 4。
