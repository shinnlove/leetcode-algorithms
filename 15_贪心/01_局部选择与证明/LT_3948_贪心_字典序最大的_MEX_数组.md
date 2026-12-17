# LT_3948_贪心_字典序最大的_MEX_数组

[Java（2 解）](<java/LT3948LexicographicallyMaximumMexArray.java>) · [Python（3 解）](<python/lt3948_lexicographically_maximum_mex_array.py>) · [C++（3 解）](<cpp/LT3948LexicographicallyMaximumMexArray.cpp>)

全局 **#1699 / 2000** · **20.88 分** · 困难 · 15_贪心 / 01_局部选择与证明

中国站 3948 · 美国站 3948 · Lexicographically Maximum MEX Array · 贪心、队列、数组、哈希表

[中国站](https://leetcode.cn/problems/lexicographically-maximum-mex-array/) · [美国站](https://leetcode.com/problems/lexicographically-maximum-mex-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [0,1,0]` | `[2,1]` |
| 2 | `nums = [1,0,2]` | `[3]` |

时间戳将每段的标记隔离。

## 03 · 先想一个直接做法

后缀的 MEX 是首段可达到的最大值。

## 04 · 找到瓶颈

取首次达到这个 MEX 的前缀，为下一段留下最多的元素。

## 05 · 推导算法

<details>
<summary>查看推导 · 后缀 MEX 与最早切分</summary>

后缀的 MEX 是首段可达到的最大值。取首次达到这个 MEX 的前缀，为下一段留下最多的元素。时间戳将每段的标记隔离。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [0,1,0]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `lookup = [ver] * len(nums)` | `ver=-1, nums=[0,1,0]` | `lookup=[-1,-1,-1]` |
| 判断 `nums[i] < len(lookup)` | `nums[2]=0, i=2, lookup=[-1,-1,-1]` | `True` |
| `suffix[i] = mex` | `i=2, mex=1` | `suffix[2]=1` |
| `ver += 1` | `ver=0` | `ver=1` |
| `mex += 1` | `mex=0` | `mex=1` |
| `result.append(mex)` | `mex=2, result=[]` | `result=[2]` |
| `result.extend((0 for _ in range(len(nums) - j)))` | `nums=[0,1,0], j=3, result=[2,1]` | `result=[2,1]` |
| 返回 `result` | `nums=[0,1,0], result=[2,1]` | `[2,1]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

一个前缀的 MEX 能超过整个剩余数组的 MEX 吗？若多个前缀同样好，怎样给下一轮留下更多选择？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **后缀 MEX 与最早切分**。

时间戳将每段的标记隔离。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. nums、i、n 如何比较？注意等号归哪一侧
2. 为 seen 选择合适的初值
3. 用 suffix、start 选取正确的下标并计算本轮的值
4. local、n、seen 满足什么边界关系才继续循环？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] maximumMEX(int[] nums){
        int n=nums.length;int[] suffix=new int[n],seen=new int[n+1],out=new int[n];int mex=0;
        for(int i=n-1;i>=0;i--){if(/* TODO 1 · nums、i、n 如何比较？注意等号归哪一侧 */) seen[nums[i]]=1;while(mex<=n && seen[mex]==1)mex++;suffix[i]=mex;}
        /* TODO 2 · 为 seen 选择合适的初值 */;int k=0;
        for(int start=0;start<n;){int goal=/* TODO 3 · 用 suffix、start 选取正确的下标并计算本轮的值 */,j=start,local=0;
            do{int v=nums[j++];if(v<=n)seen[v]=start;while(/* TODO 4 · local、n、seen 满足什么边界关系才继续循环？ */)local++;}while(local<goal);
            out[k++]=/* TODO 5 · 确定此处要保留的值，留意后续读写顺序 */;start=j;
        }
        return /* TODO 6 · 用 out、k 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 后缀 MEX 与最早切分</summary>

```java
class Solution {
    public int[] maximumMEX(int[] nums){
        int n=nums.length;int[] suffix=new int[n],seen=new int[n+1],out=new int[n];int mex=0;
        for(int i=n-1;i>=0;i--){if(nums[i]<=n) seen[nums[i]]=1;while(mex<=n && seen[mex]==1)mex++;suffix[i]=mex;}
        Arrays.fill(seen,-1);int k=0;
        for(int start=0;start<n;){int goal=suffix[start],j=start,local=0;
            do{int v=nums[j++];if(v<=n)seen[v]=start;while(local<=n&&seen[local]==start)local++;}while(local<goal);
            out[k++]=goal;start=j;
        }
        return Arrays.copyOf(out,k);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3948LexicographicallyMaximumMexArray`，包名 `com.shinnlove.springall.algorithm.leetcode.greedy_15.choice`。题目入口 `maximumMEX`。各语言的实现编号见第 11 节。

`python3 run.py --id 3948 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 3948 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `i + 1` 改为 `i`，漏掉了一次偏移。本地样例 1 的参数为 `[[0,1,0]]`，修改后得到 `[2,0,0]`，参考结果为 `[2,1]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 后缀 MEX 与最早切分 | 时间 O(n)，空间 O(n) |
| Java 2 · Python 2 · C++ 2 | BFS | 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。 |
| Python 3 · C++ 3 | 逐项维护状态 | 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。 |

## 12 · 解法与取舍

先对照 **后缀 MEX 与最早切分** 与 **BFS**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>后缀 MEX 与最早切分 · 补充实现</summary>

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

</details>

<details>
<summary>BFS</summary>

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

</details>

<details>
<summary>逐项维护状态</summary>

把 $pos[x]$ 反转，就可以用列表（数组）代替队列了。

Go 语言由于删除切片的第一个元素是 $O(1)$ 的，不需要这样做。

</details>

## 13 · 面试追问

**如果找不到交换证明，还有哪些办法检查这个规则？**

<details>
<summary>展开参考思路</summary>

可以比较每一步后能到达的最远位置或剩余资源，证明当前策略始终不落后。小规模穷举对拍能找反例，但不能替代证明。

</details>

## 14 · 英文回答

> I’ll walk through one step of `maximumMEX` using the Python version. With `nums[2]=0, i=2, lookup=[-1,-1,-1]`, the condition `nums[i] < len(lookup)` evaluates to `True`.

> I test the local rule against small counterexamples, then look for an exchange argument or a bound that proves each decision is safe.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [846 一手顺子](<LT_0846_贪心_一手顺子.md>) | 同一专题。比较「一手顺子」的哈希表 + 排序与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [1386 安排电影院座位](<LT_1386_贪心_安排电影院座位.md>) | 同一专题。比较「安排电影院座位」的哈希表 + 状态压缩与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [781 森林中的兔子](<LT_0781_贪心_森林中的兔子.md>) | 同一专题。比较「森林中的兔子」的贪心 + 哈希表与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [2561 重排水果](<LT_2561_贪心_重排水果.md>) | 同一专题。比较「重排水果」的贪心 + 构造与本题的后缀 MEX 与最早切分各自维护什么状态。 |
| [2007 从双倍数组中还原原数组](<LT_2007_贪心_从双倍数组中还原原数组.md>) | 同一专题。比较「从双倍数组中还原原数组」的排序与本题的后缀 MEX 与最早切分各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/lexicographically-maximum-mex-array/) · [美国站](https://leetcode.com/problems/lexicographically-maximum-mex-array/) · [官方正文未核实](https://leetcode.com/problems/lexicographically-maximum-mex-array/editorial/)

[C++1 / Java1 / Python1](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp) · [C++2 / C++3 / Java2 / Python2 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md)

公司样本命中 Amazon。F 频率 6.58，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>
