# LT_Nomura002_滑动窗口_篮球移入连续箱位的最少次数

[Java](<java/LTNomura002Warehouse.java>) · [Python](<python/lt_nomura002_warehouse.py>) · [C++](<cpp/LTNomura002Warehouse.cpp>)

**Nomura002** · Nomura 笔试复盘 · 建议 30 分钟 · 03_滑动窗口 / 01_变长窗口

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> There are N basketballs in distinct boxes numbered from 1 to one billion. In one move, a ball can go to any empty box. How many moves are needed to make all occupied boxes consecutive?

十亿个箱子从 1 起连续编号。给出 N 个篮球所在的箱号，箱号互不相同，顺序任意。每次拿一个球放进任意空箱，距离不影响代价。目标是最后恰好占满连续 N 个箱子。返回最少移动次数。

```java
public static int solution(int[] A)
```

- `1 ≤ N ≤ 50000`，箱号范围 `1～1000000000`。一个箱子最多一球。
- 不要求最终区间从 1 开始，也不要求保留原数组顺序。无需返回具体移动路径。

## 02 · 样例拆解

输入 `[6,4,1,7,10]`。排序得到 `[1,4,6,7,10]`。让目标区间为 4～8，保留 4、6、7。将 1 移到 5，把 10 移到 8，就能成功。为什么不可能只搬一个？两组相邻四球的首尾箱号差都是 6，任选四个球的跨度至少为 6，已经大于 5 个相邻箱子允许的最大差 4。

| 箱号 A | 可以选的目标箱位 | 留在原地的球 | 最少移动次数 |
|---|---|---|---:|
| `[6,4,1,7,10]` | 4～8 | 4、6、7 | 2 |
| `[1,3,8,10,12,13,17,19]` | 8～15 | 8、10、12、13 | 4 |
| `[2,5,9,14,15]` | 5～9 | 5、9 | 3 |
| `[2,5,9,13,15,17]` | 12～17 | 13、15、17 | 3 |
| `[2,7,9,11,15,17,18,21,22]` | 14～22 | 15、17、18、21、22 | 4 |

## 03 · 先想一个直接做法

先固定最终的连续 N 个箱子。假如其中已经有 k 个球，那么区间外的 N−k 个球至少各要搬一次。区间内也恰好有 N−k 个空箱，把外面的球一一放进去就可以了。因此这段区间所需的最少移动次数恰好为 **N−k**。

最直接的办法是枚举所有合法的起点，数出每一段里已经有多少球，保留最多的那一段。这个做法适合在箱号范围很小时核对答案。

## 04 · 找到瓶颈

箱位多达十亿个，真正有球的却最多只有五万个。把有球的箱号排序为 `A`，目标区间能覆盖的球就对应数组中的一段连续下标。

一种直觉是选相邻三个球最密集的位置，再从中心向外扩。对中间的球 `A[i]`，左右距离和为 `(A[i] - A[i - 1]) + (A[i + 1] - A[i])`，恰好等于这三个球的跨度。这个观察本身是对的。问题在于，能保留最多球的区间一定包含这三个球吗？

最密集的三个球未必都在最佳区间内。以 `[1,2,3,10,12,14,16]` 为例，最密三球是 1、2、3。但长度为 7 的区间 10～16 能保留四球，答案是 3。只盯着最密的三球会错失全局最优。

## 05 · 推导算法

**解法一 · 从最小跨度推广到二分保留数**

把左右两段跨度记为 `leftSpan` 和 `rightSpan`。两者之和 `leftSpan + rightSpan` 正好等于 `A[i+1] - A[i-1]`。现在把“相邻三个球”推广到“相邻 k 个球”。

1. 排序后对每个起点检查 `A[left+k-1] - A[left] < N`，有一段成功即可保留 k 个球。跳过中间任何一个球只会让跨度不变或变大。
2. 如果能保留 k 个，同一窗口必然容得下其中任意 k−1 个。因此可以二分最大的 k。
3. 返回 `N-k`。这里不再模拟拿球和放球的顺序，避免移动边界相互穿越。

