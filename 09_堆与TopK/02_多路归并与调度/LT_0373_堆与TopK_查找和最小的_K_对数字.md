# LT_0373_堆与TopK_查找和最小的_K_对数字

[Java（2 解）](<java/LT0373FindKPairsWithSmallestSums.java>) · [Python（3 解）](<python/lt0373_find_k_pairs_with_smallest_sums.py>) · [C++（1 解）](<cpp/LT0373FindKPairsWithSmallestSums.cpp>)

全局 **#0198 / 2000** · **58.46 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 373 · 美国站 373 · Find K Pairs with Smallest Sums · 数组、堆（优先队列）

[中国站](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) · [美国站](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定两个以 非递减顺序排列 的整数数组 nums1 和 nums2 , 以及一个整数 k 。

定义一对值 (u,v) ，其中第一个元素来自 nums1 ，第二个元素来自 nums2 。

请找到和最小的 k 个数对 (u 1 ,v 1 ) , (u 2 ,v 2 ) ... (u k ,v k ) 。

1 <= nums1.length, nums2.length <= 10^(5)
-10^(9) <= nums1[i], nums2[i] <= 10^(9)
nums1 和 nums2 均为 升序排列
1 <= k <= 10^(4)
k <= nums1.length * nums2.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums1 = [1,7,11], nums2 = [2,4,6], k = 3` | `[[1,2],[1,4],[1,6]]` |
| 2 | `nums1 = [1,1,2], nums2 = [1,2,3], k = 2` | `[[1,1],[1,1]]` |

把第一个数组中的 1 固定，就得到和为 3、5、7 的三对。下一行最小和是 7+2=9，因此前三个结果都来自第一行。

## 03 · 先想一个直接做法

生成两个数组的笛卡尔积，计算每对的和，排序后取前 k 个。

## 04 · 找到瓶颈

两个数组都很长而 k 很小时，绝大多数数字对不会进入结果，却占用了计算和存储空间。

## 05 · 推导算法

<details>
<summary>查看推导 · 按数对和堆归并</summary>

两升序数组中和最小的 $k$ 对。枚举全部对再排序为 $O(mn log(mn))$。固定 $nums1[i]$ 后， $j$ 增大则和增大，可用堆弹出当前最小并只扩展 $j+1$。 先把 $(nums1[i]+nums2[0], i, 0)$ 对 $i<k$ 入堆。每次弹出一对，若 $j+1$ 合法则压入同 $i$ 的下一列。至多 $k$ 次弹出。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums1 = [1,7,11], nums2 = [2,4,6], k = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `q = [[u + nums2[0], i, 0] for i, u in enumerate(nums1[:k])]` | `nums2[0]=2, nums1=[1,7,11], k=3` | `q=[[3,0,0],[9,1,0],[13,2,0]]` |
| `heapify(q)` | `q=[[3,0,0],[9,1,0],[13,2,0]]` | `q=[[3,0,0],[9,1,0],[13,2,0]]` |
| `ans.append([nums1[i], nums2[j]])` | `nums1[0]=1, i=0, nums2[0]=2` | `ans=[[1,2]]` |
| `heappush(q, [nums1[i] + nums2[j + 1], i, j + 1])` | `q=[[9,1,0],[13,2,0]], nums1[0]=1, i=0` | `q=[[5,0,1],[13,2,0],[9,1,0]]` |
| `ans.append([nums1[i], nums2[j]])` | `nums1[0]=1, i=0, nums2[1]=4` | `ans=[[1,2],[1,4]]` |
| `heappush(q, [nums1[i] + nums2[j + 1], i, j + 1])` | `q=[[9,1,0],[13,2,0]], nums1[0]=1, i=0` | `q=[[7,0,2],[13,2,0],[9,1,0]]` |
| `ans.append([nums1[i], nums2[j]])` | `nums1[0]=1, i=0, nums2[2]=6` | `ans=[[1,2],[1,4],[1,6]]` |
| 返回 `ans` | `nums1=[1,7,11], nums2=[2,4,6], k=0` | `[[1,2],[1,4],[1,6]]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

固定第一个下标后，第二个下标依次右移会使和非递减。把每行尚未输出的最小值放进堆，弹出一项后要补哪一行？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **按数对和堆归并**。

每次弹出一对，若 $j+1$ 合法则压入同 $i$ 的下一列。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. q、k 满足什么条件时还有元素可处理？
2. 把符合条件的值放入 ans，考虑 nums1、e、nums2
3. e、nums2 如何比较？注意等号归哪一侧

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < Math.min(nums1.length, k); ++i) {
            q.offer(new int[] {nums1[i] + nums2[0], i, 0});
        }
        List<List<Integer>> ans = new ArrayList<>();
        while (/* TODO 1 · q、k 满足什么条件时还有元素可处理？ */) {
            int[] e = q.poll();
            /* TODO 2 · 把符合条件的值放入 ans，考虑 nums1、e、nums2 */;
            --k;
            if (/* TODO 3 · e、nums2 如何比较？注意等号归哪一侧 */) {
                q.offer(new int[] {nums1[e[1]] + nums2[e[2] + 1], e[1], e[2] + 1});
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 按数对和堆归并</summary>

```java
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < Math.min(nums1.length, k); ++i) {
            q.offer(new int[] {nums1[i] + nums2[0], i, 0});
        }
        List<List<Integer>> ans = new ArrayList<>();
        while (!q.isEmpty() && k > 0) {
            int[] e = q.poll();
            ans.add(Arrays.asList(nums1[e[1]], nums2[e[2]]));
            --k;
            if (e[2] + 1 < nums2.length) {
                q.offer(new int[] {nums1[e[1]] + nums2[e[2] + 1], e[1], e[2] + 1});
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0373FindKPairsWithSmallestSums`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `kSmallestPairs`。各语言的实现编号见第 11 节。

`python3 run.py --id 373 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 373 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 两个有序数组的笛卡尔积，用堆懒扩展候选。

固定第一个下标后，第二个下标依次右移会使和非递减。把每行尚未输出的最小值放进堆，弹出一项后要补哪一行？

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 按数对和堆归并 | 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。 |
| Java 2 | 堆 | 时间 O(klog k)，空间 O(k) |
| Python 2 | 排序 | 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。 |
| Python 3 | 堆 | 时间 O(k * log(min(n, m, k))), 其中 n is the size of num1, and m is the size of num2.，空间 O(min(n, m, k)) |

## 12 · 解法与取舍

先对照 **按数对和堆归并** 与 **堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>按数对和堆归并 · 补充实现</summary>

```python
class Solution:
    def kSmallestPairs(
        self, nums1: list[int], nums2: list[int], k: int
    ) -> list[list[int]]:
        q = [[u + nums2[0], i, 0] for i, u in enumerate(nums1[:k])]
        heapify(q)
        ans = []
        while q and k > 0:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            _, i, j = heappop(q)
            ans.append([nums1[i], nums2[j]])
            k -= 1
            if j + 1 < len(nums2):
                heappush(q, [nums1[i] + nums2[j + 1], i, j + 1])
        return ans
```

</details>

<details>
<summary>堆</summary>

代码使用双端队列、显式栈。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>排序</summary>

看到全排列，于是我用了笛卡尔积，结果遇到特别长的两个数组时，内存超了。。代码还是很简单的。

</details>

<details>
<summary>堆</summary>

代码使用递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。

</details>

## 13 · 面试追问

**为什么只把前 k 行的首项放入堆也够用？**

<details>
<summary>展开参考思路</summary>

从第 k+1 行开始，行首不会小于前 k 行的行首。已经至少有 k 个候选不比它更大，因此取前 k 项时可以忽略这些行。

</details>

## 14 · 英文回答

> I treat each row of pair sums as a sorted stream. A min-heap merges the streams, and I advance only the row that produced the last pair.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [692 前K个高频单词](<../01_TopK与选择/LT_0692_堆与TopK_前K个高频单词.md>) | 频率相同时按字典序，比较器规则要相反匹配堆顶 |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [621 任务调度器](<LT_0621_堆与TopK_任务调度器.md>) | 相同任务有冷却，区分数学计数与实际时间线 |
| [973 最接近原点的 K 个点](<../01_TopK与选择/LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) · [美国站](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) · [中文官方正文](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/solutions/cha-zhao-he-zui-xiao-de-kdui-shu-zi-by-l-z526/)

官方正文列出 方法一：优先队列、方法二：二分查找、二分查找第 k 小的数对和。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/373.%20Find%20K%20Pairs%20with%20Smallest%20Sums) · [Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/373.%20Find%20K%20Pairs%20with%20Smallest%20Sums%20%E6%9F%A5%E6%89%BE%E5%92%8C%E6%9C%80%E5%B0%8F%E7%9A%84K%E5%AF%B9%E6%95%B0%E5%AD%97.md) · [Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-k-pairs-with-smallest-sums.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 18.56，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>
