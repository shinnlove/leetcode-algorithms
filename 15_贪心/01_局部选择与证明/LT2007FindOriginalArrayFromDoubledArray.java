package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2007 · 从双倍数组中还原原数组 / Find Original Array From Doubled Array · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #820
 * https://leetcode.cn/problems/find-original-array-from-doubled-array/
 * 排序、BFS、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
 */
public class LT2007FindOriginalArrayFromDoubledArray {
    public int[] findOriginalArray(int[] changed) {
        return new Method1.Solution().findOriginalArray(changed);
    }

    public int[] findOriginalArrayV2(int[] changed) {
        return new Method2.Solution().findOriginalArray(changed);
    }

    /**
     * 解法 1 · 排序
     * $n ≤ 10^5$，不能对每个元素再线性查找其两倍。若 `changed` 可由某数组翻倍得到，则其中最小者必属于原数组：更小的「一半」不存在。 排序后从小到大消费：每次把 $x$ 配给尚存的 $2x$。计数器记录剩余次数，已配对的 $x$ 跳过。 若某次 $2x$ 不足，则无法还原。零与重复值由计数器一并处理。 我们注意到，如果数组 `changed` 是一个双倍数组，那么数组 `changed` 中最小的元素也一定是原数组中的元素，因此，我们可以先对数组 `changed` 进行排序，然后以第一个元素作为起点，从小到大遍历数组 `changed`。 我们使用一个哈希表或数组 $cnt$ 来统计数组 `changed` 中每个元素的出现次数。对于数组 `changed` 中的每个元素 $x$，我们首先检查 $x$ 是否存在于 $cnt$ 中。如果不存在，我们直接跳过这个元素。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 changed 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findOriginalArray(int[] changed) {
                // n \le 10^5，不能对每个元素再线性查找其两倍。若 changed 可由某数组翻倍得到，则其中最小者必属于原数组：更小的「一半」不存在。 排序后从小到大消费：每次把 x 配给尚存的 2x。计数器记录剩余次数，已配对的 x 跳过。 若某次 2x 不足，则无法还原。零与重复值由计数器一并处理。
                int n = changed.length;
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(changed);
                int[] cnt = new int[changed[n - 1] + 1];
                for (int x : changed) {
                    ++cnt[x];
                }
                int[] ans = new int[n >> 1];
                int i = 0;
                for (int x : changed) {
                    if (cnt[x] == 0) {
                        continue;
                    }
                    --cnt[x];
                    int y = x << 1;
                    if (y >= cnt.length || cnt[y] <= 0) {
                        return new int[0];
                    }
                    --cnt[y];
                    ans[i++] = x;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS、排序
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int[] findOriginalArray(int[] changed) {
            List<Integer> ans = new ArrayList<>();
            Queue<Integer> q = new ArrayDeque<>();

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(changed);

            for (final int num : changed)
              if (!q.isEmpty() && num == q.peek()) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                q.poll();
              } else {
                q.offer(num * 2);
                ans.add(num);
              }

            return q.isEmpty() ? ans.stream().mapToInt(Integer::intValue).toArray() : new int[] {};
          }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2007_find_original_array_from_doubled_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] findOriginalArray(int[] changed) {
                if (changed.length % 2 == 1) {
                    return new int[0];
                }
                int[] a = new int[100001];
                for (int j : changed) {
                    a[j]++;
                }
                if (a[0] % 2 == 1) {
                    return new int[0];
                }
                int[] ans = new int[changed.length / 2];
                int p = 0;
                if (a[0] > 0) {
                    a[0] /= 2;
                    while (a[0] > 0) {
                        ans[p++] = 0;
                        a[0]--;
                    }
                }
                for (int i = 1; i <= 100001 / 2; i++) {
                    if (a[i] == 0) {
                        continue;
                    }
                    int tmp = i * 2;
                    if (a[tmp] >= a[i]) {
                        a[tmp] = a[tmp] - a[i];
                        while (a[i] > 0) {
                            ans[p++] = i;
                            a[i]--;
                        }
                    } else {
                        return new int[0];
                    }
                }
                for (int i = 1; i < a.length; i++) {
                    if (a[i] != 0) {
                        return new int[0];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2007, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2007,\"name\":\"findOriginalArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,2,6,8]],\"expected\":[1,3,4]},{\"inputs\":[[6,3,0,1]],\"expected\":[]},{\"inputs\":[[1]],\"expected\":[]}]}";
}