主样例 N=5，保留 3 个可行，保留 4 个不可行，所以答案是 5−3=2。方法名为 `solutionBySpan`。

**解法二 · 双指针直接找出最多能保留多少球**

右指针每次向前走一步。若最右和最左的箱号差达到 N，左指针不断右移，直到重新可行。每次记录窗口内球数的最大值。

左端一旦离开，未来的右端只会更远，不可能再次和它配成合法区间。每个右端都会配到它能容纳的最多球数，取最大值即可。窗口内的球数会变化，因此按排序后的下标使用变长窗口。目标箱位的长度始终是 N。

当最右箱号接近十亿时，可以选目标起点 `min(A[left], 1_000_000_000 - N + 1)`。原起点允许时就从它开始，越过上界时把右端贴齐十亿号箱。这样始终能覆盖满足跨度要求的所有球。

## 06 · 手动推演

主样例排序后为 `[1,4,6,7,10]`，共 5 个球。

**用二分找最大可行的 k。** 在 `[1,5]` 先试 3 个球，4、6、7 的跨度为 3，可以保留。接下来试 4 个球，1～7 和 4～10 的跨度都为 6，无法装进 5 个箱子。最大可保留数是 3，答案为 2。

**用双指针扫一遍。** 加入 6 时，6 和 1 相差 5，需要 6 个箱位，移出 1 后保留 4、6 两个球。

| 当前右端箱号 | 缩小后的左端箱号 | 可保留的球 | 最多已保留 |
|---:|---:|---|---:|
| 1 | 1 | 1 | 1 |
| 4 | 1 | 1、4 | 2 |
| 6 | 4 | 4、6 | 2 |
| 7 | 4 | 4、6、7 | 3 |
| 10 | 6 | 6、7、10 | 3 |

最后一行还能保留 6、7、10，说明最优区间可能不唯一。只求最少移动次数时，不必额外指定一个区间。

## 07 · 分级提示

<details>
<summary>提示 1 · 固定最终区间后，哪些球必须动？</summary>

区间外的球都必须动，区间里已有的球都可以不动。若区间中有 k 个球，恰好还缺 N−k 个球，每个外面的球只要搬一次。
</details>

<details>
<summary>提示 2 · 为什么不能直接开十亿个箱子的数组？</summary>

只要记有球的箱号。排序后，任意目标区间保留下来的球必然对应一段连续下标。箱号差决定这段能不能装下，下标差决定能保留几个。
</details>

<details>
<summary>提示 3 · 两端相差 N 是否可以？</summary>

不可以。箱子从 x 到 y 共 y−x+1 个。判定条件是 `y−x < N`。若超过右边界，可以把目标段整体向左贴齐 10⁹ 号箱，仍能覆盖这批球。
</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将方法片段放入练习类，按 TODO 补齐并替换占位异常。用 `[1, 4, 7]` 检查箱号差恰好等于球数的情况，预期搬动 2 次。

