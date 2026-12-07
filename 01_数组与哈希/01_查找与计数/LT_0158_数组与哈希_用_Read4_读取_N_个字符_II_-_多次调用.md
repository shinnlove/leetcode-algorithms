# LT_0158_数组与哈希_用_Read4_读取_N_个字符_II_-_多次调用

[Java（1 解）](<LT0158ReadNCharactersGivenRead4IiCallMultipleTimes.java>) · [Python（1 解）](<lt0158_read_n_characters_given_read4_ii_call_multiple_times.py>) · [C++（1 解）](<LT0158ReadNCharactersGivenRead4IiCallMultipleTimes.cpp>)

全局 **#1366 / 2000** · **24.10 分** · 困难 · 01_数组与哈希 / 01_查找与计数

中国站 158 · 美国站 158 · Read N Characters Given read4 II - Call Multiple Times · 数组、交互、模拟

## 题意与边界

给你一个文件<meta charset="UTF-8" /> file ，并且该文件只能通过给定的 read4 方法来读取，请实现一个方法使其能够使 read 读取 n 个字符。 注意：你的 read 方法可能会被调用多次。 

 read4 的定义： 

 read4 API 从文件中读取 4 个连续的字符 ，然后将这些字符写入缓冲区数组 buf4 。 

 返回值是读取的实际字符数。 

 请注意， read4() 有其自己的文件指针，类似于 C 中的 FILE * fp 。 

 
 参数类型: char[] buf4
 返回类型: int

注意: buf4[] 是目标缓存区不是源缓存区，read4 的返回结果将会复制到 buf4[] 当中。
 

 下列是一些使用 read4 的例子： 

 

 
 File file("abcde"); // 文件名为 "abcde"， 初始文件指针 (fp) 指向 'a' 
char[] buf4 = new char[4]; // 创建一个缓存区使其能容纳足够的字符
read4(buf4); // read4 返回 4。现在 buf4 = "abcd"，fp 指向 'e'
read4(buf4); // read4 返回 1。现在 buf4 = "e"，fp 指向文件末尾
read4(buf4); // read4 返回 0。现在 buf4 = ""，fp 指向文件末尾 

 

 read 方法： 

 通过使用 read4 方法，实现 read 方法。该方法可以从文件中读取 n 个字符并将其存储到缓存数组 buf 中。您 不能 直接操作 file 。 

 返回值为实际读取的字符。 

 read 的定义： 

 
 参数类型: char[] buf, int n
 返回类型: int

注意: buf[] 是目标缓存区不是源缓存区，你需要将结果写入 buf[] 中。
 

 注意： 


<meta charset="UTF-8" /> 

 
 1 <= file.length <= 500 
 file 由英语字母和数字组成 
 1 <= queries.length <= 10 
 1 <= queries[i] <= 500

输入 `["abc",[1,2,1]]` → `[1,2,0]`

输入 `["abc",[4,1]]` → `[3,0]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 读 n 个字符的调用耗时 O(n+1)，跨调用缓存最多 4 个字符，O(1) 辅助空间。 |

### 模拟

与上一题不同， $read$ 会被多次调用，上次 $read4$ 多读的字符不能丢。把 $4$ 格缓冲以及已用下标、实际长度做成实例状态：缓冲耗尽再调用 $read4$，否则先消费残留。多次调用之间文件指针只前进一次。

```python
class Solution:
    def __init__(self):
        self.buf4 = [None] * 4
        self.i = self.size = 0

    def read(self, buf: list[str], n: int) -> int:
        j = 0
        while j < n:
            if self.i == self.size:
                self.size = read4(self.buf4)
                self.i = 0
                if self.size == 0:
                    break
            while j < n and self.i < self.size:
                buf[j] = self.buf4[self.i]
                self.i += 1
                j += 1
        return j
```

## 三语源码与本地验证

Java 类 `LT0158ReadNCharactersGivenRead4IiCallMultipleTimes`，包名 `com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup`。题目入口 `read`。每种语言的编号与上表一致。

`python3 run.py --id 158 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [157 用 Read4 读取 N 个字符](<LT_0157_数组与哈希_用_Read4_读取_N_个字符.md>) | 题面列出的相似题。对照「用 Read4 读取 N 个字符」的模拟，观察输入条件与返回值的变化。 |
| [1929 数组串联](<LT_1929_数组与哈希_数组串联.md>) | 同一专题。比较「数组串联」的模拟与本题的模拟各自维护什么状态。 |
| [2352 相等行列对](<LT_2352_数组与哈希_相等行列对.md>) | 同一专题。比较「相等行列对」的模拟与本题的模拟各自维护什么状态。 |
| [1920 基于排列构建数组](<LT_1920_数组与哈希_基于排列构建数组.md>) | 同一专题。比较「基于排列构建数组」的模拟与本题的模拟各自维护什么状态。 |
| [2365 任务调度器 II](<LT_2365_数组与哈希_任务调度器_II.md>) | 同一专题。比较「任务调度器 II」的哈希表 + 模拟与本题的模拟各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/read-n-characters-given-read4-ii-call-multiple-times/) · [美国站](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/) · [官方正文未核实](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md)

公司样本命中 Google、Meta。F 频率 9.50，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。
