# LT_3948_贪心_字典序最大的_MEX_数组

[Java（2 解）](<LT3948LexicographicallyMaximumMexArray.java>) · [Python（3 解）](<lt3948_lexicographically_maximum_mex_array.py>) · [C++（3 解）](<LT3948LexicographicallyMaximumMexArray.cpp>)

全局 **#1699 / 2000** · **20.88 分** · 困难 · 15_贪心 / 01_局部选择与证明

中国站 3948 · 美国站 3948 · Lexicographically Maximum MEX Array · 贪心、队列、数组、哈希表

## 题意与边界

给你一个整数数组 nums 。 

 你需要构造一个数组 result ，具体做法是重复执行以下操作，直到 nums 变为空： 

 
 选择一个整数 k ，满足 1 <= k <= len(nums) 。 
 计算 nums 的前 k 个元素的 MEX 。 
 将这个 MEX 附加到 result 。 
 从 nums 中移除前 k 个元素。 
 

 返回执行这些操作后能得到的 字典序最大 的数组 result 。 

 数组的 MEX 是指数组中不包含的 最小非负 整数。 

 如果两个数组 a 和 b 在第一个不同的下标处，数组 a 的元素大于数组 b 的对应元素，则数组 a 字典序大于 数组 b 。如果前 min(a.length, b.length) 个元素都相同，那么较长的数组是 字典序更大 的数组。

1 <= nums.length <= 10^(5) 
 0 <= nums[i] <= 10^(5)

输入 `[[0,1,0]]` → `[2,1]`

输入 `[[1,0,2]]` → `[3]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 后缀 MEX 与最早切分 | 时间 O(n)，空间 O(n) |
| Java 2 · Python 2 · C++ 2 | BFS | 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。 |
| Python 3 · C++ 3 | 逐项维护状态 | 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。 |

### 后缀 MEX 与最早切分

后缀的 MEX 是首段可达到的最大值。取首次达到这个 MEX 的前缀，为下一段留下最多的元素。时间戳将每段的标记隔离。

```python
# hash table, prefix sum, greedy
class Solution(object):
    def maximumMEX(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        ver = -1
        lookup = [ver]*len(nums)
        suffix = [0]*len(nums)
        ver += 1
        mex = 0
        for i in reversed(range(len(nums))):
            if nums[i] < len(lookup):
                lookup[nums[i]] = ver
            while mex < len(lookup) and lookup[mex] == ver:
                mex += 1
            suffix[i] = mex
        result = []
        ver += 1
        mex = 0
        j = 0
        for i in range(len(nums)):
            if not suffix[j]:
                break
            if nums[i] < len(lookup):
                lookup[nums[i]] = ver
            while mex < len(lookup) and lookup[mex] == ver:
                mex += 1
            if mex != suffix[j]:
                continue
            result.append(mex)
            ver += 1
            mex = 0
            j = i+1
        result.extend(0 for _ in range(len(nums)-j))
        return result
```

### BFS

适用场景：按照题目要求，数组会被分割成若干组，每一组的判断/处理逻辑是相同的。

核心思想：

- 外层循环负责遍历组之前的准备工作（记录开始位置），和遍历组之后的统计工作（更新答案）。
- 内层循环负责遍历组，找出这一组最远在哪结束。

这个写法的好处是，各个逻辑块分工明确，也不需要特判最后一组（易错点）。以我的经验，这个写法是所有写法中最不容易出 bug 的，推荐大家记住。

---

本题相当于把 $nums$ 分成若干段，每段计算一个 $mex$（不在段中的最小非负整数），得到一个 $mex$ 序列，要求最大化这个序列的字典序。

想一想，第一刀切在哪？

子数组 $mex$ 的性质是，子数组越长，$mex$ 越大（或者不变）。当 $mex$ 无法再增大时，切一刀是最合适的，因为剩下的元素越多，下一个 $mex$ 的值就越大。

如何快速判断 $mex$ 不会变大了？

先统计每个元素 $x$ 的所有下标，记在 $pos[x]$ 中。

对于每一组（每一段），枚举这一段的 $mex=0,1,2,\ldots$

- 如果 $nums$ 的剩余元素包含 $mex$，那么为了最大化字典序，这一段必须包含剩余元素中的最左边的 $mex$。然后继续枚举 $mex$。

### 逐项维护状态

把 $pos[x]$ 反转，就可以用列表（数组）代替队列了。

Go 语言由于删除切片的第一个元素是 $O(1)$ 的，不需要这样做。

## 三语源码与本地验证

Java 类 `LT3948LexicographicallyMaximumMexArray`，包名 `com.shinnlove.springall.algorithm.leetcode.greedy_15.choice`。题目入口 `maximumMEX`。每种语言的编号与上表一致。

`python3 run.py --id 3948 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [846 一手顺子](<LT_0846_贪心_一手顺子.md>) | 同一专题。比较「一手顺子」的哈希表 + 排序与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [1386 安排电影院座位](<LT_1386_贪心_安排电影院座位.md>) | 同一专题。比较「安排电影院座位」的哈希表 + 状态压缩与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [781 森林中的兔子](<LT_0781_贪心_森林中的兔子.md>) | 同一专题。比较「森林中的兔子」的贪心 + 哈希表与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [2561 重排水果](<LT_2561_贪心_重排水果.md>) | 同一专题。比较「重排水果」的贪心 + 构造与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [2007 从双倍数组中还原原数组](<LT_2007_贪心_从双倍数组中还原原数组.md>) | 同一专题。比较「从双倍数组中还原原数组」的排序与本题的后缀 MEX 与最早切分各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/lexicographically-maximum-mex-array/) · [美国站](https://leetcode.com/problems/lexicographically-maximum-mex-array/) · [官方正文未核实](https://leetcode.com/problems/lexicographically-maximum-mex-array/editorial/)

[C++1 / Java1 / Python1](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp) · [C++2 / C++3 / Java2 / Python2 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md)

公司样本命中 Amazon。F 频率 6.58，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。