```java
public static int solution(int[] A) {
    int[] positions = A.clone();
    int n = positions.length;
    // TODO 1：用 java.util.Arrays.sort 排序，保留原输入顺序。
    int left = 0;
    int maxKept = 0;
    for (int right = 0; right < n; right++) {
        // TODO 2：用两端箱号计算窗口覆盖的箱子数，注意左右端点都算。
        // TODO 3：若放不进连续 n 个箱子，重复移动 left 直到可行。
        // TODO 4：用左右下标计算可保留的球数，更新 maxKept。
    }
    // TODO 5：由总球数和最多能保留的球数，求最少搬动次数。
    throw new UnsupportedOperationException("TODO 5");
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
import java.util.Arrays;

public class LTNomura002Warehouse {
    // 方法一：把“求连续三个球的最小跨度”推广到任意 k，再二分 k。
    public static int solutionBySpan(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;

        // 至少能保留一个球。能保留 k 个球，就一定能保留更少的球。
        int low = 1, high = n;
        while (low < high) {
            // 取上中位数，确保区间只剩两个值且 k 可行时，low 仍能前进。
            int k = low + (high - low + 1) / 2;
            if (canKeep(positions, k)) {
                low = k;
            } else {
                high = k - 1;
            }
        }
        // 找到最多可留在原地的球数，剩下的球各搬一次即可。
        return n - low;
    }

    private static boolean canKeep(int[] positions, int k) {
        int n = positions.length;
        // 排序后看相邻的 k 个球即可。跳过中间的球只会让跨度更大。
        for (int left = 0; left + k <= n; left++) {
            int right = left + k - 1;
            // 两端都占一个箱子，实际需要的箱子数是跨度加一。
            // 只要发现一组跨度 < n，就知道最小跨度也 < n，可以提前返回。
            if (positions[right] - positions[left] < n) {
                return true;
            }
        }
        return false;
    }

    // 方法二：固定目标箱子数 n，直接找一个窗口最多能保留多少个球。
    public static int solution(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;
        int left = 0, maxKept = 0;
        for (int right = 0; right < n; right++) {
            // 加入最右边的球后，若跨度过大，就逐个移出左端的球。
            // 右端以后只会更远，已经移出的左端不会重新变得可行。
            while (positions[right] - positions[left] >= n) {
                left++;
            }
            // 下标差加一得到球数，箱号差加一得到覆盖的箱子数。
            maxKept = Math.max(maxKept, right - left + 1);
        }
        return n - maxKept;
    }

    // 追问：输出每一步的 {源箱号, 目标箱号}，同样不修改原数组。
    public static int[][] movePlan(int[] A) {
        int[] positions = A.clone();
        Arrays.sort(positions);
        int n = positions.length;
        int left = 0, kept = 0, start = 1;
        for (int right = 0; right < n; right++) {
            while (positions[right] - positions[left] >= n) {
                left++;
            }
            // 1. 记录第一个最优窗口。若右端越界，向左平移到合法范围。
            if (right - left + 1 > kept) {
                kept = right - left + 1;
                start = Math.min(positions[left], 1_000_000_000 - n + 1);
            }
        }

        // 2. 窗口内的球不动。先将窗口外的球按源箱号写入计划。
        int[][] plan = new int[n - kept][2];
        int k = 0;
        for (int from : positions) {
            if (from < start || from >= start + n) {
                plan[k++][0] = from;
            }
        }

        // 3. 顺序扫描目标区间，跳过已有球的箱子，每个空位只使用一次。
        int i = 0;
        k = 0;
        for (int to = start; to < start + n; to++) {
            while (i < n && positions[i] < to) {
                i++;
            }
            if (i == n || positions[i] != to) {
                plan[k++][1] = to;
            }
        }
        return plan;
    }

    private static void check(int[] A, int expected) {
        int[] original = A.clone();
        int bySpan = solutionBySpan(A);
        if (!Arrays.equals(A, original)) {
            throw new AssertionError("solutionBySpan 修改了输入");
        }
        int byWindow = solution(A);
        if (!Arrays.equals(A, original)) {
            throw new AssertionError("solution 修改了输入");
        }
        if (bySpan != expected || byWindow != expected) {
            throw new AssertionError(Arrays.toString(A) + " 期望 " + expected
                    + "，二分得到 " + bySpan + "，双指针得到 " + byWindow);
        }
    }

    public static void main(String[] args) {
        int[] sample = {6, 4, 1, 7, 10};
        check(sample, 2);
        check(new int[]{1, 3, 8, 10, 12, 13, 17, 19}, 4);
        check(new int[]{2, 5, 9, 14, 15}, 3);
        check(new int[]{2, 5, 9, 13, 15, 17}, 3);
        check(new int[]{2, 7, 9, 11, 15, 17, 18, 21, 22}, 4);
        check(new int[]{2, 1}, 0);
        check(new int[]{1, 3, 5}, 1);
        check(new int[]{1, 2, 4, 5, 7}, 1);
        check(new int[]{42}, 0);
        check(new int[]{1_000_000_000, 1, 999_999_999}, 1);
        check(new int[]{1, 4, 7}, 2);
        // 两端都有球需要移入、已连续、窗口贴近最大箱号。
        if (!Arrays.deepEquals(movePlan(sample), new int[][]{{1, 5}, {10, 8}})
                || movePlan(new int[]{2, 1}).length != 0
                || !Arrays.deepEquals(movePlan(new int[]{1_000_000_000, 1, 999_999_999}),
                        new int[][]{{1, 999_999_998}})) {
            throw new AssertionError("搬移计划不正确");
        }
        System.out.println("两种解法全部测试通过，示例最少搬动 " + solution(sample) + " 次");
    }
}
```

