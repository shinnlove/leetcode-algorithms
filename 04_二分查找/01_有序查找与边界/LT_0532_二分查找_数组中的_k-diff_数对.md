# LT_0532_二分查找_数组中的_k-diff_数对

[Java（2 解）](<LT0532KDiffPairsInAnArray.java>) · [Python（3 解）](<lt0532_k_diff_pairs_in_an_array.py>) · [C++（3 解）](<LT0532KDiffPairsInAnArray.cpp>)

全局 **#1044 / 2000** · **29.62 分** · 中等 · 04_二分查找 / 01_有序查找与边界

中国站 532 · 美国站 532 · K-diff Pairs in an Array · 数组、哈希表、双指针、二分查找、排序

## 题意与边界

给你一个整数数组 nums 和一个整数 k ，请你在数组中找出 不同的 k-diff 数对，并返回不同的 k-diff 数对 的数目。 

 k-diff 数对定义为一个整数对 (nums[i], nums[j]) ，并满足下述全部条件： 

 
 0 <= i, j < nums.length 
 i != j 
 |nums[i] - nums[j]| == k 
 

 注意 ， |val| 表示 val 的绝对值。

1 <= nums.length <= 10^(4) 
 -10^(7) <= nums[i] <= 10^(7) 
 0 <= k <= 10^(7)

输入 `[[3,1,4,1,5],2]` → `2`

输入 `[[1,2,3,4,5],1]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 哈希计数 | 时间 O(n)，空间 O(n) |
| Python 3 | 字典 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| C++ 3 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 哈希表

统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。
一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。 $k$ 固定，查找是期望常数。

由于 $k$ 是一个定值，我们可以用一个哈希表 $ans$ 记录数对的较小值，就能够确定较大的值。最后返回 $ans$ 的大小作为答案。

遍历数组 $nums$，当前遍历到的数 $x$，我们用哈希表 $vis$ 记录此前遍历到的所有数字。若 $x-k$ 在 $vis$ 中，则将 $x-k$ 添加至 $ans$；若 $x+k$ 在 $vis$ 中，则将 $x$ 添加至 $ans$。然后我们将 $x$ 添加至 $vis$。继续遍历数组 $nums$ 直至遍历结束。

最后返回 $ans$ 的大小作为答案。

```python
class Solution:
    def findPairs(self, nums: list[int], k: int) -> int:
        ans = set()
        vis = set()
        for x in nums:
            if x - k in vis:
                ans.add(x - k)
            if x + k in vis:
                ans.add(x)
            vis.add(x)
        return len(ans)
```

### 哈希计数

完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。

### 字典

遇到数组中某数的和或者差在不在数组中都是用``字典``去算啊！这个题使用字典和set就能求出有多少个差为k的了，set能保证不重复计算相同的元素。

### 排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

## 手写时容易漏掉

- 哈希表：统计满足 ／a-b／=k 的不同数对（值不同，与下标无关）。枚举所有下标对是 O(n^2)。   一边遍历一边把已见过的值放入集合：若 x-k 或 x+k 已出现，则把较小元加入答案集合，避免同一数对重复计数。 k 固定，查找是期望常数。

## 三语源码与本地验证

Java 类 `LT0532KDiffPairsInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary`。题目入口 `findPairs`。每种语言的编号与上表一致。

`python3 run.py --id 532 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2817 限制条件下元素之间的最小绝对差](<LT_2817_二分查找_限制条件下元素之间的最小绝对差.md>) | 有序集合：要求下标距离至少为 x 的两数之差的最小绝对值。若对每个 i 在 [0,i-x] 中线性扫描，复杂度偏高。有序集合保存已经落后至少 x 的元素，对 nums[i] 查询前驱与后继，即可在对数时间内得到最近点 |
| [2364 统计坏数对的数目](<../../01_数组与哈希/01_查找与计数/LT_2364_数组与哈希_统计坏数对的数目.md>) | 式子转换 + 哈希表：坏数对满足 j-i \ne nums[j]-nums[i]，即 i-nums[i] \ne j-nums[j]。 n \le 10^5，应统计互补的好对。   从左到右扫描，当前下标 i 与此前同余 i-nums[i] 的个数之差即新增坏对，再把该键加一 |
| [530 二叉搜索树的最小绝对差](<../../05_二叉树与多叉树/05_二叉搜索树/LT_0530_二叉树与多叉树_二叉搜索树的最小绝对差.md>) | 最小差只需比较中序相邻值 |
| [1498 满足条件的子序列数目](<../../02_双指针/01_相向与同向指针/LT_1498_双指针_满足条件的子序列数目.md>) | 排序后固定最小值，右边可选元素数形成二的幂 |
| [2563 统计公平数对的数目](<../../02_双指针/01_相向与同向指针/LT_2563_双指针_统计公平数对的数目.md>) | 排序 + 二分查找：统计满足 lower\le nums[i]+nums[j]\le upper 的无序对。双重循环在 n\le 10^5 时不可行。   和只与取值有关，排序不改变答案 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/k-diff-pairs-in-an-array/) · [美国站](https://leetcode.com/problems/k-diff-pairs-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/k-diff-pairs-in-an-array/solutions/shu-zu-zhong-de-k-diff-shu-dui-by-leetco-ane6/)

官方正文列出 方法一：哈希表、方法二：排序 + 双指针。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array) · [Python3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/532.%20K-diff%20Pairs%20in%20an%20Array%20%E6%95%B0%E7%BB%84%E4%B8%AD%E7%9A%84%20k-diff%20%E6%95%B0%E5%AF%B9.md) · [C++3](https://github.com/ShusenTang/LeetCode/blob/17fdd4c39a37f2466eac3e1059f6485e0397371e/solutions/532.%20K-diff%20Pairs%20in%20an%20Array.md)

公司样本命中 Google、Amazon。F 频率 10.02，B 覆盖 6.60，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
