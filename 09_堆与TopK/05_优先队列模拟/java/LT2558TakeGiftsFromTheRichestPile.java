package com.shinnlove.springall.algorithm.leetcode.heap_09.simulation;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 2558 · 从数量最多的堆取走礼物 / Take Gifts From the Richest Pile · Easy
 * 配套笔记  ../LT_2558_堆与TopK_从数量最多的堆取走礼物.md
 * 手算样例 1（参数列表 → 参考结果）  [[25,64,9,4,100],4] → 29
 * 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
 * 09_堆与TopK / 05_优先队列模拟 · 全局 #1012
 * https://leetcode.cn/problems/take-gifts-from-the-richest-pile/
 * 优先队列（大根堆）、模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
 */
public class LT2558TakeGiftsFromTheRichestPile {
    public long pickGifts(int[] gifts, int k) {
        return new Method1.Solution().pickGifts(gifts, k);
    }

    public long pickGiftsV2(int[] gifts, int k) {
        return new Method2.Solution().pickGifts(gifts, k);
    }

    /**
     * 解法 1 · 优先队列（大根堆）
     * 每次把当前最多的一堆礼物改成 $⌊\sqrt{\,·\,}⌋$，共 $k$ 次，求剩余总和。每次扫描找最大堆， $k,n≤ 10^3$ 尚可，但堆能直接给出当前最大。 大根堆弹出堆顶、压回其平方根（向下取整），重复 $k$ 次后再求和。Python 用相反数模拟。 我们将数组 $gifts$ 转存到大根堆中，然后循环 $k$ 次，每次取出堆顶元素，将堆顶元素开根号的结果再放入堆中。 最后累加堆中所有元素之和作为答案。
     * 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 gifts 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long pickGifts(int[] gifts, int k) {
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                for (int v : gifts) {
                    // 1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [25] → [64,25] → [64,25,9] → [64,25,9,4]。
                    pq.offer(v);
                }
                while (k-- > 0) {
                    pq.offer((int) Math.sqrt(pq.poll()));
                }
                long ans = 0;
                for (int v : pq) {
                    // 2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += v;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 模拟
     * The most straightforward approach simulates the process exactly as described. Each second, we find the pile with the most gifts, take gifts from it, and leave behind the floor of its square root. After `k` seconds, we sum up all remaining gifts. Finding the maximum each time requires scanning all piles.
     * 时间: O(n * k) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
     */
    public static class Method2 {
        public static class Solution {
            public long pickGifts(int[] gifts, int k) {
                for (int t = 0; t < k; t++) {
                    int maxIdx = 0;
                    for (int i = 1; i < gifts.length; i++) {
                        if (gifts[i] > gifts[maxIdx]) {
                            // 样例 1 中，观察本行执行后 maxIdx 的变化（节选）  1 → 4 → 1 → 1。
                            maxIdx = i;
                        }
                    }
                    gifts[maxIdx] = (int) Math.floor(Math.sqrt(gifts[maxIdx]));
                }

                long sum = 0;
                for (int g : gifts) sum += g;
                return sum;
            }
        }
    }


    /**
     * 解法 3 · 堆
     * 维护一些数的最大值，可以最大堆模拟。 循环 $k$ 次。每次循环，弹出堆顶 $top$，然后把 $≤ft⌊\sqrt{top}\right⌋$ 入堆。 循环结束后，堆中所有元素之和就是答案。 1. 如果堆顶等于 $1$，说明堆中所有元素都为 $1$。由于 $\sqrt{1} = 1$，后续操作无法修改任何元素，可以直接退出循环。 2. 原地堆化（heapify）可以做到 $O(1)$ 的空间复杂度。部分语言用的标准库自带的堆化函数。关于堆化是如何实现的，可以看下面的 Java 代码。
     * 时间复杂度：O(n + klog n)，其中 n 为 gifts 的长度。堆化需要 O(n) 的时间（证明见下）。每次修改堆顶，需要 O(log n) 的时间。计算平方根有专门的 CPU 指令，可以视为 O(1) 时间。所以总的时间复杂度为 O(n + klog n)。 空间复杂度：O(1)。 从 Java 代码的实现上看，堆化（heapify）的时间复杂度「似乎」是 O(nlog n) 的，果真如此吗？注意堆中大部分节点都集中在下层，`sink` 中的循环没几次就结束了。假设堆是一棵满二叉树，那么倒数第二层有 ⌈\dfrac{n}{4}⌉ 个节点，这些节点在 `sink` 中至多循环一次。倒数第三层有 ⌈\dfrac{n}{8}⌉ 个节点，这些节点在 `sink` 中至多循环两次。依此类推，总的循环次数至多为 所以堆化的时间复杂度为 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/331/a/2558.md
     */
    public static class Method3 {
        public static class Solution {
            public long pickGifts(int[] gifts, int k) {
                heapify(gifts); // 原地堆化（最大堆）
                while (k-- > 0 && gifts[0] > 1) {
                    gifts[0] = (int) Math.sqrt(gifts[0]); // 直接修改堆顶
                    sink(gifts, 0); // 堆化（只需要把 gifts[0] 下沉）
                }

                long ans = 0;
                for (int x : gifts) {
                    // 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += x;
                }
                return ans;
            }

            // 原地堆化（最大堆）
            // 堆化可以保证 h[0] 是堆顶元素，且 h[i] >= max(h[2*i+1], h[2*i+2])
            private void heapify(int[] h) {
                // 倒着遍历，从而保证 i 的左右子树一定是堆，那么 sink(h, i) 就可以把左右子树合并成一个堆
                // 下标 >= h.length / 2 的元素是二叉树的叶子，无需下沉
                for (int i = h.length / 2 - 1; i >= 0; i--) {
                    sink(h, i);
                }
            }

            // 把 h[i] 不断下沉，每次找左右儿子中最大的交换，直到 i 的左右儿子都 <= h[i] 时停止
            private void sink(int[] h, int i) {
                int n = h.length;
                while (2 * i + 1 < n) {
                    int j = 2 * i + 1; // i 的左儿子
                    if (j + 1 < n && h[j + 1] > h[j]) { // i 的右儿子比 i 的左儿子大
                        j++;
                    }
                    if (h[j] <= h[i]) { // 说明 i 的左右儿子都 <= h[i]，停止下沉
                        break;
                    }
                    swap(h, i, j); // 下沉
                    i = j;
                }
            }

            // 交换 h[i] 和 h[j]
            private void swap(int[] h, int i, int j) {
                int tmp = h[i];
                h[i] = h[j];
                h[j] = tmp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2558, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2558,\"name\":\"pickGifts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[25,64,9,4,100],4],\"expected\":29},{\"inputs\":[[1,1,1,1],4],\"expected\":4}]}";
}