</details>

<details>
<summary>对照 Java 初稿（有错误和越界，只用于分析反例）</summary>

保留写题时的原始分支与自测。上面的版本用于练习和运行。

```java
import java.util.Arrays;

public class WarehouseSolution {

    public int warehouseSolution(int[] boxes) {
        int len = boxes.length;

        // for robust, 0, 1 no need to rearrange...
        if (len <= 1) {
            return 0;
        }

        // only two boxes case
        if (len == 2) {
            if (boxes[1] - boxes[0] == 1) {
                return 0;
            } else {
                return 1;
            }
        }

        // first of all, sort array..
        Arrays.sort(boxes);

        // for common case:

        // initialize variables
        int leftSpan = boxes[1] - boxes[0];
        int minSpan = Integer.MAX_VALUE;
        int minIndex = -1;

        // skip the first and the last
        for (int i = 1; i < boxes.length - 1; i++) {

            int rightSpan = boxes[i + 1] - boxes[i];
            int totalSpan = leftSpan + rightSpan;

            // for memo
            if (totalSpan < minSpan) {
                minSpan = totalSpan;
                minIndex = i;
            }

            // for next iteration
            leftSpan = rightSpan;

        } // for first seek

        int leftMoveIndex = 0;
        int rightMoveIndex = len - 1;

        int startIndex = minIndex;
        int endIndex = minIndex;

        // expand start
        while ((boxes[startIndex] - boxes[startIndex - 1] == 1) && startIndex > leftMoveIndex) {
            startIndex -= 1;
            if (startIndex == leftMoveIndex) {
                break;
            }
        }

        // expand end
        while ((boxes[endIndex + 1] - boxes[endIndex] == 1) && endIndex < rightMoveIndex) {
            endIndex += 1;
            if (endIndex == rightMoveIndex) {
                break;
            }
        }

        // initialize variable
        int movementCount = 0;

        // initialize both side move diff
        int leftMoveDiff = Integer.MAX_VALUE;
        int rightMoveDiff = Integer.MAX_VALUE;

        // initialize both side put span diff

        int leftPutDiff = Integer.MIN_VALUE;
        int rightPutDiff = Integer.MIN_VALUE;

        if (startIndex != leftMoveIndex) {
            leftPutDiff = boxes[startIndex] - boxes[startIndex - 1];
        }

        if (endIndex != rightMoveIndex) {
            rightPutDiff = boxes[endIndex + 1] - boxes[endIndex];
        }

        while (startIndex != leftMoveIndex || endIndex != rightMoveIndex) {

            if (startIndex == leftMoveIndex) {
                leftMoveDiff = 0;
            } else {
                leftMoveDiff = boxes[leftMoveIndex + 1] - boxes[leftMoveIndex];
            }

            if (endIndex == rightMoveIndex) {
                rightMoveDiff = 0;
            } else {
                rightMoveDiff = boxes[rightMoveIndex] - boxes[rightMoveIndex - 1];
            }

            // determine which side to move
            if (leftMoveDiff >= rightMoveDiff) {
                // move left
                leftMoveIndex += 1;
            } else {
                // move right
                rightMoveIndex -= 1;
            }

            movementCount += 1;

            // determine which side to put
            if (leftPutDiff <= rightPutDiff) {
                // put left
                leftPutDiff--;

                while (leftPutDiff == 1) {
                    // if left coherent, move startIndex
                    startIndex -= 1;

                    if (leftMoveIndex >= startIndex) {
                        leftPutDiff = Integer.MAX_VALUE;
                        break;
                    }

                    // re-count leftPutDiff
                    leftPutDiff = boxes[startIndex] - boxes[startIndex - 1];
                }

            } else {
                // put right
                rightPutDiff--;

                while (rightPutDiff == 1) {
                    // if right coherent, move endIndex
                    endIndex += 1;

                    if (rightMoveIndex <= endIndex) {
                        rightPutDiff = Integer.MAX_VALUE;
                        break;
                    }

                    // re-count rightPutDiff
                    rightPutDiff = boxes[endIndex + 1] - boxes[endIndex];
                }

            }

        }

        return movementCount;
    }

    public String printArray(int[] boxes) {
        if (boxes == null || boxes.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < boxes.length - 1; i++) {
            sb.append(boxes[i] + ",");
        }
        sb.append(boxes[boxes.length - 1]);

        return sb.toString();
    }

    public static void main(String[] args) {
        WarehouseSolution ws = new WarehouseSolution();

        int[] array1 = new int[] { 6, 4, 1, 7, 10 };
        int result1 = ws.warehouseSolution(array1);
        System.out
            .println("Min movements from [" + ws.printArray(array1) + "] result is = " + result1);

        int[] array2 = new int[] { 1, 3, 8, 10, 12, 13, 17, 19 };
        int result2 = ws.warehouseSolution(array2);
        System.out
            .println("Min movements from [" + ws.printArray(array2) + "] result is = " + result2);

        int[] array3 = new int[] { 2, 5, 9, 14, 15 };
        int result3 = ws.warehouseSolution(array3);
        System.out
            .println("Min movements from [" + ws.printArray(array3) + "] result is = " + result3);

        int[] array4 = new int[] { 2, 5, 9, 13, 15, 17 };
        int result4 = ws.warehouseSolution(array4);
        System.out
            .println("Min movements from [" + ws.printArray(array4) + "] result is = " + result4);

        int[] array5 = new int[] { 2, 7, 9, 11, 15, 17, 18, 21, 22 };
        int result5 = ws.warehouseSolution(array5);
        System.out
            .println("Min movements from [" + ws.printArray(array5) + "] result is = " + result5);
    }

}
```

