# LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行

[Java（3 解）](<java/LT1337TheKWeakestRowsInAMatrix.java>) · [Python（3 解）](<python/lt1337_the_k_weakest_rows_in_a_matrix.py>) · [C++（3 解）](<cpp/LT1337TheKWeakestRowsInAMatrix.cpp>)

全局 **#0694 / 2000** · **35.83 分** · 简单 · 09_堆与TopK / 01_TopK与选择

中国站 1337 · 美国站 1337 · The K Weakest Rows in a Matrix · 数组、二分查找、矩阵、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/) · [美国站](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个大小为 m * n 的矩阵 mat ，矩阵由若干军人和平民组成，分别用 1 和 0 表示。

请你返回矩阵中战斗力最弱的 k 行的索引，按从最弱到最强排序。

如果第 i 行的军人数量少于第 j 行，或者两行军人数量相同但 i 小于 j ，那么我们认为第 i 行的战斗力比第 j 行弱。

军人 总是 排在一行中的靠前位置，也就是说 1 总是出现在 0 之前。

m == mat.length
n == mat[i].length
2 <= n, m <= 100
1 <= k <= m
matrix[i][j] 不是 0 就是 1

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `mat = [[1,1,0,0,0],[1,1,1,1,0],[1,0,0,0,0],[1,1,0,0,0],[1,1,1,1,1]], k = 3` | `[2,0,3]` |
| 2 | `mat = [[1,0,0,0],[1,1,1,1],[1,0,0,0],[1,0,0,0]], k = 2` | `[0,2]` |

将行反转后二分 $0$ 的右界，得到军人数量；再按该数量对行号排序，截取前 $k$ 个。

## 03 · 先想一个直接做法

行按军人数量升序、行号升序取前 $k$ 行。

## 04 · 找到瓶颈

每行 $1$ 在左、 $0$ 在右，军人个数等于首次 $0$ 的位置。

## 05 · 推导算法

<details>
<summary>查看推导 · 按行强度排序</summary>

行按军人数量升序、行号升序取前 $k$ 行。每行 $1$ 在左、 $0$ 在右，军人个数等于首次 $0$ 的位置。将行反转后二分 $0$ 的右界，得到军人数量；再按该数量对行号排序，截取前 $k$ 个。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 idx 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
2. 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `mat = [[1,1,0,0,0],[1,1,1,1,0],[1,0,0,0,0],[1,1,0,0,0],[1,1,1,1,1]], k = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `m, n = (len(mat), len(mat[0]))` | `mat[0]=[1,1,0,0,0]` | `m=5, n=5` |
| `ans = [n - bisect_right(row[::-1], 0) for row in mat]` | `n=5` | `ans=[2,4,1,2,5]` |
| `idx = list(range(m))` | `m=5` | `idx=[0,1,2,3,4]` |
| `idx.sort(key=lambda i: ans[i])` | `idx=[0,1,2,3,4]` | `idx=[2,0,3,1,4]` |
| 返回 `idx[:k]` | `k=3, idx=[2,0,3,1,4]` | `[2,0,3]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **按行强度排序**。

样例 1 中，观察本行执行后 idx 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 idx 写入本轮所需的元素，考虑 i
2. left、right 满足什么边界关系才继续循环？
3. row、mid 满足什么条件才执行下面的操作？
4. 用 mid 推导 left 的取值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int[] res = new int[m];
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            /* TODO 1 · 向 idx 写入本轮所需的元素，考虑 i */;
            int[] row = mat[i];
            int left = 0, right = n;
            while (/* TODO 2 · left、right 满足什么边界关系才继续循环？ */) {
                int mid = (left + right) >> 1;
                if (/* TODO 3 · row、mid 满足什么条件才执行下面的操作？ */) {
                    right = mid;
                } else {
                    left = /* TODO 4 · 用 mid 推导 left 的取值 */;
                }
            }
            res[i] = left;
        }

        /* TODO 5 · 将 res、a 排成后续扫描需要的顺序 */;
        int[] ans = new int[k];
        for (int i = 0; i < k; ++i) {
            ans[i] = /* TODO 6 · 用 idx、i 推导 ans[i] 的取值 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 按行强度排序</summary>

```java
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int[] res = new int[m];
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            idx.add(i);
            int[] row = mat[i];
            int left = 0, right = n;
            while (left < right) {
                int mid = (left + right) >> 1;
                if (row[mid] == 0) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            res[i] = left;
        }

        idx.sort(Comparator.comparingInt(a -> res[a]));
        int[] ans = new int[k];
        for (int i = 0; i < k; ++i) {
            ans[i] = idx.get(i);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1337TheKWeakestRowsInAMatrix`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kWeakestRows`。各语言的实现编号见第 11 节。

`python3 run.py --id 1337 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1337 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个。

**改错一处会怎样？** 在 Python 解法 1 中，把 `bisect_right(row[::-1], 0)` 改为 `bisect_left(row[::-1], 0)`，相等项落在了插入点的另一侧。本地样例 2 的参数为 `[[[1,0,0,0],[1,1,1,1],[1,0,0,0],[1,0,0,0]],2]`，修改后得到 `[0,1]`，参考结果为 `[0,2]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 按行强度排序 | m 行、每行 n 列。二分定位每行边界并给 m 行排序，时间 O(m log(n+1)+m log(m+1))，辅助 O(m)。 |
| Java 2 · Python 2 · C++ 2 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Java 3 | 二分查找 | 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 3 · C++ 3 | 哈希集合 | 时间 O(m * n)，空间 O(k) |

## 12 · 解法与取舍

先对照 **按行强度排序** 与 **排序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>按行强度排序 · 补充实现</summary>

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

</details>

<details>
<summary>排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

<details>
<summary>二分查找</summary>

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。

</details>

<details>
<summary>哈希集合</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「347 前 K 个高频元素」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

频率排序的 TopK

</details>

## 14 · 英文回答

> I’ll walk through one step of `kWeakestRows` using the Python version. With `k=3, idx=[2,0,3,1,4]`, the expression `idx[:k]` returns `[2,0,3]`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 排序：要和最大且保持相对顺序。等价于选出值最大的 k 个下标，再按原下标排序。 n \le 1000，对下标按值排序即可。   取排序后的最后 k 个下标，再按位置升序读出元素 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 同属「堆与TopK_TopK与选择比较」，对照题的主解为哈希表 + 排序。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/) · [美国站](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) · [中文官方正文](https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/solutions/fang-zhen-zhong-zhan-dou-li-zui-ruo-de-k-xing-by-l/)

官方正文列出 方法一：二分查找 + 堆、方法二：二分查找 + 快速选择。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1337.%20The%20K%20Weakest%20Rows%20in%20a%20Matrix) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1337_the_k_weakest_rows_in_a_matrix/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-k-weakest-rows-in-a-matrix.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 8.93，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>
