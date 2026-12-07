# LT_3307_动态规划_找出第_K_个字符_II

[Java（2 解）](<LT3307FindTheKThCharacterInStringGameIi.java>) · [Python（2 解）](<lt3307_find_the_k_th_character_in_string_game_ii.py>) · [C++（2 解）](<LT3307FindTheKThCharacterInStringGameIi.cpp>)

全局 **#1944 / 2000** · **18.76 分** · 困难 · 11_动态规划 / 01_线性递推

中国站 3307 · 美国站 3307 · Find the K-th Character in String Game II · 位运算、递归、数学

## 题意与边界

Alice 和 Bob 正在玩一个游戏。最初，Alice 有一个字符串 word = "a" 。 

 给定一个 正整数 k 和一个整数数组 operations ，其中 operations[i] 表示第 i 次操作的 类型 。 

 现在 Bob 将要求 Alice 按顺序执行 所有 操作： 

 
 如果 operations[i] == 0 ，将 word 的一份 副本追加 到它自身。 
 如果 operations[i] == 1 ，将 word 中的每个字符 更改 为英文字母表中的 下一个 字符来生成一个新字符串，并将其 追加 到原始的 word 。例如，对 "c" 进行操作生成 "cd" ，对 "zb" 进行操作生成 "zbac" 。 
 

 在执行所有操作后，返回 word 中第 k 个字符的值。 

 注意 ，在第二种类型的操作中，字符 'z' 可以变成 'a' 。

1 <= k <= 10^(14) 
 1 <= operations.length <= 100 
 operations[i] 可以是 0 或 1。 
 输入保证在执行所有操作后， word 至少有 k 个字符。

输入 `[5,[0,0,0]]` → `"a"`

输入 `[10,[0,1,0,1]]` → `"b"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递推 | 时间复杂度 O(log k)，空间复杂度 O(1)。 |
| Java 2 · C++ 2 | 位集合实现 | 时间 O(log k)，空间 O(1) |
| Python 2 | 状态压缩 | 时间 O(logr) = O(1)，空间 O(1) |

### 递推

$k ≤ 10^{14}$，不能再像 I 那样构造字符串。每次操作使长度翻倍，第 $k$ 个字符由若干次「是否后移一位」决定。 先找到刚超过 $k$ 的长度 $n=2^i$，再沿操作逆序回溯：若 $k$ 落在后半段，则它来自前半对应位置，并按 $operations[i-1]$ 决定是否累加 $1$，同时把 $k$ 映射回前半。 直到长度为 $1$，累加量对 $26$ 取模即得字母。回溯次数为 $O(log k)$。

```python
class Solution:
    def kthCharacter(self, k: int, operations: list[int]) -> str:
        n, i = 1, 0
        while n < k:
            n *= 2
            i += 1
        d = 0
        while n > 1:
            if k > n // 2:
                k -= n // 2
                d += operations[i - 1]
            n //= 2
            i -= 1
        return chr(d % 26 + ord("a"))
```

### 位集合实现

代码使用位集合。 完整实现位于本题的 Java 文件。返回处 `return (char) ('a' + increases % 26)` 给出了这一版最终取值的位置。

### 状态压缩

完整实现位于本题的 Python 文件。返回处 `return chr(ord('a')+result)` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT3307FindTheKThCharacterInStringGameIi`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.linear`。题目入口 `kthCharacter`。每种语言的编号与上表一致。

`python3 run.py --id 3307 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [509 斐波那契数](<LT_0509_动态规划_斐波那契数.md>) | 同一专题。比较「斐波那契数」的递推与本题的递推各自维护什么状态。 |
| [70 爬楼梯](<LT_0070_动态规划_爬楼梯.md>) | 同一专题。比较「爬楼梯」的递推与本题的递推各自维护什么状态。 |
| [338 比特位计数](<LT_0338_动态规划_比特位计数.md>) | 同一专题。比较「比特位计数」的位运算与本题的递推各自维护什么状态。 |
| [1137 第 N 个泰波那契数](<LT_1137_动态规划_第_N_个泰波那契数.md>) | 同一专题。比较「第 N 个泰波那契数」的动态规划与本题的递推各自维护什么状态。 |
| [396 旋转函数](<LT_0396_动态规划_旋转函数.md>) | 同一专题。比较「旋转函数」的题解实现与本题的递推各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/) · [美国站](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) · [中文官方正文](https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/solutions/zhao-chu-di-k-ge-zi-fu-ii-by-leetcode-so-kx1d/)

官方正文列出 方法一：迭代、方法二：数学。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md) · [C++2 / Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3307.%20Find%20the%20K-th%20Character%20in%20String%20Game%20II) · [Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-k-th-character-in-string-game-ii.cpp)

公司样本命中 Google、Amazon。F 频率 4.16，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。