</details>

## 10 · 易错点与反例

一种模拟方案排序后用 `leftSpan + rightSpan` 找相邻三个球的最小跨度，再从中心向两侧扩展，逐个决定拿哪一端的球、放到哪一侧。这套模拟方案对第 02 节的五组输入依次返回 `2, 4, 3, 3, 4`，与独立枚举一致。以下三例分别暴露了不同问题。

| 输入 | 模拟方案 | 正确答案 | 定位 |
|---|---:|---:|---|
| `[2,1]` | 1 | 0 | 排序前单独判断两个球，只检查了正向相邻 |
| `[1,3,5]` | 数组越界 | 1 | 移走左球后又向左扩展，保留区间与剩余边界交叉，等号停止条件失效 |
| `[1,2,4,5,7]` | 2 | 1 | 只需把 7 搬到 3。模拟方案从已经触边的左侧开始尝试填空，错过了这个方案 |

第二例的第一步值得单独调试。初始 `startIndex=endIndex=1`，左右移动距离都是 2，优先移左端后 `leftMoveIndex=1`。随后填左侧，`startIndex` 变成 0。左边界已经超过起点，下一轮仍然按“不相等”处理，最后读取了不存在的 `boxes[3]`。第三例还对初值为 `Integer.MIN_VALUE` 的整型变量执行了自减，导致其回绕为最大整数。给访问补边界保护可以防止异常，不能保证找到最优解。

