# LT_0984_贪心_不含_AAA_或_BBB_的字符串

[Java（1 解）](<LT0984StringWithoutAaaOrBbb.java>) · [Python（1 解）](<lt0984_string_without_aaa_or_bbb.py>) · [C++（1 解）](<LT0984StringWithoutAaaOrBbb.cpp>)

全局 **#1702 / 2000** · **20.76 分** · 中等 · 15_贪心 / 01_局部选择与证明

中国站 984 · 美国站 984 · String Without AAA or BBB · 贪心、字符串

## 题意与边界

给定两个整数 a 和 b ，返回 任意 字符串 s ，要求满足： 

 
 s 的长度为 a + b ，且正好包含 a 个 'a' 字母与 b 个 'b' 字母； 
 子串 'aaa' 没有出现在 s 中； 
 子串 'bbb' 没有出现在 s 中。

0 <= a, b <= 100 
 对于给定的 a 和 b ，保证存在满足要求的 s

输入 `[1,2]` → `"abb"`

输入 `[4,1]` → `"aabaa"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 构造 | 时间复杂度 O(a+b)。 |

### 贪心 + 构造

用 $a$ 个 `'a'` 与 $b$ 个 `'b'` 构造不含 `aaa`/`bbb` 的串。较多的字母应优先成对输出并夹一个较少的，以免局部堆积。 $a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。

```python
class Solution:
    def strWithout3a3b(self, a: int, b: int) -> str:
        ans = []
        while a and b:
            if a > b:
                ans.append('aab')
                a, b = a - 2, b - 1
            elif a < b:
                ans.append('bba')
                a, b = a - 1, b - 2
            else:
                ans.append('ab')
                a, b = a - 1, b - 1
        if a:
            ans.append('a' * a)
        if b:
            ans.append('b' * b)
        return ''.join(ans)
```

## 三语源码与本地验证

Java 类 `LT0984StringWithoutAaaOrBbb`，包名 `com.shinnlove.springall.algorithm.leetcode.greedy_15.choice`。题目入口 `strWithout3a3b`。每种语言的编号与上表一致。

`python3 run.py --id 984 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [678 有效的括号字符串](<LT_0678_贪心_有效的括号字符串.md>) | 同一专题。比较「有效的括号字符串」的动态规划与本题的贪心 + 构造各自维护什么状态。 |
| [763 划分字母区间](<LT_0763_贪心_划分字母区间.md>) | 同一专题。比较「划分字母区间」的贪心与本题的贪心 + 构造各自维护什么状态。 |
| [1903 字符串中的最大奇数](<LT_1903_贪心_字符串中的最大奇数.md>) | 同一专题。比较「字符串中的最大奇数」的逆序遍历与本题的贪心 + 构造各自维护什么状态。 |
| [3014 输入单词需要的最少按键次数 I](<LT_3014_贪心_输入单词需要的最少按键次数_I.md>) | 同一专题。比较「输入单词需要的最少按键次数 I」的贪心与本题的贪心 + 构造各自维护什么状态。 |
| [3228 将 1 移动到末尾的最大操作次数](<LT_3228_贪心_将_1_移动到末尾的最大操作次数.md>) | 同一专题。比较「将 1 移动到末尾的最大操作次数」的贪心与本题的贪心 + 构造各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/string-without-aaa-or-bbb/) · [美国站](https://leetcode.com/problems/string-without-aaa-or-bbb/) · [中文官方正文](https://leetcode.cn/problems/string-without-aaa-or-bbb/solutions/bu-han-aaa-huo-bbb-de-zi-fu-chuan-by-leetcode/)

官方正文列出 方法：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md)

公司样本命中 Google、Amazon。F 频率 4.16，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
