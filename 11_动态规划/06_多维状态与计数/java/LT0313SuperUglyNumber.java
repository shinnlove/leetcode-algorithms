package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 313 · 超级丑数 / Super Ugly Number · Medium
 * 11_动态规划 / 06_多维状态与计数 · 全局 #956
 * https://leetcode.cn/problems/super-ugly-number/
 * 优先队列（小根堆）、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
 */
public class LT0313SuperUglyNumber {
    public int nthSuperUglyNumber(int n, int[] primes) {
        return new Method1.Solution().nthSuperUglyNumber(n, primes);
    }

    public int nthSuperUglyNumberV2(int n, int[] primes) {
        return new Method2.Solution().nthSuperUglyNumber(n, primes);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 超级丑数只含给定质因子。若从小到大枚举正整数并试除，当 $n$ 很大时线性扫描过慢。 从 $1$ 出发，每次弹出堆顶 $x$，再把 $x× p$ 压回（防止溢出）。遇 $x$ 能被当前 $p$ 整除则停止后续质数，相当于欧拉筛去重。弹出 $n$ 次即为第 $n$ 个。 我们用一个优先队列（小根堆）维护所有可能的超级丑数，初始时将 $1$ 放入队列中。 每次从队列中取出最小的超级丑数 $x$，将 $x$ 乘以数组 `primes` 中的每个数，将乘积放入队列中，然后重复上述操作 $n$ 次即可得到第 $n$ 个超级丑数。 由于题目保证第 $n$ 个超级丑数在 $32$ 位带符号整数范围内，因此，我们将乘积放入队列之前，可以先判断乘积是否超过 $2^{31} - 1$，如果超过，则不需要将乘积放入队列中。另外，可以使用欧拉筛优化。
     * 时间复杂度 O(nm log (nm))，空间复杂度 O(nm)。其中 m 和 n 分别为数组 primes 的长度和给定的整数 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int nthSuperUglyNumber(int n, int[] primes) {
                // 超级丑数只含给定质因子。若从小到大枚举正整数并试除，当 n 很大时线性扫描过慢。 从 1 出发，每次弹出堆顶 x，再把 x\times p 压回（防止溢出）。遇 x 能被当前 p 整除则停止后续质数，相当于欧拉筛去重。弹出 n 次即为第 n 个。
                PriorityQueue<Integer> q = new PriorityQueue<>();
                q.offer(1);
                int x = 0;
                while (n-- > 0) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    x = q.poll();
                    while (!q.isEmpty() && q.peek() == x) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        q.poll();
                    }
                    for (int k : primes) {
                        if (k <= Integer.MAX_VALUE / x) {
                            q.offer(k * x);
                        }
                        if (x % k == 0) {
                            break;
                        }
                    }
                }
                return x;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 完整实现位于本题的 Java 文件。返回处 `return uglyNums[n - 1]` 给出了这一版最终取值的位置。
     * 时间 O(nlog k)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
     */
    public static class Method2 {
        public static class Solution {
          public int nthSuperUglyNumber(int n, int[] primes) {
            final int k = primes.length;
            int[] indices = new int[k];
            int[] uglyNums = new int[n];
            uglyNums[0] = 1;

            for (int i = 1; i < n; ++i) {
              int[] nexts = new int[k];
              for (int j = 0; j < k; ++j)
                nexts[j] = uglyNums[indices[j]] * primes[j];
              final int next = Arrays.stream(nexts).min().getAsInt();
              for (int j = 0; j < k; ++j)
                if (next == nexts[j])
                  ++indices[j];
              uglyNums[i] = next;
            }

            return uglyNums[n - 1];
          }
        }
    }


    /**
     * 解法 3 · Similar to 264. Ugly Number II
     * 代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(nk)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
     */
    public static class Method3 {
        public static class Solution {
          public int nthSuperUglyNumber(int n, int[] primes) {
            // index := the next index in `uglyNums`
            // value := prime * uglyNums[index]
            record UglyNum(int prime, int index, long value) {}
            Queue<UglyNum> minHeap = new PriorityQueue<>(Comparator.comparingLong(UglyNum::value));
            int[] uglyNums = new int[n];
            uglyNums[0] = 1;

            for (final int prime : primes)
              minHeap.offer(new UglyNum(prime, 1, (long) prime * uglyNums[0]));

            for (int i = 1; i < n; ++i) {
              uglyNums[i] = (int) minHeap.peek().value;
              while (minHeap.peek().value == uglyNums[i]) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                final UglyNum u = minHeap.poll();
                minHeap.offer(new UglyNum(u.prime, u.index + 1, (long) u.prime * uglyNums[u.index]));
              }
            }

            return uglyNums[n - 1];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(313, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":313,\"name\":\"nthSuperUglyNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,[2,7,13,19]],\"expected\":32},{\"inputs\":[1,[2,3,5]],\"expected\":1}]}";
}