**边界再检查一次。** 对 `[1,4,7]`，N 为 3，最接近的两个球也相差 3，需要 4 个箱位。正确答案是 2。把 `跨度 < N` 错写成 `跨度 <= N` 就会少搬一个球。

## 11 · 复杂度分析

| 方案 | 排序后用时 | 总时间 | 辅助空间 |
|---|---|---|---|
| 最小跨度 + 二分保留数量 | O(N log N) | O(N log N) | O(N) |
| 排序 + 双指针 | O(N) | O(N log N) | O(N) |

三种语言均对副本排序，原输入不变。双指针的优势在于排序后只扫一遍。两种算法均不分配与十亿箱位成比例的数组。

## 12 · 解法与取舍

二分法延续了“给定 k 个球，检查最小跨度”的推导过程。双指针把对不同 k 的反复尝试合并为一次扫描，适合直接实现。两种方法的窗口里，`A[right] - A[left] + 1` 得到箱位数，`right - left + 1` 得到球数。

**与 LC 2009 的关系。** LC 2009 要把长度为 N 的数组变成 N 个互不相同的连续整数，允许原数组存在重复值。若同一个整数出现三次，最终最多只有一个能保留，所以通用解法先去重排序，窗口在去重数组上滑动，目标长度和最后计算 `N - maxKept` 使用原始 N。

本题箱号天生互异，可以直接排序。选好区间后，每个缺失值都对应一个空箱，区间外的球可以各用一次操作填补这些位置。第 05 节说明了有限的箱号上界也不会改变可保留数。因此本题可以看作 LC 2009 在输入值互异时的特例。

## 13 · 面试追问

**为什么最少移动次数恰好是 N 减去保留数？**

**Why does the number of moves equal N minus the number of balls we keep?**

> Every ball outside the target block has to move at least once. There are exactly as many empty spots inside as there are balls outside. Moving each outside ball into one of those spots achieves that lower bound.

**如果一次只能移动到相邻空箱呢？**

距离就会计入成本。此时仅知道保留了几个球已经不够，不能直接套用本题公式。例如只有两个球时，`[1,3]` 和 `[1,100]` 都只能原地保留一个球，但相邻移动的最少次数分别为 1 和 98。

**追问｜能用 `movePlan` 给出每一步的源箱号和目标箱号吗？**

滑动窗口更新最多保留球数时，记下起点。若向右取满 `n` 个箱子会超过十亿，就把起点左移到 `10^9 - n + 1`，原有窗口里的球仍都在区间内。保留区间内的球，把区间外的球和区间内的空位按箱号升序一一配对。样例选中 4 至 8 号箱，搬移计划为 `[(1, 5), (10, 8)]`。每个外部球至少搬一次，计划恰好达到下界。排序后只需线性扫描，总时间 `O(n log n)`，空间 `O(n)`。

## 14 · 英文回答

> I sort a copy of the box numbers and look for the largest group whose first and last positions differ by less than N. I move the right pointer forward and shrink the window from the left whenever it spans more than N boxes. The largest valid window gives me the most balls I can leave in place. I subtract that count from N. Sorting takes O(N log N) time, and the scan is linear.

## 15 · 关联练习

计数是 2009 的互异元素特例。比较原稿、跨度二分和滑动窗口，再输出每次搬球的起点和终点。

[2009 使数组连续的最少操作数](<../../04_二分查找/02_答案二分/LT_2009_二分查找_使数组连续的最少操作数.md>) · [1151 最少交换次数来组合所有的 1](<LT_1151_滑动窗口_最少交换次数来组合所有的_1.md>) · [2271 毯子覆盖的最多白色砖块数](<LT_2271_滑动窗口_毯子覆盖的最多白色砖块数.md>)
