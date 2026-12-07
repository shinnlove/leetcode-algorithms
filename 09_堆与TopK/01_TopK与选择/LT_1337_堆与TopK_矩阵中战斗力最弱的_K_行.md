# LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行

[Java（3 解）](<LT1337TheKWeakestRowsInAMatrix.java>) · [Python（3 解）](<lt1337_the_k_weakest_rows_in_a_matrix.py>) · [C++（3 解）](<LT1337TheKWeakestRowsInAMatrix.cpp>)

全局 **#0694 / 2000** · **35.83 分** · 简单 · 09_堆与TopK / 01_TopK与选择

中国站 1337 · 美国站 1337 · The K Weakest Rows in a Matrix · 数组、二分查找、矩阵、排序、堆（优先队列）

## 题意与边界

给你一个大小为 m * n 的矩阵 mat ，矩阵由若干军人和平民组成，分别用 1 和 0 表示。 

 请你返回矩阵中战斗力最弱的 k 行的索引，按从最弱到最强排序。 

 如果第 i 行的军人数量少于第 j 行，或者两行军人数量相同但 i 小于 j ，那么我们认为第 i 行的战斗力比第 j 行弱。 

 军人 总是 排在一行中的靠前位置，也就是说 1 总是出现在 0 之前。

m == mat.length 
 n == mat[i].length 
 2 <= n, m <= 100 
 1 <= k <= m 
 matrix[i][j] 不是 0 就是 1

输入 `[[[1,1,0,0,0],[1,1,1,1,0],[1,0,0,0,0],[1,1,0,0,0],[1,1,1,1,1]],3]` → `[2,0,3]`

输入 `[[[1,0,0,0],[1,1,1,1],[1,0,0,0],[1,0,0,0]],2]` → `[0,2]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 按行强度排序 | m 行、每行 n 列。二分定位每行边界并给 m 行排序，时间 O(m log(n+1)+m log(m+1))，辅助 O(m)。 |
| Java 2 · Python 2 · C++ 2 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Java 3 | 二分查找 | 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 3 · C++ 3 | 哈希集合 | 时间 O(m * n)，空间 O(k) |

### 按行强度排序

行按军人数量升序、行号升序取前 $k$ 行。每行 $1$ 在左、 $0$ 在右，军人个数等于首次 $0$ 的位置。将行反转后二分 $0$ 的右界，得到军人数量；再按该数量对行号排序，截取前 $k$ 个。

```python
class Solution:
    def kWeakestRows(self, mat: list[list[int]], k: int) -> list[int]:
        m, n = len(mat), len(mat[0])
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        ans = [n - bisect_right(row[::-1], 0) for row in mat]
        idx = list(range(m))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        idx.sort(key=lambda i: ans[i])
        return idx[:k]
```

### 排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### 二分查找

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。

### 哈希集合

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 手写时容易漏掉

- 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个。

## 三语源码与本地验证

Java 类 `LT1337TheKWeakestRowsInAMatrix`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kWeakestRows`。每种语言的编号与上表一致。

`python3 run.py --id 1337 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 排序：要和最大且保持相对顺序。等价于选出值最大的 k 个下标，再按原下标排序。 n \le 1000，对下标按值排序即可。   取排序后的最后 k 个下标，再按位置升序读出元素 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 同属「堆与TopK_TopK与选择比较」，对照题的主解为哈希表 + 排序。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/) · [美国站](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) · [中文官方正文](https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/solutions/fang-zhen-zhong-zhan-dou-li-zui-ruo-de-k-xing-by-l/)

官方正文列出 方法一：二分查找 + 堆、方法二：二分查找 + 快速选择。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1337.%20The%20K%20Weakest%20Rows%20in%20a%20Matrix) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1337_the_k_weakest_rows_in_a_matrix/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-k-weakest-rows-in-a-matrix.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 8.93，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。
